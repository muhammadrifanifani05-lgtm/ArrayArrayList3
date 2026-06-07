package tugas;

// Nama : Rifani
// NPM  : 2410010156

public class MainTugas {

    public static void main(String[] args) {

        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Kecerdasan Buatan"
        };

        System.out.println("Daftar Mata Kuliah:");

        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Zaini", "2410010154", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Tamami", "2410010155", 70));
        kelas.tambahMahasiswa(new Mahasiswa("Rifani", "2410010156", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Darmawan", "2410010157", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Arifin", "2410010158", 60));

        System.out.println("\nData Mahasiswa:");
        kelas.tampilkanSemua();

        System.out.println("\nRata-rata : " + kelas.hitungRataRata());
        System.out.println("Jumlah Lulus : " + kelas.jumlahLulus());

        kelas.tambahMahasiswa(
    new Mahasiswa("Wahyu", "2410010159", 88)
        );

        System.out.println(
            "\nJumlah Mahasiswa Terbaru : "
            + kelas.jumlahMahasiswa()
        );
    }
}