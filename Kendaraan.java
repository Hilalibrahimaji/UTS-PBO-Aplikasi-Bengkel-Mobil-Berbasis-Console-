import java.util.Scanner;

public class Kendaraan {
    private String id;
    private String merk;
    private String model;
    private String tahun;
    private String nomorPolisi;
    private boolean tersedia;

    public Kendaraan(String id, String merk, String model, String tahun, String nomorPolisi) {
        this.id = id;
        this.merk = merk;
        this.model = model;
        this.tahun = tahun;
        this.nomorPolisi = nomorPolisi;
        this.tersedia = true;
    }

    public String getId() {
        return id;
    }

    public String getMerk() {
        return merk;
    }

    public String getModel() {
        return model;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public void serviceBerlangsung() {
        if (tersedia) {
            tersedia = false;
        }
    }

    public void serviceSelesai() {
        if (!tersedia) {
            tersedia = true;
        }
    }

    public void tambahData(Scanner scanner) {
        System.out.println("Tambah data Kendaraan: ID: " + id + ", Merk: " + merk + ", Model: " + model + ", Tahun: " + tahun + ", No. Polisi: " + nomorPolisi);
    }

    public void lihatData() {
        System.out.println("Data Kendaraan: ID: " + id + ", Merk: " + merk + ", Model: " + model + ", Tahun: " + tahun + ", No. Polisi: " + nomorPolisi + ", Tersedia: " + (tersedia ? "Ya" : "Tidak"));
    }
}
