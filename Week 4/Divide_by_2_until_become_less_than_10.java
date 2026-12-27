/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package divide_by_2_until_become_less_than_10;
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class Divide_by_2_until_become_less_than_10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double n = sc.nextDouble();

        while (n >= 10) {
            n = n / 2;
            System.out.println(n);
        }
    }
    
}
