package com.mycompany.entidades;

public abstract class Conta {

    private String numero;
    private double saldo;
    private Cliente proprietario;

    public Conta(String numero, Cliente proprietario) {
        this.numero = numero;
        this.proprietario = proprietario;
        this.saldo = 0.0;
    }

    public String getNumero() {
        return numero;
    }

    public Cliente getProprietario() {
        return proprietario;
    }

    public double getSaldo() {
        return saldo;
    }

    // usado pelos DAOs
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    // método obrigatório nas classes filhas
    public abstract boolean sacar(double valor);

    public boolean transferir(Conta destino, double valor) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Conta{" +
                "numero='" + numero + '\'' +
                ", saldo=" + saldo +
                ", proprietario=" + proprietario.getNome() +
                '}';
    }
}
