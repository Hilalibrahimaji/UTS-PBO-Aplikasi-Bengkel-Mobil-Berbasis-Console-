import java.util.Scanner;

public class Mekanik extends Pengguna {
    private String username;
    private String password;
    private String spesialisasi;

    public Mekanik(String id, String nama, String username, String password, String spesialisasi) {
        super(id, nama);
        this.username = username;
        this.password = password;
        this.spesialisasi = spesialisasi;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    @Override
    public void tambahData(Scanner scanner) {
        System.out.println("Tambah data Mekanik: ID: " + id + ", Nama: " + nama + 
        ", Username: " + username + ", Spesialisasi: " + spesialisasi);
    }

    @Override
    public void lihatData() {
        System.out.println("Data Mekanik: ID: " + id + ", Nama: " + nama + 
        ", Username: " + username + ", Spesialisasi: " + spesialisasi);
    }
}