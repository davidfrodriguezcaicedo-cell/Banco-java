package org.example.Banco;

import org.example.Dao.ICuentaDao;
import org.example.Modelo.*;

import java.util.HashMap;
import java.util.Objects;

public class BancoMa {
    private int contador;
    private String nombre;
    private ICuentaDao cuentaDao;
     public BancoMa(ICuentaDao cuentaDao, String nombre){
        this.cuentaDao = cuentaDao;
        contador = 1000;
        this.nombre = nombre;
     }
     public String generarNumero(String prefijo){
         return prefijo + "-"+(++contador);
     }
     public CuentaCorriente AbrirCuentaCorriente(String titular, double saldoInicial){
         String numeroCuenta = generarNumero("CC");
         CuentaCorriente cuentaCorriente = new CuentaCorriente(numeroCuenta, titular, saldoInicial);
         cuentaDao.GuardarCuenta(cuentaCorriente);
         return cuentaCorriente;
     }
    public CuentaAhorros AbrirCuentaAhorros(String titular, double saldoInicial){
        String numeroCuenta = generarNumero("AH");
        CuentaAhorros cuentaAhorros = new CuentaAhorros(numeroCuenta, titular, saldoInicial);
        cuentaDao.GuardarCuenta(cuentaAhorros);
        return cuentaAhorros;
    }
    public CuentaInversion AbrirCuentaInversion(String titular, double saldoInicial){
        String numeroCuenta = generarNumero("INV");
        CuentaInversion cuentaInversion = new CuentaInversion(numeroCuenta, titular, saldoInicial);
        cuentaDao.GuardarCuenta(cuentaInversion);
        return cuentaInversion;
    }
    public CuentaEmpresarial AbrirCuentaEmpresarial(String titular, double saldoInicial){
        String numeroCuenta = generarNumero("EMP");
        CuentaEmpresarial cuentaEmpresarial = new CuentaEmpresarial(numeroCuenta, titular, saldoInicial);
        cuentaDao.GuardarCuenta(cuentaEmpresarial);
        return cuentaEmpresarial;
    }
    public CuentaNomina AbrirCuentaNomina(String titular, double saldoInicial){
        String numeroCuenta = generarNumero("NOM");
        CuentaNomina CuentaNomina = new CuentaNomina(numeroCuenta, titular, saldoInicial);
        cuentaDao.GuardarCuenta(CuentaNomina);
        return CuentaNomina;
    }
    public void ListarCuentas(){
         var LiscaCuentas = cuentaDao.ListarCuentas();
         LiscaCuentas.entrySet().forEach(System.out::println);

    }
    public void CierreMensual(){
         var cuentas = cuentaDao.ListarCuentas().entrySet();
         for (var c: cuentas){
             if (Objects.equals(c.getValue().MostrartipoDeCuenta(), "CuentaInversion")){
                 c.getValue().aplicarbeneficio();
             }
             c.getValue().aplicarbeneficio();
         }
    }
    public CuentaBancaria buscarCuenta(String numeroDecuenta){
          return cuentaDao.BuscarCuenta(numeroDecuenta);
    }
    public void CargarDatos(){
         var n1 = AbrirCuentaAhorros("david", 40000.0);
       var n2 = AbrirCuentaCorriente("Jose", 40000.0);
       var n3 = AbrirCuentaInversion("Steve", 40000.0);
    }
    public HashMap<String, CuentaBancaria> getCuentas(){
         return cuentaDao.ListarCuentas();
    }
    public void cierreMensual() {
        System.out.println("\n  ══ Cierre mensual — Aplicando beneficios / comisiones ══");

        var cuentas = cuentaDao.ListarCuentas().values();
        for (CuentaBancaria c : cuentas) {
            System.out.println("\n  " + c.MostrartipoDeCuenta() + " | " + c.getNumeroDeCuenta());
            c.aplicarbeneficio();
            // Si es cuenta de inversión, reinicia el ciclo
            if (c instanceof CuentaInversion ci) {
                System.out.println("  Reiniciando ciclo para cuenta de inversión...");
                ci.NuevoCicloMensual();
                System.out.println("  Nuevo ciclo mensual iniciado para " + ci.getNumeroDeCuenta());
            }
        }
    }
    public void resumenGeneral() {
         var cuentas = cuentaDao.ListarCuentas().values();
        double total = cuentas.stream().mapToDouble(CuentaBancaria::getSaldo).sum();
        System.out.printf("%n  ══ %s | Total activos: $%.2f | Cuentas: %d ══%n",
                nombre, total, cuentas.size());
    }

     public static void main(String[] args) {

    }
}
