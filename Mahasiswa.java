import java.util.Locale;

// ============================================================
// Class Mahasiswa  (dibuat terpisah dari Main class - prinsip OOP)
// ============================================================
public class Mahasiswa {
    // --- Atribut (enkapsulasi: ipk dibuat private) ---
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;   // private -> hanya bisa diakses lewat getter/setter

    // --- Constructor: menginisialisasi data mahasiswa ---
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // --- Getter & Setter untuk atribut ipk (Soal 2) ---
    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public String getNim() {
        return nim;
    }

    // --- Method menampilkan data mahasiswa (Soal 1) ---
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        // format 2 desimal (mis. 3.40) agar sesuai contoh output soal
        System.out.println("IPK: " + String.format(Locale.US, "%.2f", ipk));
    }

    // --- Method cek status kelulusan (Soal 2) ---
    public String cekKelulusan() {
        return (ipk >= 3.00) ? "Lulus" : "Belum Lulus";
    }

    // --- Method memperbarui IPK (Soal 2) ---
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    // --- Method menentukan predikat akademik (Soal 3) ---
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }
}
