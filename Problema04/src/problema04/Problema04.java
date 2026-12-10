/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;
import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author SALASC
 */
public class Problema04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);

        String cliente;
        int opcion;

        double saldoInicial;
        double saldo;
        double cantidad;

        int consultas = 0;
        int depositos = 0;
        int retiros = 0;

        double totalDepositado = 0;
        double totalRetirado = 0;

        String acumulador = "";

        System.out.println("Ingrese el nombre del cliente:");
        cliente = entrada.nextLine();

        System.out.println("Ingrese el saldo inicial:");
        saldoInicial = entrada.nextDouble();

        saldo = saldoInicial;

        do {

            System.out.println("\nOPERACIONES BANCARIAS");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Finalizar operaciones");
            System.out.println("Seleccione una opcion:");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    consultas++;

                    System.out.printf(
                            "El saldo disponible es: $%.2f%n",
                            saldo
                    );

                    break;

                case 2:
                    System.out.println("Ingrese la cantidad que desea depositar:");
                    cantidad = entrada.nextDouble();

                    if (cantidad > 0) {

                        saldo = saldo + cantidad;
                        totalDepositado = totalDepositado + cantidad;
                        depositos++;

                        System.out.println("Deposito realizado correctamente.");

                    } else {

                        System.out.println("El deposito debe ser mayor que cero.");

                    }

                    break;

                case 3:
                    System.out.println("Ingrese la cantidad que desea retirar:");
                    cantidad = entrada.nextDouble();

                    if (cantidad > 0) {

                        if (cantidad <= saldo) {

                            saldo = saldo - cantidad;
                            totalRetirado = totalRetirado + cantidad;
                            retiros++;

                            System.out.println("Retiro realizado correctamente.");

                        } else {

                            System.out.println("No tiene saldo suficiente.");

                        }

                    } else {

                        System.out.println("El retiro debe ser mayor que cero.");

                    }

                    break;

                case 4:
                    System.out.println("Finalizando operaciones...");
                    break;

                default:
                    System.out.println("Opcion no valida.");

                    break;
            }

        } while (opcion != 4);

        acumulador = acumulador + "REPORTE DE OPERACIONES BANCARIAS\n\n";

        acumulador = acumulador + "Cliente: " + cliente + "\n";

        acumulador = acumulador + String.format(
                Locale.US,
                "Saldo inicial: $%.2f\n\n",
                saldoInicial
        );

        acumulador = acumulador + "Resumen de operaciones:\n\n";

        acumulador = acumulador + "Numero de consultas de saldo: " + consultas + "\n";
        acumulador = acumulador + "Numero de depositos: " + depositos + "\n";
        acumulador = acumulador + "Numero de retiros: " + retiros + "\n";

        acumulador = acumulador + String.format(
                Locale.US,
                "Total depositado: $%.2f\n",
                totalDepositado
        );

        acumulador = acumulador + String.format(
                Locale.US,
                "Total retirado: $%.2f\n",
                totalRetirado
        );

        acumulador = acumulador + String.format(
                Locale.US,
                "Saldo final: $%.2f\n",
                saldo
        );

        System.out.println("\n" + acumulador);

    }
}
    
    

