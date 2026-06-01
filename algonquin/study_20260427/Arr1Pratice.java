import java.util.Scanner;

public class Arr1Pratice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        System.out.println("Números digitados:");
        for (int num : numbers) {
            System.out.println(num);
        }
        
        scanner.close();
    } 
}
