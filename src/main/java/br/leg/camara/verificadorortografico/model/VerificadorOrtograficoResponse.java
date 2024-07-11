package br.leg.camara.verificadorortografico.model;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VerificadorOrtograficoResponse {
	
	@Builder.Default
	private UUID uuid = UUID.randomUUID();
	
	private String word;
	private int offset;
	private int length;
	private String ruleId;
	private String issueType;
	private String categoryId;
	private String categoryName;
	private String message;
	private String shortMessage;
	private List<String> suggestions;

}
