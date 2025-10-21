public class ItemPesanan {
    private Menu menu;
    private int quantity;
    private double subtotal;
    
    public ItemPesanan(Menu menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
        hitungSubtotal();
    }
    
    public void hitungSubtotal() {
        this.subtotal = menu.getHarga() * quantity;
    }
    
    public Menu getMenu() { return menu; }
    public int getQuantity() { return quantity; }
    public double getSubtotal() { return subtotal; }
}