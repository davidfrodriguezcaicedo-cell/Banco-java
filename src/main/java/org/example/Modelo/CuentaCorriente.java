package org.example.Modelo;

public class CuentaCorriente extends CuentaBancaria{
    private final static double SOBREGIRO_LIMITE = 500000.0;
    private final static double COBRO_COMISION = 0.05;
    private final static double COMISION_FIJA = 15000.0;
    public CuentaCorriente(String numeroDeCuenta, String nombredelTitular, double saldoInicial) {
        super(numeroDeCuenta, nombredelTitular, saldoInicial);
    }

    @Override
    public void depositar(double dinero) {
        if (dinero <= 0){
            System.out.println("no puedes depositar el numero es menor o igual a cero");
            return;
        }

        this.Saldo += dinero;
        String evento = "deposito de : "+dinero+" saldo total = "+this.Saldo;
        registrar(evento);
    }

    @Override
    public void retirar(double dinero) {
       if (dinero <= 0){
           System.out.println("no puedes depositar el numero es menor o igual a cero");
           return;
       }
       double comision = dinero*COBRO_COMISION;
       double DESCONTAR = dinero+comision;
       if (this.Saldo - DESCONTAR < -SOBREGIRO_LIMITE){
           System.out.println("no es posible hacer el retiro, porque sobrepasa tu sobregiro");
           return;
       }
       this.Saldo -= DESCONTAR;
       System.out.println("retiro exitoso");
       String evento = "Retiro de : "+dinero+" saldo total = "+this.Saldo;
       registrar(evento);
    }

    @Override
    public void aplicarbeneficio() {
        double beneficio = this.Saldo*COMISION_FIJA;
        this.Saldo-=beneficio;
        String evento = "Aplico de Comision[saldo: "+this.Saldo+" ]";
        registrar(evento);
    }

    @Override
    public String MostrartipoDeCuenta() {
        return "Cuenta corriente";
    }

    public static void main(String[] args) {

    }
}
