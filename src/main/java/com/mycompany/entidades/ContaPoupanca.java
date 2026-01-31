package com.mycompany.entidades;

public class ContaPoupanca extends Conta{
    public ContaPoupanca(String numero, Cliente proprietario){
        super(numero, proprietario);
    }

@Override
    public boolean sacar(double valor){
        if (valor <= 0) return false;

        if (valor <= getSaldo()){
            setSaldo(getSaldo() - valor);
            return true;
        }

        return false;
}

@Override
    public String toString(){
    return "ContaPoupanca{" +
            "numero='" + getNumero() + '\'' +
            ", saldo=" + getSaldo() +
            ", proprietario=" + getProprietario().getNome() +
            '}';
}


}
