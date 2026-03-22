package org.example.Modelo;

public class CuentaAhorros extends CuentaBancaria{
    private static double MIN_deposito = 10000.0;
    private static double INTERES_BENEFICIO = 0.03;



    public CuentaAhorros(String numeroDeCuenta, String nombredelTitular, double saldoInicial) {
        super(numeroDeCuenta, nombredelTitular, saldoInicial);
    }

    @Override
    public void depositar(double dinero) {
         if (dinero < MIN_deposito){
             System.out.println("no se pudo completar el deposito ");
             return;
         }
         this.Saldo += dinero;
        String evento = "deposito de : "+dinero+" saldo total = "+this.Saldo;
        registrar(evento);
        System.out.println("deposito exitoso!");
    }

    @Override
    public void retirar(double dinero) {
        if (dinero < 0 || dinero > this.Saldo){
            System.out.println("no es posible hacer el retiro");
            return;
        }
        this.Saldo -= dinero;
        String evento = "Retiro de : "+dinero+" saldo total = "+this.Saldo;
        registrar(evento);
    }

    @Override
    public void aplicarbeneficio() {
       double beneficio = this.Saldo*INTERES_BENEFICIO;
       this.Saldo+=beneficio;
       String evento = "Aplico de benefio[saldo: "+this.Saldo+" ]";
       registrar(evento);
    }

    @Override
    public String MostrartipoDeCuenta() {
        return "Cuenta de Ahorros";
    }

    public static void main(String[] args) {
        System.out.println("prueba objetos");
        var cuenta = new CuentaAhorros("1", "david", 1000.0);
        System.out.println(cuenta);
    }
}
