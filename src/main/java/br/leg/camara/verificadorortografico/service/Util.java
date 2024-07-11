package br.leg.camara.verificadorortografico.service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import br.leg.camara.verificadorortografico.model.WordInfo;

public class Util {

	public static List<WordInfo> extractWords(String str) {
		List<WordInfo> wordsWithOffsets = new ArrayList<>();
		Pattern pattern = Pattern.compile("[\\p{L}\\d-]+");
		Matcher matcher = pattern.matcher(str);
		while (matcher.find()) {
			wordsWithOffsets.add(new WordInfo(matcher.group(), matcher.start(), matcher.group().length()));
		}
		return wordsWithOffsets;
    }

}
