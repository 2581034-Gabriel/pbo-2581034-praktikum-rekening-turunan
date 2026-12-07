public class BankTurunan {
    public static void main(String[] args) {
        Tabungan tabungan = new Tabungan("101", "Ani", 1000000, 2.5);

        System.out.println("========== REKENING AWAL ==========");
        tabungan.cetakInfo();

        System.out.println();
        System.out.println("============ TRANSAKSI ============");
        // tarik() milik Rekening dipakai apa adanya oleh Tabungan
        boolean ok = tabungan.tarik(1500000);
        System.out.printf("%-26s: %s%n", "Tabungan tarik 1.500.000", ok ? "Berhasil" : "Ditolak");
        int bunga = tabungan.tambahBunga();
        System.out.printf("%-26s: %s%n", "Bunga tabungan", "Rp" + String.format(java.util.Locale.GERMANY, "%,d", bunga));

        System.out.println();
        System.out.println("========== REKENING AKHIR =========");
        tabungan.cetakInfo();
    }
}