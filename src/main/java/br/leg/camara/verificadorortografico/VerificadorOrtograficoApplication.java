package br.leg.camara.verificadorortografico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "Verificador Ortográfico", 
		version = "1.0", 
		description = "API para verificação ortográfica/gramatical de textos"))
public class VerificadorOrtograficoApplication {

	public static void main(String[] args) {
		SpringApplication.run(VerificadorOrtograficoApplication.class, args);
	}

}
