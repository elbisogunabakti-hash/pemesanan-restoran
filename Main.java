import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RestoranApp app = new RestoranApp();
        
        // Login
        boolean loginSuccess = false;
        while (!loginSuccess) {
            System.out.println("SISTEM RESTORAN ELL RESTO");
            System.out.println();
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            System.out.println();
            
            if (app.loginPetugas(username, password)) {
                loginSuccess = true;
                System.out.println("Login berhasil! Selamat datang, " + app.getKasirAktif().getNama() + ".");
            } else {
                System.out.println("Username atau password salah. Coba lagi.");
            }
            System.out.println();
        }
        
        // Menu Utama
        boolean running = true;
        while (running) {
            System.out.println("MENU UTAMA RESTORAN");
            System.out.println();
            System.out.println("1. Kelola Menu");
            System.out.println("2. Buat Pesanan");
            System.out.println("3. Pembayaran");
            System.out.println("4. Keluar");
            System.out.println();
            System.out.print("Pilih menu: ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine();
            
            switch (pilihan) {
                case 1:
                    app.kelolaMenu(scanner);
                    break;
                case 2:
                    app.buatPesanan(scanner);
                    break;
                case 3:
                    app.prosesPembayaran(scanner);
                    break;
                case 4:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan sistem!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
            System.out.println();
        }
        
        scanner.close();
    }
}