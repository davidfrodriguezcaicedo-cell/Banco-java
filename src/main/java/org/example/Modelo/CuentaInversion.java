package org.example.Modelo;

public class CuentaInversion extends CuentaBancaria {
    public CuentaInversion(int numeroDeCuenta, String nombredelTitular, double saldoInicial) {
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
