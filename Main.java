import java.util.Scanner;

// ============================================================
// Class Main (program utama)
// ============================================================
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Soal 1: membuat 5 objek Mahasiswa dan menyimpannya ke array ---
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20);

        // Tampilkan seluruh data mahasiswa menggunakan loop
        System.out.println("=== Data Mahasiswa ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            System.out.println();
        }

        // --- Soal 2: update IPK berdasarkan input pengguna ---
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = input.nextLine();
        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();

        boolean ketemu = false;
        for (Mahasiswa m : daftar) {
            if (m.getNim().equals(nimCari)) {       // cari mahasiswa sesuai NIM
                m.updateIpk(ipkBaru);               // perbarui IPK lewat method
                ketemu = true;
                System.out.println("Data berhasil diperbarui!\n");

                // Tampilkan kembali info + status kelulusan
                System.out.println("=== Data Mahasiswa ===");
                m.tampilkanInfo();
                System.out.println("Status: " + m.cekKelulusan());
                System.out.println();
                break;
            }
        }
        if (!ketemu) {
            System.out.println("NIM tidak ditemukan!\n");
        }

        // --- Soal 3: menampilkan predikat akademik seluruh mahasiswa ---
        System.out.println("=== Predikat Akademik Seluruh Mahasiswa ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            System.out.println("Status: " + m.cekKelulusan());
            System.out.println("Predikat: " + m.hitungPredikat());
            System.out.println();
        }

        input.close();
    }
}
