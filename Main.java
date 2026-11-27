import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Pemakaian: java Main matakuliah.csv prasyarat.csv mhs_xx.txt");
            return;
        }
        Kurikulum kurikulum = new Kurikulum();
        try {
            DataLoader.muatMataKuliah(args[0], kurikulum);
            DataLoader.muatPrasyarat(args[1], kurikulum);
            String semester = DataLoader.muatMahasiswa(args[2], kurikulum);
            if (semester.isEmpty()) {
                System.out.println("semester_berikutnya tidak ditemukan di " + args[2]);
                return;
            }
            kurikulum.tampilkan(semester);
        } catch (IOException e) {
            System.out.println("Gagal membaca berkas: " + e.getMessage());
        }
    }
}