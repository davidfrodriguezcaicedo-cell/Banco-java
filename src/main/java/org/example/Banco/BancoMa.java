package org.example.Banco;

import org.example.Dao.ICuentaDao;
import org.example.Dao.ICuentaDaoIMP;
import org.example.Modelo.CuentaBancaria;
import org.example.Modelo.CuentaCorriente;
import org.example.Modelo.CuentaAhorros;
import org.example.Modelo.CuentaInversion;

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
     public static void main(String[] args) {
        var banco = new BancoMa(new ICuentaDaoIMP(), "Banco Java");
        banco.CargarDatos();
         System.out.println("prueba 1");
        banco.ListarCuentas();
         System.out.println("cierre mensual");
        banco.CierreMensual();
         System.out.println("prueba 2");
        banco.ListarCuentas();
    }
}
