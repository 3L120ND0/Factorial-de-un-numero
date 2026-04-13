
package factorialdeunnumero;
import java.util.Scanner;

public class Factorialdeunnumero {
    public static void main(String[] args) {
         Scanner sc = new Scanner (System.in);
         
         System.out.print("Ingresa un numero entero: ");
         int n = sc.nextInt();
         
         long factorial = 1;
         
         for (int i = 1; i <= n; i++) {
             factorial *= i;
         }
         System.out.println("El factor de "+ n + " es: " + factorial);
         
         sc.close();
    }
    
}
