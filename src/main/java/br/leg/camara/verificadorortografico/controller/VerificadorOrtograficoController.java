package br.leg.camara.verificadorortografico.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.leg.camara.verificadorortografico.model.VerificadorOrtograficoResponse;
import br.leg.camara.verificadorortografico.service.VerificadorOrtograficoService;
import reactor.core.publisher.Flux;

@RestController
public class VerificadorOrtograficoController {

    @Autowired
    private VerificadorOrtograficoService verificadorOrtograficoService;

    @PostMapping("/spellcheck")
    public Flux<VerificadorOrtograficoResponse> checkSpelling(@RequestBody String text) {
        List<VerificadorOrtograficoResponse> response = verificadorOrtograficoService.checkSpelling(text);
        return Flux.fromIterable(response);
    }

    @PostMapping("/grammarcheck")
    public Flux<VerificadorOrtograficoResponse> checkGrammar(@RequestBody String text) throws IOException {
        List<VerificadorOrtograficoResponse> response = verificadorOrtograficoService.checkGrammar(text);
        return Flux.fromIterable(response);
    }
    
}
