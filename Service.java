import java.util.Date;

public class Service {
    private String id;
    private Date tanggalService;
    private String jenisService;
    private double biaya;
    private String status;
    private Mekanik mekanik;
    private Kendaraan kendaraan;
    private Pelanggan pelanggan;

    public Service(String id, Mekanik mekanik, Kendaraan kendaraan, Pelanggan pelanggan, String jenisService, double biaya) {
        this.id = id;
        this.mekanik = mekanik;
        this.kendaraan = kendaraan;
        this.pelanggan = pelanggan;
        this.jenisService = jenisService;
        this.biaya = biaya;
        this.tanggalService = new Date();
        this.status = "Dalam Pengerjaan";
        this.kendaraan.serviceBerlangsung();
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    @Override
    public String toString() {
        return "Service{id='" + id + "', status='" + status + "', kendaraan=" + kendaraan.getMerk() + "}";
    }

    public void selesaikanService() {
        this.status = "Selesai";
        this.kendaraan.serviceSelesai();
    }

    public void prosesService(String idKendaraan, String idPelanggan) {
        System.out.println("Service berhasil: ID: " + id + ", Kendaraan: " + kendaraan.getMerk() + " " + kendaraan.getModel() + ", Pelanggan: " + pelanggan.getNama() + ", Mekanik: " + mekanik.getNama() + ", Jenis: " + jenisService + ", Biaya: Rp " + biaya);
    }

    public void lihatData() {
        System.out.println("Data Service: ID: " + id + ", Tanggal Service: " + tanggalService + ", Status: " + status + ", Jenis: " + jenisService + ", Biaya: Rp " + biaya);
    }
}
