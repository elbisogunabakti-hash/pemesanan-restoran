public class Menu {
    private String idMenu;
    private String nama;
    private double harga;
    private String kategori;
    private int stok;
    
    public Menu(String idMenu, String nama, double harga, String kategori, int stok) {
        this.idMenu = idMenu;
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
        this.stok = stok;
    }
    
    public void kurangiStok(int jumlah) {
        if (stok >= jumlah) {
            stok -= jumlah;
        }
    }
    
    public void lihatData() {
        System.out.println(idMenu + " - " + nama + " - Rp " + harga + " (" + kategori + ") - Stok: " + stok);
    }
    
    public String getIdMenu() { return idMenu; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }
    public String getKategori() { return kategori; }
}