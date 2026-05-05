public class PaketWisata {
    private int idPaket;
    private String namaPaket;
    private int durasiHari;
    private double harga;

    public PaketWisata(int idPaket, String namaPaket, int durasiHari, double harga) {
        this.idPaket = idPaket;
        this.namaPaket = namaPaket;
        this.durasiHari = durasiHari;
        this.harga = harga;
    }

    public int getIdPaket() { return idPaket; }
    public String getNamaPaket() { return namaPaket; }
    public int getDurasiHari() { return durasiHari; }
    public double getHarga() { return harga; }
}