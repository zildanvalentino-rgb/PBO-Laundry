JAWABAN SOAL 1 2 3 4 5 

SOAL1 
## Soal 1 — Tebak Output (try, catch, finally)

### 1. Penjelasan Program
Pada soal ini terdapat penggunaan `try`, `catch`, dan `finally` untuk memahami bagaimana Java menangani kesalahan (Exception).
Program menggunakan array yang berisi tiga angka, yaitu 10, 20, dan 30. Kemudian program mencoba menampilkan data array pada indeks ke-3. Hal tersebut menyebabkan error karena indeks array yang tersedia hanya 0, 1, dan 2.

### 2. Coding Program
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

### 3. Hasil Output Program
```text
A
C
D
E
```

### 4. Penjelasan Output

- **A** muncul karena perintah `System.out.println("A")` dijalankan terlebih dahulu di dalam blok `try`.
- Program mengalami error pada `angka[3]` karena indeks ke-3 tidak tersedia di dalam array.
- **B** tidak muncul karena program langsung berpindah ke blok `catch` setelah terjadi error.
- **C** muncul karena blok `catch` berhasil menangani error `ArrayIndexOutOfBoundsException`.
- **D** tetap muncul karena blok `finally` akan dijalankan meskipun terjadi error.
- **E** muncul karena perintah tersebut berada di luar blok `try-catch-finally`, sehingga program tetap melanjutkan proses setelah blok selesai.

SOAL2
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

SOAL3
Pada program Soal 3 terdapat dua kesalahan, yaitu:

1. Urutan `catch` salah. `catch (Exception e)` tidak boleh diletakkan sebelum `catch (InputMismatchException e)` karena `Exception` merupakan induk dari `InputMismatchException`. Akibatnya, bagian `catch` kedua tidak bisa dijalankan dan menyebabkan error.
2. Pada bagian `catch (InputMismatchException e)` tidak terdapat perintah `sc.next()` untuk membuang input yang salah. Akibatnya, program akan terus membaca input yang sama dan mengalami perulangan terus-menerus.
 code:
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

Contoh Output Program:
Percobaan pertama: Pengguna memasukkan huruf
```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```
Percobaan kedua: Pengguna langsung memasukkan angka
```text
Masukkan umur: 19
Umur: 19
```
 Penjelasan Output
- `Masukkan umur:` digunakan untuk meminta pengguna memasukkan umur.
- Ketika pengguna memasukkan huruf seperti `abc`, program mengalami `InputMismatchException` karena input harus berupa angka.
- Pesan `Harus berupa angka!` muncul karena kesalahan ditangani oleh blok `catch`.
- Perintah `sc.next()` digunakan untuk membuang input yang salah agar program bisa menerima input berikutnya.
- Program kembali mengulang karena menggunakan `while (true)`.
- Ketika pengguna memasukkan angka yang benar, program menampilkan umur yang dimasukkan.
- Perintah `break` digunakan untuk menghentikan perulangan setelah input berhasil.

