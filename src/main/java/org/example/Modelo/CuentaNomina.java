package org.example.Modelo;

public class CuentaNomina extends CuentaBancaria {

    public CuentaNomina(String numeroDeCuenta, String titular, double saldoInicial) {
        super(numeroDeCuenta, titular, saldoInicial);
    }

    @Override
    public void depositar(double dinero) {
        if (dinero <= 0) {
            registrar("Depósito inválido");
            return;
        }
        Saldo += dinero;
        registrar("Pago de nómina recibido: +" + dinero);
    }

    @Override
    public void retirar(double dinero) {
        if (dinero <= 0 || dinero > Saldo) {
            registrar("Retiro rechazado");
            return;
        }
        Saldo -= dinero;
        registrar("Retiro de nómina: -" + dinero);
    }

    @Override
    public void aplicarbeneficio() {
        double cashback = 10; // beneficio fijo
        Saldo += cashback;
        registrar("Cashback aplicado: +" + cashback);
    }

    @Override
    public String MostrartipoDeCuenta() {
        return "Cuenta Nómina";
    }
}