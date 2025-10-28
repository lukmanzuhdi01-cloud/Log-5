import java.util.Scanner;
public class Log {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nilaiMtk;
        int nilaiInggris;
        int fisika;

        System.out.print("Masukkan nilai Matematika: ");
        nilaiMtk = scanner.nextInt();

        System.out.print("Masukkan nilai Bahasa Inggris: ");
        nilaiInggris = scanner.nextInt();

        System.out.print("Masukkan nilai Fisika: ");
        fisika = scanner.nextInt();

        if (nilaiMtk == 75 && nilaiInggris != 75){
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak lulus Lulus");
        }
        if (nilaiInggris > 90 || fisika < 75){
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak lulus Lulus");

        }
    }
}