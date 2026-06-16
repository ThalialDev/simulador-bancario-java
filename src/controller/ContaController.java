package controller;

import model.Conta;
import service.ContaService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ContaController {
    private ContaService service;
    private Scanner scanner;

    public ContaController(ContaService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    criarConta();
                    break;
                case 2:
                    listarContas();
                    break;
                case 3:
                    consultarConta();
                    break;
                case 4:
                    depositar();
                    break;
                case 5:
                    sacar();
                    break;
                case 6:
                    transferir();
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n===== SIMULADOR BANCÁRIO =====");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Listar contas");
        System.out.println("3 - Consultar conta");
        System.out.println("4 - Depositar");
        System.out.println("5 - Sacar");
        System.out.println("6 - Transferir");
        System.out.println("0 - Sair");
    }

    private void criarConta() {
        System.out.print("Nome do titular: ");
        String titular = scanner.nextLine();

        Conta conta = service.criarConta(titular);

        if (conta != null) {
            System.out.println("Conta criada com sucesso!");
            System.out.println(conta);
        } else {
            System.out.println("Nome do titular inválido. Use apenas letras e espaços.");
        }
    }

    private void listarContas() {
        List<Conta> contas = service.listarContas();

        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        System.out.println("\n===== CONTAS CADASTRADAS =====");

        for (Conta conta : contas) {
            System.out.println(conta);
        }
    }

    private void consultarConta() {
        int numero = lerInteiro("Número da conta: ");
        Conta conta = service.buscarConta(numero);

        if (conta != null) {
            System.out.println(conta);
        } else {
            System.out.println("Conta não encontrada.");
        }
    }

    private void depositar() {
        int numero = lerInteiro("Número da conta: ");
        BigDecimal valor = lerDecimal("Valor para depósito: ");

        String mensagem = service.depositar(numero, valor);
        System.out.println(mensagem);
    }

    private void sacar() {
        int numero = lerInteiro("Número da conta: ");
        BigDecimal valor = lerDecimal("Valor para saque: ");

        String mensagem = service.sacar(numero, valor);
        System.out.println(mensagem);
    }

    private void transferir() {
        int origem = lerInteiro("Conta de origem: ");
        int destino = lerInteiro("Conta de destino: ");
        BigDecimal valor = lerDecimal("Valor para transferência: ");

        String mensagem = service.transferir(origem, destino, valor);
        System.out.println(mensagem);
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private BigDecimal lerDecimal(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return new BigDecimal(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor válido.");
            }
        }
    }
}