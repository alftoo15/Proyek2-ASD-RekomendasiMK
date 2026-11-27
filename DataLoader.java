import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class DataLoader {
    private static final String KUNCI_SEMESTER = "semester_berikutnya=";
    private static final String KUNCI_LULUS = "lulus=";

    public static void muatMataKuliah(String path, Kurikulum k) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();
            String baris;
            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.isEmpty()) continue;
                String[] p = baris.split(";");
                if (p.length < 5) {
                    System.err.println("Baris matakuliah dilewati: " + baris);
                    continue;
                }
                try {
                    k.tambahMK(new MataKuliah(p[0].trim(), p[1].trim(),
                            Integer.parseInt(p[2].trim()), Integer.parseInt(p[3].trim()), p[4].trim()));
                } catch (NumberFormatException e) {
                    System.err.println("SKS/semester bukan angka: " + baris);
                }
            }
        }
    }

    public static void muatPrasyarat(String path, Kurikulum k) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();
            String baris;
            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.isEmpty()) continue;
                String[] p = baris.split(";");
                if (p.length < 2) continue;
                k.tambahPrasyarat(p[0].trim(), p[1].trim());
            }
        }
    }

    public static String muatMahasiswa(String path, Kurikulum k) throws IOException {
        k.resetKelulusan();
        String semester = "";
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.startsWith(KUNCI_SEMESTER)) {
                    semester = baris.substring(KUNCI_SEMESTER.length()).trim();
                } else if (baris.startsWith(KUNCI_LULUS)) {
                    String isi = baris.substring(KUNCI_LULUS.length()).trim();
                    if (isi.isEmpty()) continue;
                    for (String kode : isi.split(",")) {
                        k.tandaiLulus(kode.trim());
                    }
                }
            }
        }
        return semester;
    }
}