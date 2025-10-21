import java.util.ArrayList;
import java.util.Scanner;

public class RestoranApp {
    private ArrayList<Menu> daftarMenu;
    private ArrayList<Pesanan> daftarPesanan;
    private Kasir kasirAktif;
    
    public RestoranApp() {
        daftarMenu = new ArrayList<>();
        daftarPesanan = new ArrayList<>();
        inisialisasiData();
    }
    
    private void inisialisasiData() {
        kasirAktif = new Kasir("K001", "Elbiso", "admin", "admin123");
        
    }
    
    public boolean loginPetugas(String username, String password) {
        return kasirAktif.login(username, password);
    }
    
    public Kasir getKasirAktif() {
        return kasirAktif;
    }
    
    public void kelolaMenu(Scanner scanner) {
        System.out.println("Opsi: 1. Tambah Menu 2. Lihat Menu");
        System.out.print("Pilih opsi: ");
        int opsi = scanner.nextInt();
        scanner.nextLine();
        
        if (opsi == 1) {
            System.out.print("ID Menu: ");
            String id = scanner.nextLine();
            System.out.print("Nama Menu: ");
            String nama = scanner.nextLine();
            System.out.print("Harga: ");
            double harga = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Kategori: ");
            String kategori = scanner.nextLine();
            System.out.print("Stok: ");
            int stok = scanner.nextInt();
            scanner.nextLine();
            
            Menu menu = new Menu(id, nama, harga, kategori, stok);
            daftarMenu.add(menu);
            System.out.println("Menu berhasil ditambahkan!");
            
        } else if (opsi == 2) {
            if (daftarMenu.isEmpty()) {
                System.out.println("Belum ada menu! Silakan tambah menu terlebih dahulu.");
            } else {
                System.out.println("Daftar Menu:");
                for (Menu menu : daftarMenu) {
                    menu.lihatData();
                }
            }
        }
    }
    
    public void buatPesanan(Scanner scanner) {
        if (daftarMenu.isEmpty()) {
            System.out.println("Belum ada menu! Silakan tambah menu terlebih dahulu di menu Kelola Menu.");
            return;
        }
        
        System.out.println("Daftar Menu:");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).lihatData();
        }
        
        Pesanan pesanan = new Pesanan("P" + (daftarPesanan.size() + 1));
        
        while (true) {
            System.out.print("Pilih menu (0 untuk selesai): ");
            int pilihan = scanner.nextInt();
            if (pilihan == 0) break;
            
            if (pilihan > 0 && pilihan <= daftarMenu.size()) {
                Menu menu = daftarMenu.get(pilihan - 1);
                System.out.print("Quantity: ");
                int quantity = scanner.nextInt();
                
                if (menu.getStok() >= quantity) {
                    pesanan.tambahItem(menu, quantity);
                    menu.kurangiStok(quantity);
                    System.out.println("Menu ditambahkan!");
                } else {
                    System.out.println("Stok tidak mencukupi!");
                }
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
        
        if (pesanan.getTotal() > 0) {
            daftarPesanan.add(pesanan);
            System.out.println("Pesanan berhasil dibuat! ID: " + pesanan.getIdPesanan());
            System.out.println("Total: Rp " + pesanan.getTotal());
        } else {
            System.out.println("Pesanan dibatalkan - tidak ada item yang dipilih");
        }
    }
    
    public void prosesPembayaran(Scanner scanner) {
        System.out.println("Pesanan Aktif:");
        boolean adaPesananAktif = false;
        for (Pesanan p : daftarPesanan) {
            if (p.getStatus().equals("Aktif")) {
                p.lihatData();
                adaPesananAktif = true;
            }
        }
        
        if (!adaPesananAktif) {
            System.out.println("Tidak ada pesanan aktif!");
            return;
        }
        
        System.out.print("Masukkan ID Pesanan: ");
        String idPesanan = scanner.next();
        
        Pesanan pesanan = null;
        for (Pesanan p : daftarPesanan) {
            if (p.getIdPesanan().equals(idPesanan) && p.getStatus().equals("Aktif")) {
                pesanan = p;
                break;
            }
        }
        
        if (pesanan != null) {
            pesanan.lihatDetail();
            System.out.print("Bayar: ");
            double bayar = scanner.nextDouble();
            
            if (pesanan.prosesPembayaran(bayar)) {
                double kembali = bayar - pesanan.getTotal();
                System.out.println("Kembali: Rp " + kembali);
                System.out.println("Pembayaran berhasil!");
            } else {
                System.out.println("Jumlah pembayaran kurang!");
            }
        } else {
            System.out.println("Pesanan tidak ditemukan atau sudah lunas!");
        }
    }
}