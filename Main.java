import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AplikasiBengkel app = new AplikasiBengkel();

        app.inisialisasiData();

        boolean loginSuccess = false;
        while (!loginSuccess) {
            System.out.println("Login Aplikasi Bengkel");
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (app.loginMekanik(username, password)) {
                loginSuccess = true;
                System.out.println("Login berhasil!");
            } else {
                System.out.println("Username atau password salah. Coba lagi.");
            }
        }

        boolean running = true;
        while (running) {
            System.out.println("\nMenu Aplikasi Bengkel");
            System.out.println("1. Mekanik");
            System.out.println("2. Pelanggan");
            System.out.println("3. Kendaraan");
            System.out.println("4. Service");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    app.mengelolaMekanik(scanner);
                    break;
                case 2:
                    app.mengelolaPelanggan(scanner);
                    break;
                case 3:
                    app.mengelolaKendaraan(scanner);
                    break;
                case 4:
                    app.mengelolaService(scanner);
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }
}
