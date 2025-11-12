package com.mx.alura.principal;

import com.mx.alura.process.ConsultaConversion;
import com.mx.alura.process.Conversion;
import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        try {
            Scanner lectura = new Scanner(System.in);
            ConsultaConversion conversion = new ConsultaConversion();
            var opcion= 0;
            do {
                System.out.println("*************************************");
                System.out.println("Bienvenido al Conversor de monedas");
                System.out.println("1) Dolar -->> Peso argentino");
                System.out.println("2) Peso argentino -->> Dolar");
                System.out.println("3) Dolar -->> Real brasileño");
                System.out.println("4) Real brasileño -->> Dolar");
                System.out.println("5) Dolar -->> Peso colombiano");
                System.out.println("6) Peso colombiano-->> Dolar");
                System.out.println("7) Dolar -->> Peso mexicano");
                System.out.println("8) Peso mexicao-->> Dolar");
                System.out.println("9) Salir");
                System.out.println("Elija una opción de las anteriores:");
                System.out.println("*************************************");

                opcion = Integer.valueOf(lectura.nextLine());
                if (opcion>9 || opcion < 1){
                    System.out.println("Elija una opcion correcta pra realizar la conversión");
                    System.out.println("");
                    opcion = 0;
                    continue;
                }
                if (opcion ==9){
                    System.out.println("¡Hasta luego!");
                    break; // sale del ciclo
                }
                String monedaOrigen;
                String monedaSalida;
                System.out.println("Ingrese la cantidad a convertir:");
                var cantidad = Float.valueOf(lectura.nextLine());

                Conversion conv = conversion.realizaConversion(opcion, cantidad);
                System.out.println("El valor " + cantidad + " [" + conv.base_code() + "] " + "corresponde al valor final de -->> "
                        + conv.conversion_result() + " [" + conv.target_code() + "] ");
                ///System.out.println("La opción elegida fue " + opcion);

            } while (opcion < 9);
        } catch (NumberFormatException e) {
            System.out.println("Número no encontrado " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando la aplicación.");
        }
    }
}