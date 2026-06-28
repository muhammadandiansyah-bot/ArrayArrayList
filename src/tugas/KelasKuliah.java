// Nama  : [Muhammad Andiansyah]
// NPM   : [2410010293]
package tugas;

import java.util.ArrayList;

public class KelasKuliah {
    // ArrayList untuk menyimpan objek Mahasiswa
    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    // Menambah satu mahasiswa ke daftar
    public void tambahMahasiswa(Mahasiswa m) {
        daftarMahasiswa.add(m);
    }

    // Menampilkan seluruh data mahasiswa beserta nomor urut
    public void tampilkanSemua() {
        System.out.println("== Daftar Mahasiswa ==");
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            Mahasiswa m = daftarMahasiswa.get(i);
            System.out.println((i + 1) + ". " + m.info());
        }
        System.out.println("Total data: " + daftarMahasiswa.size() + " mahasiswa");
    }

    // Menghitung rata-rata nilai seluruh mahasiswa
    public double hitungRataRata() {
        if (daftarMahasiswa.isEmpty()) return 0;
        double total = 0;
        for (Mahasiswa m : daftarMahasiswa) {
            total += m.getNilai();
        }
        return total / daftarMahasiswa.size();
    }

    // Menghitung jumlah mahasiswa yang lulus (nilai >= 60)
    public int jumlahLulus() {
        int lulus = 0;
        for (Mahasiswa m : daftarMahasiswa) {
            if (m.lulus()) lulus++;
        }
        return lulus;
    }

    // Mengembalikan jumlah mahasiswa saat ini
    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }
}
