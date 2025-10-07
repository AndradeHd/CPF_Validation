# Documentação de Casos de Teste

## Técnica 1: Particionamento em classes de equivalência
- CPFs válidos devem retornar **true**
- CPFs inválidos (tamanho incorreto, caracteres inválidos, dígitos repetidos) devem retornar **false**

## Técnica 2: Valores-limite
- CPF com 10 ou 12 dígitos → **false**
- CPF com dígitos verificadores corretos → **true**
- CPF com dígito verificador incorreto → **false**
