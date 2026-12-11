JAWABAN SOAL 1 2 3 4 5 

*** Soal 1 — Tebak Output (try, catch, finally) ***
1. Penjelasan Program:
Pada soal ini terdapat penggunaan `try`, `catch`, dan `finally` untuk memahami bagaimana Java menangani kesalahan (Exception).
Program menggunakan array yang berisi tiga angka, yaitu 10, 20, dan 30. Kemudian program mencoba menampilkan data array pada indeks ke-3. Hal tersebut menyebabkan error karena indeks array yang tersedia hanya 0, 1, dan 2.

2. Coding Program:
```java
public class Soal1 {
    public static void main(String[] args) {

        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");

        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}
```
3. Hasil Output Program:
A,C,D,E
4. Penjelasan Output:
- **A** muncul karena perintah `System.out.println("A")` dijalankan terlebih dahulu di dalam blok `try`.
- Program mengalami error pada `angka[3]` karena indeks ke-3 tidak tersedia di dalam array.
- **B** tidak muncul karena program langsung berpindah ke blok `catch` setelah terjadi error.
- **C** muncul karena blok `catch` berhasil menangani error `ArrayIndexOutOfBoundsException`.
- **D** tetap muncul karena blok `finally` akan dijalankan meskipun terjadi error.
- **E** muncul karena perintah tersebut berada di luar blok `try-catch-finally`, sehingga program tetap melanjutkan proses setelah blok selesai.

*** Soal 2 — Identifikasi Jenis Exception ***
No.	Jenis Exception:
1	ArithmeticException	
    Penyebab:
    Pembagian dengan angka 0.
  
    Jenis Exception:
2	NullPointerException
    Penyebab:
	Mengakses length dari String yang bernilai null.
   
    Jenis Exception:
3	NumberFormatException
     Penyebab:
	Mengubah tulisan "sepuluh" menjadi integer.
    
    Jenis Exception:
4	ArrayIndexOutOfBoundsException	
    Penyebab:
    Mengakses indeks array yang tidak tersedia.

*** Soal 3 — Cari dan Perbaiki Bug (Debugging) ***
1. Pada program Soal 3 terdapat dua kesalahan, yaitu:

1. Urutan `catch` salah. `catch (Exception e)` tidak boleh diletakkan sebelum `catch (InputMismatchException e)` karena `Exception` merupakan induk dari `InputMismatchException`. Akibatnya, bagian `catch` kedua tidak bisa dijalankan dan menyebabkan error.
2. Pada bagian `catch (InputMismatchException e)` tidak terdapat perintah `sc.next()` untuk membuang input yang salah. Akibatnya, program akan terus membaca input yang sama dan mengalami perulangan terus-menerus.

2. code program:
```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }   
}
```

3. Contoh Output Program:
Percobaan pertama: Pengguna memasukkan huruf

Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
Percobaan kedua: Pengguna langsung memasukkan angka
Masukkan umur: 19
Umur: 19

4. Penjelasan Output
- `Masukkan umur:` digunakan untuk meminta pengguna memasukkan umur.
- Ketika pengguna memasukkan huruf seperti `abc`, program mengalami `InputMismatchException` karena input harus berupa angka.
- Pesan `Harus berupa angka!` muncul karena kesalahan ditangani oleh blok `catch`.
- Perintah `sc.next()` digunakan untuk membuang input yang salah agar program bisa menerima input berikutnya.
- Program kembali mengulang karena menggunakan `while (true)`.
- Ketika pengguna memasukkan angka yang benar, program menampilkan umur yang dimasukkan.
- Perintah `break` digunakan untuk menghentikan perulangan setelah input berhasil.


*** Soal 4 — Penggunaan throw dan throws ***
1. Penjelasan Program:
Pada soal ini saya diminta membuat program penarikan saldo menggunakan Java. Program ini memiliki dua kondisi yang harus diperiksa, yaitu jumlah penarikan tidak boleh kurang dari atau sama dengan 0 dan jumlah penarikan tidak boleh melebihi saldo yang tersedia.

Di dalam program ini saya menggunakan throw untuk menampilkan pesan kesalahan dan throws untuk memberi tahu bahwa method bisa menghasilkan exception.

2. Coding Program:

```java
package pertemuan11;

public class soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: "
                + (saldo - jumlah));
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

3. Hasil Output Program:
Error: Saldo tidak mencukupi

4. Penjelasan Output:
- Program memanggil method `tarikSaldo(50000, 100000)`.
- Angka 50000 merupakan saldo awal, sedangkan 100000 merupakan jumlah uang yang ingin ditarik.
- Program memeriksa apakah jumlah penarikan kurang dari atau sama dengan 0. Pada percobaan ini kondisinya tidak terpenuhi.
- Selanjutnya program memeriksa apakah jumlah penarikan lebih besar dari saldo.
- Karena 100000 lebih besar dari 50000, maka program menjalankan `throw new Exception` dengan pesan "Saldo tidak mencukupi".
- Pesan kesalahan ditangkap oleh `catch`.
- Method `e.getMessage()` digunakan untuk mengambil pesan error yang sudah dibuat.


*** Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally) ***
1. Penjelasan Program:
Program ini digunakan untuk menghitung pembagian dua angka yang dimasukkan oleh pengguna. Kalau input berupa huruf atau angka kedua bernilai 0, program akan menampilkan pesan error dan meminta pengguna mencoba lagi.

2. Coding Program:

```java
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
```

3. Contoh Output:

Masukkan angka A: 20
Masukkan angka B: 0
Tidak bisa membagi dengan angka 0!
--- Proses pengecekan selesai ---

Masukkan angka A: 20
Masukkan angka B: 5
Hasil pembagian: 4
--- Proses pengecekan selesai ---

4. Penjelasan Output:
Ketika angka kedua diisi 0, program menampilkan pesan error karena tidak bisa melakukan pembagian dengan nol. Setelah itu program mengulang input kembali. Saat angka yang dimasukkan sudah benar, hasil pembagian akan ditampilkan.



