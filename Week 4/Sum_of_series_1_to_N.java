/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sum_of_series_1_to_n;
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class Sum_of_series_1_to_N {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of N: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
            sum = sum + i;
        }

        System.out.println("\nSum of series = " + sum);
    }
    
}
