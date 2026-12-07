public class Giro extends Rekening {
    private int batasOverdraft;

    public Giro(String nomor, String pemilik, int saldo, int batasOverdraft) {
        super(nomor, pemilik, saldo);
        this.batasOverdraft = batasOverdraft;
    }

    // Percobaan akses field private parent: System.out.println(nomor);
    // Pesan error dari compiler:
    //   error: nomor has private access in Rekening
    // Penyebab: field nomor di Rekening private, jadi tidak bisa disebut langsung di child.
    // Solusi: pakai getter getNomor() atau jadikan protected. Baris percobaan sudah dihapus.

    // Giro boleh minus sampai -batasOverdraft
    @Override
    public boolean tarik(int jumlah) {
        if (jumlah <= 0 || saldo - jumlah < -batasOverdraft) {
            return false;
        }
        saldo -= jumlah;
        return true;
    }

    @Override
    public void cetakInfo() {
        super.cetakInfo();
        System.out.println("      Giro, batas overdraft " + formatRupiah(batasOverdraft));
    }
}