import java.util.Scanner;

public class Volume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o raio da lata de óleo: ");
        double raio = sc.nextDouble();

        System.out.println("Informe a altura da lata de óleo: ");
        double altura = sc.nextDouble();

        System.out.println("O volume da lata de óleo é: " + volumeCilindro(raio, altura));
    }

    /**
     * Volume de um cilindro: π × raio² × altura.
     */
    public static double volumeCilindro(double raio, double altura) {
        return Math.PI * raio * raio * altura;
    }
}
