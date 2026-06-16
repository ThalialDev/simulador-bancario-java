# Simulador Bancário em Java

Projeto desenvolvido em Java para simular operações bancárias básicas pelo terminal, utilizando Programação Orientada a Objetos e organização em camadas.

## Sobre o projeto

O Simulador Bancário é uma aplicação de console que permite criar contas, consultar contas, realizar depósitos, saques e transferências entre contas.

O objetivo do projeto é praticar conceitos fundamentais de Java, como classes, objetos, encapsulamento, métodos, listas, validações e separação de responsabilidades.

## Funcionalidades

- Criar conta bancária
- Listar contas cadastradas
- Consultar conta pelo número
- Realizar depósito
- Realizar saque
- Realizar transferência entre contas
- Validação de saldo insuficiente
- Validação de conta inexistente
- Validação de valores inválidos
- Validação de nome do titular
- Menu interativo pelo terminal

## Tecnologias utilizadas

- Java
- Programação Orientada a Objetos
- Collections
- BigDecimal
- IntelliJ IDEA

## Estrutura do projeto

simulador-bancario-java/
- src/
  - Main.java
  - controller/
    - ContaController.java
  - model/
    - Conta.java
  - repository/
    - ContaRepository.java
  - service/
    - ContaService.java

## Organização das camadas

### model

Contém a classe principal do sistema.

Conta.java representa uma conta bancária, contendo número, titular, saldo e métodos para depósito e saque.

### repository

Responsável por armazenar e buscar as contas.

ContaRepository.java simula um banco de dados em memória utilizando uma lista de contas.

### service

Responsável pelas regras de negócio.

ContaService.java contém as validações e operações como criar conta, depositar, sacar e transferir.

### controller

Responsável pela interação com o usuário.

ContaController.java exibe o menu no terminal, recebe os dados digitados e chama os métodos da camada service.

### Main

Classe responsável por iniciar a aplicação.

## Como executar o projeto

1. Clone este repositório:

git clone https://github.com/ThalialDev/simulador-bancario-java

2. Entre na pasta do projeto:

cd simulador-bancario-java

3. Compile os arquivos Java:

javac -d out src/Main.java src/controller/ContaController.java src/model/Conta.java src/repository/ContaRepository.java src/service/ContaService.java

4. Execute o projeto:

java -cp out Main

Também é possível abrir o projeto no IntelliJ IDEA e executar a classe Main.java.

## Menu do sistema

Ao executar o projeto, o menu exibido será:

===== SIMULADOR BANCÁRIO =====
1 - Criar conta
2 - Listar contas
3 - Consultar conta
4 - Depositar
5 - Sacar
6 - Transferir
0 - Sair

## Exemplos de validações

O sistema possui mensagens específicas para situações como:

- Conta não encontrada
- Conta de origem não encontrada
- Conta de destino não encontrada
- Saldo insuficiente
- Valor inválido
- Nome do titular inválido
- Transferência para a mesma conta

## Objetivo de aprendizado

Este projeto foi desenvolvido com foco em praticar:

- Programação Orientada a Objetos
- Encapsulamento
- Separação em camadas
- Manipulação de listas
- Validação de dados
- Uso de BigDecimal para valores monetários
- Organização de projetos Java

## Autora

Desenvolvido por Thalia Lima.
