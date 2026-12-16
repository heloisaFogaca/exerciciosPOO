import java.util.Scanner;

public class Temperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe a temperatura em Celsius (°C):");
        double celsius = scanner.nextDouble();

        System.out.println("Temperatura em Fahrenheit: " + paraFahrenheit(celsius) + " °F");
        System.out.println("Temperatura em Kelvin: " + paraKelvin(celsius) + " K");
        System.out.println("Temperatura em Réaumur: " + paraReaumur(celsius) + " °Ré");
        System.out.println("Temperatura em Rankine: " + paraRankine(celsius) + " °Ra");
    }

    public static double paraFahrenheit(double celsius) {
        return celsius * 1.8 + 32;
    }

    public static double paraKelvin(double celsius) {
        return celsius + 273.15;
    }

    public static double paraReaumur(double celsius) {
        return celsius * 0.8;
    }

    public static double paraRankine(double celsius) {
        return paraFahrenheit(celsius) + 459.67;
    }
}
