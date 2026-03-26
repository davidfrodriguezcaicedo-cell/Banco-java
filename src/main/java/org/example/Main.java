package org.example;

import org.example.Banco.BancoMa;
import org.example.Dao.ICuentaDaoIMP;
import org.example.Modelo.CuentaBancaria;

import java.util.Scanner;

public class Main {
    private static CuentaBancaria selectedAccount = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BancoMa banco = new BancoMa(new ICuentaDaoIMP(), "Banco Maestro");


        banco.CargarDatos();

        while (true) {
            mostrarMenuPrincipal();
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        abrirNuevaCuenta(scanner, banco);
                        break;
                    case 2:
                        seleccionarCuenta(scanner, banco);
                        break;
                    case 3:
                        operaciones(scanner);
                        break;
                    case 4:
                        banco.ListarCuentas();
                        break;
                    case 5:
                        banco.cierreMensual();
                        break;
                    case 6:
                        banco.resumenGeneral();
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");

                        return;
                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }

            } catch (Exception e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); // Limpiar el buffer
            }

        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║     BANCOJAVA — MENÚ PRINCIPAL   ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  1. Abrir nueva cuenta           ║");
        System.out.println("║  2. Seleccionar cuenta           ║");
        System.out.println("║  3. Operaciones                  ║");
        System.out.println("║  4. Listar todas las cuentas     ║");
        System.out.println("║  5. Cierre mensual               ║");
        System.out.println("║  6. Resumen general              ║");
        System.out.println("║  0. Salir                        ║");
        System.out.println("╚══════════════════════════════════╝");
    }

    private static void abrirNuevaCuenta(Scanner scanner, BancoMa banco) {
        try {
            System.out.println("\nSeleccione el tipo de cuenta:");
            System.out.println("1. Cuenta de Ahorros");
            System.out.println("2. Cuenta Corriente");
            System.out.println("3. Cuenta de Inversión");
            System.out.println("4. Cuenta Empresarial");
            System.out.println("5. Cuenta de Nómina");
            System.out.print("Opción: ");
            int tipo = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingrese el nombre del titular: ");
            String titular = scanner.nextLine();
            System.out.print("Ingrese el saldo inicial: ");
            double saldo = scanner.nextDouble();
            scanner.nextLine();

            CuentaBancaria cuenta = null;
            switch (tipo) {
                case 1:
                    cuenta = banco.AbrirCuentaAhorros(titular, saldo);
                    System.out.println("Cuenta de ahorros abierta: " + cuenta.getNumeroDeCuenta());
                    break;
                case 2:
                    cuenta = banco.AbrirCuentaCorriente(titular, saldo);
                    System.out.println("Cuenta corriente abierta: " + cuenta.getNumeroDeCuenta());
                    break;
                case 3:
                    cuenta = banco.AbrirCuentaInversion(titular, saldo);
                    System.out.println("Cuenta de inversión abierta: " + cuenta.getNumeroDeCuenta());
                    break;
                case 4:
                    cuenta = banco.AbrirCuentaEmpresarial(titular, saldo);
                    System.out.println("Cuenta empresarial abierta: " + cuenta.getNumeroDeCuenta());
                    break;
                case 5:
                    cuenta = banco.AbrirCuentaNomina(titular, saldo);
                    System.out.println("Cuenta de nómina abierta: " + cuenta.getNumeroDeCuenta());
                    break;
                default:
                    System.out.println("Tipo de cuenta inválido.");
            }
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, intente de nuevo.");
            scanner.nextLine();
        }

    }

    private static void seleccionarCuenta(Scanner scanner, BancoMa banco) {
        System.out.print("Ingrese el número de cuenta: ");
        String numero = scanner.nextLine();
        CuentaBancaria cuenta = banco.buscarCuenta(numero);
        if (cuenta == null) {
            System.out.println("Cuenta no encontrada.");
        } else {
            selectedAccount = cuenta;
            System.out.println("Cuenta seleccionada: " + cuenta.getNumeroDeCuenta() + " - " + cuenta.getNombredelTitular());
        }
    }

    private static void operaciones(Scanner scanner) {
        if (selectedAccount == null) {
            System.out.println("Primero seleccione una cuenta.");
            return;
        }

        System.out.println("\nOperaciones para la cuenta: " + selectedAccount.getNumeroDeCuenta());
        System.out.println("1. Depositar");
        System.out.println("2. Retirar");
        System.out.println("3. Ver resumen");
        System.out.println("4. Ver historial");
        System.out.println("5. Aplicar beneficio");
        System.out.print("Seleccione una operación: ");

        try {
            int op = scanner.nextInt();
            scanner.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Ingrese el monto a depositar: ");
                    double deposito = scanner.nextDouble();
                    scanner.nextLine();
                    selectedAccount.depositar(deposito);
                    break;
                case 2:
                    System.out.print("Ingrese el monto a retirar: ");
                    double retiro = scanner.nextDouble();
                    scanner.nextLine();
                    selectedAccount.retirar(retiro);
                    break;
                case 3:
                    selectedAccount.MostrarInfo();
                    break;
                case 4:
                    selectedAccount.Mostrarhistorial();
                    break;
                case 5:
                    selectedAccount.aplicarbeneficio();
                    break;

                default:
                    System.out.println("Operación inválida.");
            }
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, intente de nuevo.");
            scanner.nextLine();
        }

    }
}