package etsbp2;
import java.util.ArrayList;
public class cMahasiswa {
    private String nama;
    private String telepon;
    private ArrayList<cTransaksi> daftarTransaksi;
    cMahasiswa(String nm, String telp){
        nama=nm;
        telepon=telp;
        daftarTransaksi = new ArrayList<>();
    }
    String getNama(){
        return nama;
    }
    void tambahTransaksi(cTransaksi t){
        daftarTransaksi.add(t);
    }
    void tampilkanSemuaTransaksi(){
        for (cTransaksi t : daftarTransaksi) {
            System.out.println(t);
        }
    }
    double hitungTotalPengeluaran(){
        double total=0;
        for (cTransaksi t : daftarTransaksi) {
            if (t instanceof cPengeluaran) {
                total += t.getNominal();
            }
        }
        return total;
    }
    double hitungTotalPemasukan(){
        double total=0;
        for (cTransaksi t : daftarTransaksi) {
            if (t instanceof cPemasukan) {
                total += t.getNominal();
            }
        }
        return total;
    }
    void filterTransaksiByTipe(String tipe){
        for (cTransaksi t : daftarTransaksi) {
            //if (t.getTipe().equalsIgnoreCase(tipe)
            if (t.getTipe().toLowerCase().equals(tipe.toLowerCase())) {
                System.out.println(t);
            }
        }
    }
    public String toString(){
        return "Mahasiswa: " + nama + " (" + telepon + ")";
    }
}
