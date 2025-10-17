public class RiwayatService {
    private String idService;
    private String tanggalService;
    private String jenisService;
    private double biaya;
    private Pelanggan pelanggan;

    public RiwayatService(String idService, String tanggalService, String jenisService, double biaya) {
        this.idService = idService;
        this.tanggalService = tanggalService;
        this.jenisService = jenisService;
        this.biaya = biaya;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public void menyajikanRiwayat() {
        System.out.println("Riwayat: ID Service: " + idService + ", Nama Pelanggan: " + pelanggan.getNama() + ", Jenis Service: " + jenisService + ", Biaya: Rp " + biaya + ", Tanggal: " + tanggalService);
    }
}
