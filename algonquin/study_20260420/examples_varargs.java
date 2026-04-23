// 1️⃣ A classe — o "container" do código
public class examples_varargs {

    // 2️⃣ O método main — o ponto de entrada, onde o Java começa a executar
    public static void main(String[] args) {

        // 3️⃣ Aqui você CHAMA os métodos que quiser testar
        somar(1, 2, 3);

    }

    // Os métodos ficam FORA do main, mas DENTRO da classe
    static int somar(int... numeros) {
        int total = 0;
        for (int numero : numeros) {
            total += numero;
        }
        System.out.println("O total é: " + total);
        return total;
    }
}