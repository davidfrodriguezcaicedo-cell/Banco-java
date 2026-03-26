package org.example.Modelo;

public class CuentaEmpresarial extends CuentaBancaria {

    private static final double COMISION_RETIRO = 0.02; // 2%

    public CuentaEmpresarial(String numeroDeCuenta, String titular, double saldoInicial) {
        super(numeroDeCuenta, titular, saldoInicial);
    }

    @Override
    public void depositar(double dinero) {
        if (dinero <= 0) {
            registrar("Intento de depósito inválido");
            return;
        }
        Saldo += dinero;
        registrar("Depósito empresarial: +" + dinero);
    }

    @Override
    public void retirar(double dinero) {
        double comision = dinero * COMISION_RETIRO;
        double total = dinero + comision;

        if (dinero <= 0 || total > Saldo) {
            registrar("Retiro rechazado (fondos insuficientes o monto inválido)");
            return;
        }

        Saldo -= total;
        registrar("Retiro empresarial: -" + dinero + " (comisión: " + comision + ")");
    }

    @Override
    public void aplicarbeneficio() {
        double bono = Saldo * 0.01; // 1% de bono
        Saldo += bono;
        registrar("Bono empresarial aplicado: +" + bono);
    }

    @Override
    public String MostrartipoDeCuenta() {
        return "Cuenta Empresarial";
    }
}