package org.example.Modelo;

import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class CuentaBancaria {
    protected final String NumeroDeCuenta;
    protected final String NombredelTitular;
    protected double Saldo;
    List<String> Movimientos = new ArrayList<>();
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    public CuentaBancaria(String numeroDeCuenta, String nombredelTitular, double saldoInicial) {
        this.NombredelTitular = nombredelTitular;
        this.Saldo = saldoInicial;
        NumeroDeCuenta = numeroDeCuenta;
        registrar("Cuenta creada con saldo inicial: "+saldoInicial);
    }
    public void registrar(String evento){
        String entrada = "["+ LocalDateTime.now().format(FMT)+"]"+evento;
        Movimientos.add(entrada);
    }

    public abstract void depositar(double dinero);
    public abstract void retirar(double dinero);
    public abstract void aplicarbeneficio();
    public abstract String MostrartipoDeCuenta();

    public void Mostrarhistorial(){
        System.out.println("\n historial de "+this.NumeroDeCuenta+" [titular: "+this.NombredelTitular+" ]");
        System.out.println("  " + "─".repeat(60));
        Movimientos.forEach(System.out::println);
    }
    public void MostrarInfo(){
        System.out.println("\n  ┌─────────────────────────────────────────────┐");
        System.out.printf ("  │  %-45s│%n", MostrartipoDeCuenta());
        System.out.printf ("  │  Cuenta  : %-34s│%n", NumeroDeCuenta);
        System.out.printf ("  │  Titular : %-34s│%n", NombredelTitular);
        System.out.printf ("  │  Saldo   : $%-33.2f│%n", Saldo);
        System.out.println("  └─────────────────────────────────────────────┘");
    }


    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "NumeroDeCuenta='" + NumeroDeCuenta + '\'' +
                ", NombredelTitular='" + NombredelTitular + '\'' +
                ", Saldo=" + Saldo +
                ", Movimientos=" + Movimientos +
                '}';
    }

    //getters
    public String getNumeroDeCuenta() {
        return NumeroDeCuenta;
    }
    public String getNombredelTitular() {
        return NombredelTitular;
    }
    public double getSaldo() {
        return Saldo;
    }
    public List<String> getMovimientos() {
        return Movimientos;
    }



    public static void main(String[] args) {

    }
}
