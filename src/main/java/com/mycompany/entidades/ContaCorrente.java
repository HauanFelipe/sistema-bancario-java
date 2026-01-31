package com.mycompany.entidades;
public class ContaCorrente extends Conta{

    private double limiteChequeEspecial;

    public ContaCorrente(String numero, Cliente proprietario, double limiteChequeEspecial){
        super(numero, proprietario);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }


    @Override
    public boolean sacar(double valor){
        if (valor <= 0) return false;

        double disponivel = getSaldo() + limiteChequeEspecial;

        if(valor <= disponivel){
            setSaldo(getSaldo() - valor);
            return true;
        }

        return false;


    }






    public String toString(){
        return "ContaCorrente{" +
                "numero='" + getNumero() + '\'' +
                ", saldo=" + getSaldo() +
                ", limite=" + limiteChequeEspecial +
                ", proprietario=" + getProprietario().getNome() +
                '}';
    }



}



