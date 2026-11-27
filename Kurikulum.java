public class Kurikulum {
    private static final String KODE_SKRIPSI = "SKR";

    private final DaftarTaut<MataKuliah> semuaMK = new DaftarTaut<>();

    public void tambahMK(MataKuliah mk) {
        semuaMK.tambah(mk);
    }

    public MataKuliah cari(String kode) {
        for (Node<MataKuliah> n = semuaMK.kepala; n != null; n = n.berikut) {
            if (n.isi.kode.equalsIgnoreCase(kode)) return n.isi;
        }
        return null;
    }

    public void tambahPrasyarat(String kodePrasyarat, String kodeMK) {
        MataKuliah pra = cari(kodePrasyarat);
        MataKuliah mk = cari(kodeMK);
        if (pra == null || mk == null) {
            System.err.println("Relasi dilewati, kode tidak dikenal: " + kodePrasyarat + " -> " + kodeMK);
            return;
        }
        mk.tambahPrasyarat(pra);
    }

    public void resetKelulusan() {
        for (Node<MataKuliah> n = semuaMK.kepala; n != null; n = n.berikut) {
            n.isi.lulus = false;
        }
    }

    public void tandaiLulus(String kode) {
        MataKuliah mk = cari(kode);
        if (mk == null) {
            System.err.println("Kode lulus tidak dikenal: " + kode);
            return;
        }
        mk.lulus = true;
    }

    private boolean semuaSelainSkripsiLulus() {
        for (Node<MataKuliah> n = semuaMK.kepala; n != null; n = n.berikut) {
            if (!n.isi.kode.equals(KODE_SKRIPSI) && !n.isi.lulus) return false;
        }
        return true;
    }

    private String prasyaratKurang(MataKuliah mk) {
        StringBuilder sb = new StringBuilder();
        for (Node<MataKuliah> n = mk.prasyarat.kepala; n != null; n = n.berikut) {
            if (n.isi.lulus) continue;
            if (sb.length() > 0) sb.append(", ");
            sb.append(n.isi.kode);
        }
        return sb.toString();
    }

    public void tampilkan(String semesterDepan) {
        DaftarTaut<MataKuliah> bisa = new DaftarTaut<>();
        DaftarTaut<String> belum = new DaftarTaut<>();

        for (Node<MataKuliah> n = semuaMK.kepala; n != null; n = n.berikut) {
            MataKuliah mk = n.isi;
            if (mk.lulus) continue;

            if (mk.kode.equals(KODE_SKRIPSI)) {
                if (semuaSelainSkripsiLulus()) {
                    bisa.tambah(mk);
                } else {
                    belum.tambah(mk.kode + ": belum lulus semua MK wajib");
                }
                continue;
            }

            if (!mk.dibukaPada(semesterDepan)) continue;

            String kurang = prasyaratKurang(mk);
            if (kurang.isEmpty()) {
                bisa.tambah(mk);
            } else {
                belum.tambah(mk.kode + ": belum lulus " + kurang);
            }
        }

        System.out.println("Daftar MK yang bisa diambil:");
        if (bisa.kosong()) {
            System.out.println("  (tidak ada)");
        }
        int no = 1;
        for (Node<MataKuliah> n = bisa.kepala; n != null; n = n.berikut, no++) {
            MataKuliah mk = n.isi;
            System.out.printf("%2d. %-5s %-28s %d SKS%n", no, mk.kode, mk.nama, mk.sks);
        }

        System.out.println();
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        if (belum.kosong()) {
            System.out.println("  (tidak ada)");
        }
        for (Node<String> n = belum.kepala; n != null; n = n.berikut) {
            System.out.println(n.isi);
        }
    }
}