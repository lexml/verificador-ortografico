package br.leg.camara.verificadorortografico.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WordInfo {

	private String word;
	private int offset;
	private int length;
	
}
