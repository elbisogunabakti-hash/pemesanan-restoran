import java.util.ArrayList;
import java.util.Date;

public class Pesanan {
    private String idPesanan;
    private Date tanggal;
    private ArrayList<ItemPesanan> items;
    private double total;
    private String status;
    
    public Pesanan(String idPesanan) {
        this.idPesanan = idPesanan;
        this.tanggal = new Date();
        this.items = new ArrayList<>();
        this.total = 0;
        this.status = "Aktif";
    }
    
    public void tambahItem(Menu menu, int quantity) {
        ItemPesanan item = new ItemPesanan(menu, quantity);
        items.add(item);
        hitungTotal();
    }
    
    public void hitungTotal() {
        total = 0;
        for (ItemPesanan item : items) {
            total += item.getSubtotal();
        }
    }
    
    public boolean prosesPembayaran(double jumlahBayar) {
        if (jumlahBayar >= total) {
            this.status = "Lunas";
            return true;
        }
        return false;
    }
    
    public void lihatData() {
        System.out.println(idPesanan + " - Total: Rp " + total + " - Status: " + status);
    }
    
    public void lihatDetail() {
        System.out.println("\nDetail Pesanan " + idPesanan + ":");
        for (ItemPesanan item : items) {
            System.out.println("  " + item.getMenu().getNama() + " x" + item.getQuantity() + " = Rp " + item.getSubtotal());
        }
        System.out.println("Total: Rp " + total);
        System.out.println("Status: " + status);
    }
    
    public String getIdPesanan() { return idPesanan; }
    public double getTotal() { return total; }
    public String getStatus() { return status; }
    public ArrayList<ItemPesanan> getItems() { return items; }
}