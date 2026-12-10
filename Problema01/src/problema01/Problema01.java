/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

/**
 *
 * @author SALASC
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int total1 = 0;
        int total2 = 0;
        int total3 = 0;
        int total4 = 0;

        for (int i = 30; i >= 10; i--) {

            int numero1 = i;
            int numero2 = i * 2;
            int numero3 = i * 3;
            int numero4 = i * 4;

            System.out.println(numero1 + "-" + numero2 + "-" + numero3 + "-" + numero4);

            total1 = total1 + numero1;
            total2 = total2 + numero2;
            total3 = total3 + numero3;
            total4 = total4 + numero4;
        }

        System.out.println("Totales = " + total1 + "-" + total2 + "-" + total3 + "-" + total4);
    }
}
    
 
