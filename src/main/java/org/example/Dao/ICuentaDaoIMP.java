package org.example.Dao;

import org.example.Modelo.CuentaBancaria;

import java.util.HashMap;

public class ICuentaDaoIMP implements ICuentaDao{
    @Override
    public void GuardarCuenta(CuentaBancaria cuentaBancaria) {

       String numero =  Integer.toString(cuentaBancaria.getNumeroDeCuenta());
       cuentas.put(numero, cuentaBancaria);
       System.out.println("se ha guardado correctamente");
    }

    @Override
    public HashMap<String, CuentaBancaria> ListarCuentas() {
        return (HashMap<String, CuentaBancaria>) cuentas;
    }

    @Override
    public CuentaBancaria BuscarCuenta(String NumeroDecuenta) {
        if (cuentas.containsKey(NumeroDecuenta)){
           var cuenta = cuentas.get(NumeroDecuenta);
           return cuenta;
        }
        return null;
    }

    @Override
    public void ActualizarCuenta(CuentaBancaria cuenta) {
        if(cuentas.containsKey(Integer.toString(cuenta.getNumeroDeCuenta()))){
            cuentas.replace(Integer.toString(cuenta.getNumeroDeCuenta()), cuenta );
        }
       return;
    }

    @Override
    public void EliminarCuenta(String NumeroDecuenta) {
        if (cuentas.containsKey(NumeroDecuenta)){
              cuentas.remove(NumeroDecuenta);
              return;
        }
        return;
    }
}
