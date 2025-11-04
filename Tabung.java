import java.util.Scanner;

public class Tabung {
    public static double volume(double r, double t) {
        return Math.PI * r * r * t;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari (r): ");
        if (!input.hasNextDouble()) {
            System.out.println("Input jari-jari tidak valid.");
            input.close();
            return;
        }
        double r = input.nextDouble();
        if (r < 0) {
            System.out.println("Jari-jari harus >= 0.");
            input.close();
            return;
        }

        System.out.print("Masukkan tinggi (t): ");
        if (!input.hasNextDouble()) {
            System.out.println("Input tinggi tidak valid.");
            input.close();
            return;
        }
        double t = input.nextDouble();
        if (t < 0) {
            System.out.println("Tinggi harus >= 0.");
            input.close();
            return;
        }

        double vol = volume(r, t);
        System.out.printf("Volume tabung dengan jari-jari %.2f dan tinggi %.2f adalah %.2f%n", r, t, vol);
        input.close();
    }
}

