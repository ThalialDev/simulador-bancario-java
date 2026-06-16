package model;

import java.math.BigDecimal;

public class Conta {
    private int numero;
    private String titular;
    private BigDecimal saldo;

    public Conta(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = BigDecimal.ZERO;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void depositar(BigDecimal valor) {
        saldo = saldo.add(valor);
    }

    public boolean sacar(BigDecimal valor) {
        if (saldo.compareTo(valor) >= 0) {
            saldo = saldo.subtract(valor);
            return true;
        }

        return false;
    }

    @Override
    public String toString() {
        return "Conta: " + numero +
                " | Titular: " + titular +
                " | Saldo: R$ " + saldo;
    }
}