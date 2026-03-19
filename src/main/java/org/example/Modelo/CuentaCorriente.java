package org.example.Modelo;

public class CuentaCorriente extends CuentaBancaria{
    public CuentaCorriente(int numeroDeCuenta, String nombredelTitular, double saldoInicial) {
        super(numeroDeCuenta, nombredelTitular, saldoInicial);
    }

    @Override
    public void depositar(double dinero) {

    }

    @Override
    public void retirar(double dinero) {

    }

    @Override
    public void aplicarbeneficio() {

    }

    @Override
    public String MostrartipoDeCuenta() {
        return "";
    }

    public static void main(String[] args) {

    }
}
