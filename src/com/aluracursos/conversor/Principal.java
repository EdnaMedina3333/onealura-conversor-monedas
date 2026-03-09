package com.aluracursos.conversor;


import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        Request consulta = new Request();

        while (true) {
            String menu = """
                    ******************************************
                    BIENVENIDO AL CONVERSOR DE MONEDAS
                    
                    Seleccione una de las siguientes opciones:
                    1. De USD a MXN
                    2. De USD a ARS
                    3. De USD a BRL
                    4. De USD a CLP
                    5. De MXN a USD
                    6. De MXN a ARS
                    7. De MXN a BRL
                    8. De MXN a CLP
                    
                    0. Salir
                    ******************************************
                    """;

            System.out.println(menu);
            int valor = lectura.nextInt();

            // Si elige 0 salimos del ciclo
            if (valor == 0) {
                System.out.println("Se salió del programa");
                break;
            }

            String monedaBase = "";
            String monedaTarget = "";

            switch (valor) {
                case 1:
                    monedaBase = "USD";
                    monedaTarget = "MXN";
                    break;
                case 2:
                    monedaBase = "USD";
                    monedaTarget = "ARS";
                    break;
                case 3:
                    monedaBase = "USD";
                    monedaTarget = "BRL";
                    break;
                case 4:
                    monedaBase = "USD";
                    monedaTarget = "CLP";
                    break;
                case 5:
                    monedaBase = "MXN";
                    monedaTarget = "USD";
                    break;
                case 6:
                    monedaBase = "MXN";
                    monedaTarget = "ARS";
                    break;
                case 7:
                    monedaBase = "MXN";
                    monedaTarget = "BRL";
                    break;
                case 8:
                    monedaBase = "MXN";
                    monedaTarget = "CLP";
                    break;
                default:
                    System.out.println("Opción invalida, intente de nuevo.");
                    continue; // Regresa al inicio del menú sin pedir cantidad
            }

            System.out.println("Escriba la cantidad de " + monedaBase + " que desea convertir a " + monedaTarget + ":");
            double cantidad = lectura.nextDouble();

            try {
                Moneda resultado = consulta.buscarMoneda(monedaBase, monedaTarget, cantidad);
                System.out.println("La conversión de " + cantidad + " " + monedaBase +
                        " es: " + resultado.valorConvertido() + " " + monedaTarget);
            } catch (Exception e) {
                System.out.println("Error al conectar con la API: " + e.getMessage());
            }
        }
    }
}
