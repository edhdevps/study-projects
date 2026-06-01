// resposta 1:
import java.util.Scanner;

public class condic2 {
	static int positivos;
	static int negativos;
	static int zeros;

	public static void main (String [] args) {

	Scanner input = new Scanner(System.in);

	for (int i = 1; i<=5; i++) {
		
		System.out.println("Digite o número " + i + " : ");
		int num = input.nextInt();
		if (num > 0) {
			positivos++;
		} else if (num == 0) {
			zeros++;
			}
			else {
			negativos++;
			}
		}
	input.close();
	System.out.println("Positivos: " + positivos);
	System.out.println("Negativos: " + negativos);
	System.out.println("Zeros: " + zeros);
	}
}