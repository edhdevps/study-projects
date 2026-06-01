import java.util.Scanner;
public class TabuadaInteligente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número para ver sua tabuada: ");
        int num = scanner.nextInt();
        
        for (int i = 1; i <= 10; i++) {
            int result = num * i;
            result = num * i;
            if (result > 20) {
                System.out.println(num + " x " + i + " = " + result);
            }
        }
        scanner.close();
    }
}
