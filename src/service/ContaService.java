package service;

import model.Conta;
import repository.ContaRepository;

import java.math.BigDecimal;
import java.util.List;

public class ContaService {
    private ContaRepository repository;

    public ContaService(ContaRepository repository) {
        this.repository = repository;
    }

    public Conta criarConta(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            return null;
        }

        if (!titular.matches("[A-Za-zÀ-ÿ\\s]+")) {
            return null;
        }

        return repository.criarConta(titular.trim());
    }

    public List<Conta> listarContas() {
        return repository.listarContas();
    }

    public Conta buscarConta(int numero) {
        return repository.buscarPorNumero(numero);
    }

    public String depositar(int numeroConta, BigDecimal valor) {
        Conta conta = repository.buscarPorNumero(numeroConta);

        if (conta == null) {
            return "Conta não encontrada.";
        }

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "O valor do depósito deve ser maior que zero.";
        }

        conta.depositar(valor);
        return "Depósito realizado com sucesso.";
    }

    public String sacar(int numeroConta, BigDecimal valor) {
        Conta conta = repository.buscarPorNumero(numeroConta);

        if (conta == null) {
            return "Conta não encontrada.";
        }

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "O valor do saque deve ser maior que zero.";
        }

        if (conta.getSaldo().compareTo(valor) < 0) {
            return "Saldo insuficiente para realizar o saque.";
        }

        conta.sacar(valor);
        return "Saque realizado com sucesso.";
    }

    public String transferir(int numeroOrigem, int numeroDestino, BigDecimal valor) {
        Conta contaOrigem = repository.buscarPorNumero(numeroOrigem);
        Conta contaDestino = repository.buscarPorNumero(numeroDestino);

        if (numeroOrigem == numeroDestino) {
            return "A conta de origem e a conta de destino não podem ser iguais.";
        }

        if (contaOrigem == null) {
            return "Conta de origem não encontrada.";
        }

        if (contaDestino == null) {
            return "Conta de destino não encontrada.";
        }

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return "O valor da transferência deve ser maior que zero.";
        }

        if (contaOrigem.getSaldo().compareTo(valor) < 0) {
            return "Saldo insuficiente para realizar a transferência.";
        }

        contaOrigem.sacar(valor);
        contaDestino.depositar(valor);

        return "Transferência realizada com sucesso.";
    }
}