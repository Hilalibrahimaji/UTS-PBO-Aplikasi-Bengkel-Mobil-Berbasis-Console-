import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class AplikasiBengkel {
    private ArrayList<Mekanik> daftarMekanik = new ArrayList<>();
    private ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
    private ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    private ArrayList<Service> daftarService = new ArrayList<>();
    private Mekanik mekanikAktif;

    public void inisialisasiData() {
        // Data dummy
        daftarMekanik.add(new Mekanik("M1", "Hilal Ibrahim", "hilal", "12345", "Mesin"));
        daftarPelanggan.add(new Pelanggan("P1", "Joko Wijaya", "08123456789", "Jl. Merdeka No. 123"));
        daftarKendaraan.add(new Kendaraan("K1", "Toyota", "Avanza", "2020", "B 1234 ABC"));
    }

    public boolean loginMekanik(String username, String password) {
        for (Mekanik mekanik : daftarMekanik) {
            if (mekanik.login(username, password)) {
                mekanikAktif = mekanik;
                return true;
            }
        }
        return false;
    }

    public void mengelolaMekanik(Scanner scanner) {
        System.out.println("Opsi: 1. Tambah Data 2. Lihat Data");
        int opsi = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        if (opsi == 1) {
            System.out.print("ID: ");
            String id = scanner.nextLine();
            System.out.print("Nama: ");
            String nama = scanner.nextLine();
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            System.out.print("Spesialisasi: ");
            String spesialisasi = scanner.nextLine();

            Mekanik newMekanik = new Mekanik(id, nama, username, password, spesialisasi);
            daftarMekanik.add(newMekanik);
            newMekanik.tambahData(scanner);
        } else if (opsi == 2) {
            for (Mekanik mekanik : daftarMekanik) {
                mekanik.lihatData();
            }
        }
    }

    public void mengelolaPelanggan(Scanner scanner) {
        System.out.println("Opsi: 1. Tambah Data 2. Lihat Data 3. Lihat Riwayat");
        int opsi = scanner.nextInt();
        scanner.nextLine();

        if (opsi == 1) {
            System.out.print("ID: ");
            String id = scanner.nextLine();
            System.out.print("Nama: ");
            String nama = scanner.nextLine();
            System.out.print("No. Telepon: ");
            String noTelepon = scanner.nextLine();
            System.out.print("Alamat: ");
            String alamat = scanner.nextLine();

            Pelanggan newPelanggan = new Pelanggan(id, nama, noTelepon, alamat);
            daftarPelanggan.add(newPelanggan);
            newPelanggan.tambahData(scanner);
        } else if (opsi == 2) {
            for (Pelanggan pelanggan : daftarPelanggan) {
                pelanggan.lihatData();
            }
        } else if (opsi == 3) {
            System.out.print("ID Pelanggan: ");
            String idPelanggan = scanner.nextLine();
            for (Pelanggan pelanggan : daftarPelanggan) {
                if (pelanggan.getId().equals(idPelanggan)) {
                    pelanggan.lihatRiwayat();
                    break;
                }
            }
        }
    }

    public void mengelolaKendaraan(Scanner scanner) {
        System.out.println("Opsi: 1. Tambah Data 2. Lihat Data");
        int opsi = scanner.nextInt();
        scanner.nextLine();

        if (opsi == 1) {
            System.out.print("ID: ");
            String id = scanner.nextLine();
            System.out.print("Merk: ");
            String merk = scanner.nextLine();
            System.out.print("Model: ");
            String model = scanner.nextLine();
            System.out.print("Tahun: ");
            String tahun = scanner.nextLine();
            System.out.print("No. Polisi: ");
            String nomorPolisi = scanner.nextLine();

            Kendaraan newKendaraan = new Kendaraan(id, merk, model, tahun, nomorPolisi);
            daftarKendaraan.add(newKendaraan);
            newKendaraan.tambahData(scanner);
        } else if (opsi == 2) {
            for (Kendaraan kendaraan : daftarKendaraan) {
                kendaraan.lihatData();
            }
        }
    }

    public void mengelolaService(Scanner scanner) {
        System.out.println("Opsi: 1. Service Baru 2. Lihat Data 3. Selesaikan Service");
        int opsi = scanner.nextInt();
        scanner.nextLine();

        if (opsi == 1) {
            System.out.print("ID Kendaraan: ");
            String idKendaraan = scanner.nextLine();
            System.out.print("ID Pelanggan: ");
            String idPelanggan = scanner.nextLine();
            System.out.print("Jenis Service: ");
            String jenisService = scanner.nextLine();
            System.out.print("Biaya: ");
            double biaya = scanner.nextDouble();
            scanner.nextLine();

            Kendaraan selectedKendaraan = null;
            for (Kendaraan kendaraan : daftarKendaraan) {
                if (kendaraan.getId().equals(idKendaraan) && kendaraan.isTersedia()) {
                    selectedKendaraan = kendaraan;
                    break;
                }
            }

            Pelanggan selectedPelanggan = null;
            for (Pelanggan pelanggan : daftarPelanggan) {
                if (pelanggan.getId().equals(idPelanggan)) {
                    selectedPelanggan = pelanggan;
                    break;
                }
            }

            if (selectedKendaraan != null && selectedPelanggan != null) {
                String idService = "SRV" + (daftarService.size() + 1);
                Service service = new Service(idService, mekanikAktif, selectedKendaraan, selectedPelanggan, jenisService, biaya);
                daftarService.add(service);

                // Catat riwayat
                RiwayatService riwayat = new RiwayatService(idService, LocalDate.now().toString(), jenisService, biaya);
                selectedPelanggan.tambahRiwayat(riwayat);

                service.prosesService(idKendaraan, idPelanggan);
            } else {
                System.out.println("Kendaraan tidak tersedia atau Pelanggan tidak ditemukan.");
            }
        } else if (opsi == 2) {
            System.out.println("\n=== DAFTAR SERVICE ===");
        if (daftarService.isEmpty()) {
            System.out.println("Belum ada data service.");
        } else {
            for (Service service : daftarService) {
                service.lihatData();
            }
        }
        } else if (opsi == 3) {
            System.out.println("\n=== SERVICE YANG MASIH AKTIF ===");
        boolean adaServiceAktif = false;
        for (Service service : daftarService) {
            if (service.getStatus().equals("Dalam Pengerjaan")) {
                System.out.println("ID: " + service.getId() + ", Kendaraan: " + service.getKendaraan().getMerk() +", Status: " + service.getStatus());
                adaServiceAktif = true;
            }
        }
        
        if (!adaServiceAktif) {
            System.out.println("Tidak ada service yang aktif.");
            return;
        }
        
        System.out.print("\nMasukkan ID Service yang akan diselesaikan: ");
        String idService = scanner.nextLine();
        
        boolean serviceDitemukan = false;
        for (Service service : daftarService) {
            if (service.getId().equals(idService)) {
                service.selesaikanService();
                serviceDitemukan = true;
                break;
            }
        }
        
        if (!serviceDitemukan) {
            System.out.println("Service dengan ID '" + idService + "' tidak ditemukan.");
        }
        }
    }
}
