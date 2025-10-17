import java.util.ArrayList;
import java.util.Scanner;

public class Pelanggan extends Pengguna {
    private String noTelepon;
    private String alamat;
    private ArrayList<RiwayatService> daftarRiwayatService = new ArrayList<>();

    public Pelanggan(String id, String nama, String noTelepon, String alamat) {
        super(id, nama);
        this.noTelepon = noTelepon;
        this.alamat = alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public String getAlamat() {
        return alamat;
    }

    public void tambahRiwayat(RiwayatService riwayat) {
        daftarRiwayatService.add(riwayat);
        riwayat.setPelanggan(this);
    }

    public void lihatRiwayat() {
        System.out.println("Riwayat Service untuk Pelanggan " + nama + ":");
        for (RiwayatService riwayat : daftarRiwayatService) {
            riwayat.menyajikanRiwayat();
        }
    }

    @Override
    public void tambahData(Scanner scanner) {
        System.out.println("Tambah data Pelanggan: ID: " + id + ", Nama: " + nama + ", Telepon: " + noTelepon + ", Alamat: " + alamat);
    }

    @Override
    public void lihatData() {
        System.out.println("Data Pelanggan: ID: " + id + ", Nama: " + nama + ", Telepon: " + noTelepon + ", Alamat: " + alamat);
    }
}