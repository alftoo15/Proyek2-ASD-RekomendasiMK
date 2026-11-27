public class MataKuliah {
    final String kode;
    final String nama;
    final int sks;
    final int semester;
    final String periode;
    boolean lulus;
    final DaftarTaut<MataKuliah> prasyarat = new DaftarTaut<>();

    public MataKuliah(String kode, String nama, int sks, int semester, String periode) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.periode = periode;
    }

    public void tambahPrasyarat(MataKuliah mk) {
        if (!prasyarat.berisi(mk)) {
            prasyarat.tambah(mk);
        }
    }

    public boolean dibukaPada(String semesterDepan) {
        return periode.equalsIgnoreCase(semesterDepan) || periode.equalsIgnoreCase("Keduanya");
    }
}