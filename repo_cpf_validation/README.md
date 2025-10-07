# Validação de CPF

Este repositório contém a implementação de um validador de CPF em Java, além de casos de teste automatizados utilizando JUnit.

## Estrutura

- `/src` → código-fonte da aplicação
- `/tests` → código-fonte dos testes unitários
- `tests.md` → documentação dos casos de teste
- `README.md` → instruções do projeto

## Como executar

1. Compile o código fonte:

```bash
javac src/CPFValidator.java -d bin
```

2. Execute os testes (necessário JUnit):

```bash
java -cp .:bin:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore CPFValidatorTest
```

## Contribuições

Todos os membros do grupo participaram da leitura, desenvolvimento, testes e documentação.
