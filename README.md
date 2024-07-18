# API de Verificação Ortográfica e Gramatical

Esta API foi desenvolvida para fornecer serviços de verificação ortográfica e gramatical de textos. Ela utiliza Hunspell para verificação ortográfica e [LanguageTool](https://languagetool.org/pt-BR) para verificação gramatical.

## Endpoints Disponíveis

### Verificação Ortográfica

Endpoint para verificar a ortografia de um texto e retornar palavras não encontradas no dicionário.

- **URL**: `/spellcheck`
- **Método**: POST
- **Request Body**: Texto a ser verificado
- **Response**: Lista de palavras com erros ortográficos
  - `word`: Palavra que possui o erro ortográfico
  - `offset`: Posição inicial da palavra dentro do texto original
  - `length`: Tamanho da palavra
  - `ruleId`: Identificador da regra que gerou o erro (sempre `MORFOLOGIK_RULE_PT_BR` para esse endpoint)
  - `issueType`: Tipo do erro (sempre `misspelling` para esse endpoint)
  - `categoryId`: Identificador da categoria do erro (sempre `TYPOS` para esse endpoint)
  - `categoryName`: Nome da categoria do erro (sempre `Erro de Escrita` para esse endpoint)
  - `message`: Mensagem detalhada sobre o erro (sempre `Encontrado possível erro de ortografia` para esse endpoint)
  - `shortMessage`: Mensagem curta sobre o erro (sempre `Erro ortográfico` para esse endpoint)
  - `suggestions`: Sugestões de correção

**Observação**: os valores de `ruleId`, `issueType`, `categoryId`, `categoryName`, `message` e `shortMessage` são equivalentes aos valores retornados pela libray `LanguageTool` quando erros ortográficos são encontrados em um texto.

### Verificação Gramatical

Endpoint para verificar a ortografia e gramática de um texto e retornar palavras não encontradas no dicionário e erros gramaticais.

- **URL**: `/grammarcheck`
- **Método**: POST
- **Request Body**: Texto a ser verificado
- **Response**: Lista de trechos com erros ortográficos e gramaticais (formato igual ao endpoint de verificação ortográfica)

## Documentação da API

Para mais detalhes sobre como utilizar os endpoints e os formatos de resposta, consulte a documentação interativa da API disponível em tempo de execução:

- **URL**: [Swagger UI da API de Verificação Ortográfica](https://verificador-ortografico.camara.leg.br/swagger-ui.html)
- **Descrição**: Documentação completa dos endpoints, parâmetros e exemplos de requisições e respostas.

## Como Executar

Para executar a API localmente, você pode utilizar o seguinte comando:

```bash
mvn spring-boot:run
```

## Exemplo de retorno dos endpoints

Texto a ser verificado: `Reckama que o Presidente do Superior Tribunal Eleitoral não tem poderes para dirigir os trabalhos da Assembleia Constituinte. Além disso afirma que o prazo de notificação foi insificiente.`

- **Requisição para endpoint `spellcheck`**
```bash
curl --request POST \
  --url https://verificador-ortografico.camara.leg.br/spellcheck \
  --header 'Content-Type: text/plain' \
  --data 'Reckama que o Presidente do Superior Tribunal Eleitoral não tem poderes para dirigir os trabalhos da Assembleia Constituinte. Além disso afirma que o prazo de notificação foi insificiente.'
```

- **Retorno do endpoint `spellcheck`** (2 erros encontrados)

```
[
	{
		"word": "Reckama",
		"offset": 0,
		"length": 7,
		"ruleId": "MORFOLOGIK_RULE_PT_BR",
		"issueType": "misspelling",
		"categoryId": "TYPOS",
		"categoryName": "Erro de Escrita",
		"message": "Encontrado possível erro de ortografia.",
		"shortMessage": "Erro ortográfico",
		"suggestions": [
			"Reclama",
			"Recama"
		]
	},
	{
		"word": "insificiente",
		"offset": 175,
		"length": 12,
		"ruleId": "MORFOLOGIK_RULE_PT_BR",
		"issueType": "misspelling",
		"categoryId": "TYPOS",
		"categoryName": "Erro de Escrita",
		"message": "Encontrado possível erro de ortografia.",
		"shortMessage": "Erro ortográfico",
		"suggestions": [
			"insuficiente"
		]
	}
]
```

- **Requisição para endpoint `grammarcheck`**
```bash
curl --request POST \
  --url https://verificador-ortografico.camara.leg.br/grammarcheck \
  --header 'Content-Type: text/plain' \
  --data 'Reckama que o Presidente do Superior Tribunal Eleitoral não tem poderes para dirigir os trabalhos da Assembleia Constituinte. Além disso afirma que o prazo de notificação foi insificiente.'
```

- **Retorno do endpoint `grammarcheck`** (3 erros encontrados)
```
[
	{
		"word": "Reckama",
		"offset": 0,
		"length": 7,
		"ruleId": "MORFOLOGIK_RULE_PT_BR",
		"issueType": "misspelling",
		"categoryId": "TYPOS",
		"categoryName": "Erro de Escrita",
		"message": "Encontrado possível erro de ortografia.",
		"shortMessage": "Erro ortográfico",
		"suggestions": [
			"Reclama",
			"Reclamá",
			"Recama",
			"Recamá",
			"Rechana",
			"Reciana"
		]
	},
	{
		"word": "Além disso",
		"offset": 126,
		"length": 10,
		"ruleId": "VERB_COMMA_CONJUNCTION",
		"issueType": "uncategorized",
		"categoryId": "PUNCTUATION",
		"categoryName": "Pontuação",
		"message": "Esta locução deve ser separada por vírgulas.",
		"shortMessage": "Separe com vírgulas",
		"suggestions": [
			"Além disso,"
		]
	},
	{
		"word": "insificiente",
		"offset": 175,
		"length": 12,
		"ruleId": "MORFOLOGIK_RULE_PT_BR",
		"issueType": "misspelling",
		"categoryId": "TYPOS",
		"categoryName": "Erro de Escrita",
		"message": "Encontrado possível erro de ortografia.",
		"shortMessage": "Erro ortográfico",
		"suggestions": [
			"insuficiente"
		]
	}
]
```