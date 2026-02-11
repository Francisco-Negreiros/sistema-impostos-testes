# Sistema Impostos – Testes

Projeto desenvolvido em Java com foco em **regras de negócio** e **testes unitários** utilizando **JUnit 5**.

Este projeto faz parte do meu processo de aprendizado em Java, com ênfase na escrita de testes claros, bem estruturados e organizados por cenários.

---

## Objetivo

- Praticar a modelagem de regras de cálculo de impostos
- Aplicar testes unitários com JUnit 5
- Organizar cenários de teste utilizando `@Nested` e `@BeforeEach`
- Garantir que as regras de negócio estejam corretas através de testes automatizados

---

## Regras de Negócio

O sistema calcula impostos para dois tipos de contribuintes:

### Pessoa Física
- Renda anual até um determinado limite possui uma alíquota menor
- Renda anual acima do limite possui alíquota maior
- Gastos com saúde geram abatimento no imposto

### Pessoa Jurídica
- Empresas com **mais de 10 funcionários** possuem alíquota reduzida
- Empresas com **até 10 funcionários** possuem alíquota padrão

---

## Testes

Os testes foram escritos com **JUnit 5** e organizados por contexto, utilizando:

- `@Nested` para agrupar cenários de teste
- `@BeforeEach` para preparação de objetos
- Nomes de métodos descritivos para facilitar a leitura e manutenção

Exemplos de cenários testados:
- Pessoa Jurídica com mais de 10 funcionários
- Pessoa Jurídica com até 10 funcionários (incluindo 0 e 10)
- Pessoa Física com e sem gastos de saúde

---

## Tecnologias Utilizadas

- Java
- JUnit 5
- Maven
- Git e GitHub

---

## Observações

Este projeto não possui interface gráfica ou interação via console.  
O foco está exclusivamente nas **regras de negócio** e nos **testes automatizados**.
