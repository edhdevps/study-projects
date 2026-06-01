import java.util.Scanner;

public class condic3 {

    public static void main(String [] args) {
        int eavensum = 0;
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i<=10; i++) {
            System.out.println("Digite o número " + i + " : ");
            int num = scanner.nextInt();
            if (num % 2 == 0) {
                eavensum += num;
            }
        }
        scanner.close();
        System.out.println("A soma dos números pares é: " + eavensum);
    }
}