
    // Exercise 1
    // Básico: Crie um programa que declare um array de inteiros com 5 posições, 
    // peça ao usuário para preenchê-lo via Scanner e, ao final, 
    // exiba os números na ordem inversa.
import java.util.Scanner;
public class Arr1practice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int n = 0; n < 5; n++) {
            System.out.println("Digite o " + ( n + 1 ) + "º número inteiro: ");
            numbers[n] = scanner.nextInt();

        }

        System.out.println("\nOs números digitados em ordem inversa são:");
        for (int i = numbers.length - 1; i >=0; i--) {
            System.out.println(numbers[i]);
        }
        scanner.close();
    }
    
}
