package org.example.Dao;

import org.example.Modelo.CuentaBancaria;

import java.util.HashMap;
import java.util.Map;

public interface ICuentaDao {
 Map<String, CuentaBancaria> cuentas = new HashMap<>();
  public void GuardarCuenta(CuentaBancaria cuentaBancaria);
  public HashMap<String, CuentaBancaria> ListarCuentas();
  public CuentaBancaria BuscarCuenta(String NumeroDecuenta);
  public void ActualizarCuenta(CuentaBancaria cuenta);
  public  void EliminarCuenta(String NumeroDecuenta);
}
