/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;
import java.util.Locale;

/**
 *
 * @author SALASC
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double fahrenheit;
        double celsius;

        String acumulador = "";

        for (int i = 0; i <= 20; i++) {

            fahrenheit = 20 + (i * 4);

            celsius = (fahrenheit - 32) * 5 / 9;

            acumulador = acumulador + String.format(
                    "Operación(%d) Fahrenheit: %.2f ===> Celcius: %.2f%n",
                    i, fahrenheit, celsius
            );
        }

        System.out.println(acumulador);
    }
}
    
    

