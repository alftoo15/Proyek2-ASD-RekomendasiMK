public class DaftarTaut<T> {
    Node<T> kepala;
    private Node<T> ekor;
    private int jumlah;

    public void tambah(T isi) {
        Node<T> baru = new Node<>(isi);
        if (kepala == null) {
            kepala = baru;
        } else {
            ekor.berikut = baru;
        }
        ekor = baru;
        jumlah++;
    }

    public boolean berisi(T cari) {
        for (Node<T> n = kepala; n != null; n = n.berikut) {
            if (n.isi.equals(cari)) return true;
        }
        return false;
    }

    public int ukuran() {
        return jumlah;
    }

    public boolean kosong() {
        return jumlah == 0;
    }
}