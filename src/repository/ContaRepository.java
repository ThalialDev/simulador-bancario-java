package repository;

import model.Conta;

import java.util.ArrayList;
import java.util.List;

public class ContaRepository {
    private List<Conta> contas = new ArrayList<>();
    private int proximoNumero = 1;

    public Conta criarConta(String titular) {
        Conta conta = new Conta(proximoNumero, titular);
        contas.add(conta);
        proximoNumero++;
        return conta;
    }

    public List<Conta> listarContas() {
        return contas;
    }

    public Conta buscarPorNumero(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }

        return null;
    }
}