// Nama  : [Muhammad Andiansyah]
// NPM   : [2410010293]
package tugas;

public class MainTugas {
    public static void main(String[] args) {

        // =============================================
        // Poin 4: Array String daftar mata kuliah (ukuran tetap)
        // =============================================
        String[] mataKuliah = {
            "Pemrograman Berbasis Objek 1",
            "Basis Data",
            "Algoritma dan Struktur Data"
        };

        System.out.println("== Daftar Mata Kuliah ==");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println((i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        // =============================================
        // Membuat objek KelasKuliah dan menambah minimal 5 mahasiswa
        // =============================================
        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Andi Pratama",   "2301001", 85.0));
        kelas.tambahMahasiswa(new Mahasiswa("Budi Santoso",   "2301002", 55.0));
        kelas.tambahMahasiswa(new Mahasiswa("Citra Dewi",     "2301003", 72.5));
        kelas.tambahMahasiswa(new Mahasiswa("Dian Rahayu",    "2301004", 90.0));
        kelas.tambahMahasiswa(new Mahasiswa("Eko Prasetyo",   "2301005", 48.0));

        // Tampilkan seluruh data awal
        kelas.tampilkanSemua();
        System.out.println();

        // =============================================
        // Poin 5: Tampilkan rata-rata dan jumlah lulus
        // =============================================
        System.out.printf("Rata-rata nilai    : %.2f%n", kelas.hitungRataRata());
        System.out.println("Jumlah lulus       : " + kelas.jumlahLulus() + " mahasiswa");
        System.out.println();

        // =============================================
        // Poin 6: Tambah satu mahasiswa baru, tampilkan jumlah terbaru
        // =============================================
        System.out.println("-- Menambah mahasiswa baru --");
        kelas.tambahMahasiswa(new Mahasiswa("Fani Kusuma", "2301006", 78.0));
        System.out.println("Mahasiswa baru ditambahkan: Fani Kusuma (2301006) - Nilai: 78.0");
        System.out.println("Jumlah data terbaru: " + kelas.jumlahMahasiswa() + " mahasiswa");
        System.out.println();

        // Tampilkan seluruh data setelah penambahan
        kelas.tampilkanSemua();
        System.out.println();

        // Tampilkan kembali ringkasan akhir
        System.out.printf("Rata-rata nilai    : %.2f%n", kelas.hitungRataRata());
        System.out.println("Jumlah lulus       : " + kelas.jumlahLulus() + " mahasiswa");
        System.out.println("Jumlah tidak lulus : " + (kelas.jumlahMahasiswa() - kelas.jumlahLulus()) + " mahasiswa");
    }
}
