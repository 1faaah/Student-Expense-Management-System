package etsbp2;
public class cTransaksi {
    protected String deskripsi;
    protected double nominal;
    protected String tanggal;
    cTransaksi(String desc, double nom, String tgl){
        deskripsi=desc;
        nominal=nom;
        tanggal=tgl;
    }
    String getDeskripsi(){
        return deskripsi;
    }
    double getNominal(){
        return nominal;
    }
    String getTanggal(){
        return tanggal;
    }
    String getTipe(){
        return "transaksi";
    }
    public String toString(){
        return tanggal + " - " + getTipe() + ": " + deskripsi + " Rp" + nominal;
    }

}
