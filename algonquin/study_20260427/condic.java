import java.util.Scanner;

public class condic {
    int number;
    boolean primo () {

        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
    boolean temraizquadradaexata () {
        if (number < 0) {
            return false;
        }
        double raiz = Math.sqrt(number);
        if (raiz == (int) raiz) {
            return true;
        }
        return false;
    }
    boolean isEven () {
        return number % 2 == 0;
    }
    void positivoNegativoZero () {
        if (number > 0) {
            System.out.println("The number " + number + " is positive.");
        } else if (number == 0) {
            System.out.println("The number " + number + " is zero.");
        } else {
            System.out.println("The number " + number + " is negative.");
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter an integer number: ");
        int Imputnumber = scanner.nextInt();
        condic obj = new condic();
        obj.number = Imputnumber;
        obj.positivoNegativoZero();
        if (obj.primo()) {
            System.out.println("The number " + obj.number + " is prime.");
        } else {
            System.out.println("The number " + obj.number + " is not prime.");
        }
        if (obj.temraizquadradaexata()) {
            System.out.println("The number " + obj.number + " has an exact square root.");
        } else {
            System.out.println("The number " + obj.number + " does not have an exact square root.");
        }
        if (obj.isEven()) {
            System.out.println("The number " + obj.number + " is even.");
        } else {
            System.out.println("The number " + obj.
            number + " is odd.");
        }
        scanner.close();
    }
}