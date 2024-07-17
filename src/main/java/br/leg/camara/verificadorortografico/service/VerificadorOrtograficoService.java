package br.leg.camara.verificadorortografico.service;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.ObjectUtils;
import org.languagetool.JLanguageTool;
import org.languagetool.language.BrazilianPortuguese;
import org.languagetool.rules.RuleMatch;
import org.languagetool.rules.spelling.hunspell.Hunspell;
import org.languagetool.rules.spelling.hunspell.HunspellDictionary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import br.leg.camara.verificadorortografico.model.VerificadorOrtograficoResponse;
import br.leg.camara.verificadorortografico.model.WordInfo;
import jakarta.annotation.PostConstruct;

@Service
public class VerificadorOrtograficoService {

    @Value("${app.dictFolder}")
    private String dictFolder;

    private HunspellDictionary dictionary;
    private JLanguageTool langTool;

    @PostConstruct
    private void init() {
    	if (ObjectUtils.isEmpty(dictFolder)) {
    		this.dictionary = Hunspell.forDictionaryInResources("pt_BR", "/dictionaries/");
    	} else {
	    	this.dictionary = Hunspell.getDictionary(Paths.get(dictFolder, "pt_BR.dic"),
	    			Paths.get(dictFolder, "pt_BR.aff"));
    	}
        
        this.langTool = new JLanguageTool(new BrazilianPortuguese());
    }

    public List<VerificadorOrtograficoResponse> checkSpelling(String text) {
        return Util.extractWords(text)
                .parallelStream()
                .map(this::checkWord)
                .filter(Objects::nonNull)
                .toList();
    }

    private VerificadorOrtograficoResponse checkWord(WordInfo wordInfo) {
        if (!dictionary.spell(wordInfo.getWord())) {
            List<String> suggestions = dictionary.suggest(wordInfo.getWord());
            return VerificadorOrtograficoResponse.builder()
                    .word(wordInfo.getWord())
                    .offset(wordInfo.getOffset())
                    .length(wordInfo.getWord().length())
                    .ruleId("MORFOLOGIK_RULE_PT_BR")
                    .issueType("misspelling")
                    .categoryId("TYPOS")
                    .categoryName("Erro de Escrita")
                    .message("Encontrado possível erro de ortografia.")
                    .shortMessage("Erro ortográfico")
                    .suggestions(suggestions)
                    .build();
        }
        return null;
    }

    public List<VerificadorOrtograficoResponse> checkGrammar(String text) throws IOException {
        List<RuleMatch> matches = langTool.check(text);
        return matches.parallelStream().map(match -> {
            int beginIndex = match.getFromPos();
            int endIndex = match.getToPos();
            String shortMessage = match.getShortMessage();
            return VerificadorOrtograficoResponse.builder()
                    .offset(beginIndex)
                    .length(endIndex - beginIndex)
                    .suggestions(match.getSuggestedReplacements())
                    .ruleId(match.getSpecificRuleId())
                    .issueType(match.getRule().getLocQualityIssueType().toString())
                    .categoryId(match.getRule().getCategory().getId().toString())
                    .categoryName(match.getRule().getCategory().getName())
                    .message(match.getMessage())
                    .shortMessage(ObjectUtils.isEmpty(shortMessage) ? match.getRule().getDescription() : shortMessage)
                    .word(beginIndex >= 0 ? text.substring(beginIndex, endIndex) : null)
                    .build();
        }).collect(Collectors.toList());
    }

}
