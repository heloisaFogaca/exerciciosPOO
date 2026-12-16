import java.util.Scanner;

public class MediaMat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o nome do(a) aluno(a):");
        String nome = scanner.nextLine();

        double[] notas = new double[4];
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Informe a nota número " + (i + 1) + " do aluno");
            notas[i] = scanner.nextDouble();
        }

        System.out.println("A média do(a) aluno(a) " + nome + " é " + media(notas));
    }

    public static double media(double... notas) {
        if (notas.length == 0) {
            return 0;
        }
        double total = 0;
        for (double nota : notas) {
            total += nota;
        }
        return total / notas.length;
    }
}
