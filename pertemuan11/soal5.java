package pertemuan11;

import java.util.Scanner;
import java.util.InputMismatchException;

public class soal5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            try {
                System.out.print("Masukkan angka A: ");
                int a = sc.nextInt();

                System.out.print("Masukkan angka B: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);

                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.next();

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan angka 0!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
