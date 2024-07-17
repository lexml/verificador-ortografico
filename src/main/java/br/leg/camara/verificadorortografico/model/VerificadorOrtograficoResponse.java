package br.leg.camara.verificadorortografico.model;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VerificadorOrtograficoResponse {
	
	@Schema(description = "Trecho que possui o erro ortográfico")
	private String word;
	
	@Schema(description = "Posição inicial do trecho dentro do texto original")
	private int offset;

	@Schema(description = "Tamanho do trecho")
	private int length;

	@Schema(description = "Identificador da regra que gerou o erro")
	private String ruleId;

	@Schema(description = "Tipo do erro")
	private String issueType;

	@Schema(description = "Identificador da categoria do erro")
	private String categoryId;

	@Schema(description = "Nome da categoria do erro")
	private String categoryName;

	@Schema(description = "Mensagem detalhada sobre o erro")
	private String message;

	@Schema(description = "Mensagem curta sobre o erro")
	private String shortMessage;

	@Schema(description = "Sugestões de correção")
	private List<String> suggestions;

}
