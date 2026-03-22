package org.example.Modelo;


import java.util.Random;

public class CuentaInversion extends CuentaBancaria {
    private static Random random = new Random();
    private static final double DEPOSITO_MINIMO = 1000000.0;
    private static int LIMITE_RETIROS_AL_MES = 1;
    private static double BENEFICIO_MENSUAL;
    private static final int[] variablesBENEFICIO = {5, 8};
    public CuentaInversion(String numeroDeCuenta, String nombredelTitular, double saldoInicial) {
        super(numeroDeCuenta, nombredelTitular, saldoInicial);
    }

    @Override
    public void depositar(double dinero) {

        if (dinero < DEPOSITO_MINIMO){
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
        if (LIMITE_RETIROS_AL_MES < 1){
            System.out.println("No se ha podido realizar el deposito, has pasado tu limite de retiros");
            return;
        }
        if (dinero < 0 || dinero > this.Saldo){
            System.out.println("no es posible hacer el retiro");
            return;
        }

        this.Saldo -= dinero;
        --LIMITE_RETIROS_AL_MES;
        System.out.println("retiro exitoso");
        String evento = "Retiro de : "+dinero+" saldo total = "+this.Saldo;
        registrar(evento);

    }

    @Override
    public void aplicarbeneficio() {
        BENEFICIO_MENSUAL = random.nextDouble(variablesBENEFICIO[0], variablesBENEFICIO[1]);
        var beneficio = this.Saldo*BENEFICIO_MENSUAL;
        this.Saldo += beneficio;
        String evento = "Aplico de benefio[saldo: "+this.Saldo+" ]";
        registrar(evento);
    }

    @Override
    public String MostrartipoDeCuenta() {
        return "CuentaInversion";
    }

    public static void main(String[] args) {
    }

    public void NuevoCicloMensual(){
       LIMITE_RETIROS_AL_MES = 1;
    }
}
