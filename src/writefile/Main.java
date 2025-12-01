import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // 1) Menulis ke file (data.txt)
        try (FileWriter writer = new FileWriter("data.txt")) {
            writer.write("Belajar File I/O dan Exception Handling di Java.\n");
            writer.write("Ini contoh tugas Meeting 10.\n");
            System.out.println("File data.txt berhasil dibuat dan ditulis.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis file: " + e.getMessage());
            // Untuk debugging, bisa pakai e.printStackTrace();
        }

        // 2) Membaca file (data.txt)
        try (Scanner reader = new Scanner(new File("data.txt"))) {
            System.out.println("\nIsi file data.txt:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan: " + e.getMessage());
        }
    }
}
