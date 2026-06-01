// Lógica: Escreva um método que receba um array de inteiros 
// e retorne a média aritmética de todos os elementos.
import java.util.Scanner;

public class Arr2practice {
    public static void main(String[] arg) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        double avgnumbers;
        double sum = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Digite o " + ( i + 1 ) + "º número inteiro: ");
            numbers[i] = scanner.nextInt();
        }
        for (double sharp : numbers) {
            sum += sharp;
        }
        avgnumbers = sum / numbers.length;
        System.out.println("A média dos números é: " + avgnumbers);
        scanner.close();


    }
    
}
