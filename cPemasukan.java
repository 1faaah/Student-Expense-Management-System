package etsbp2;
public class cPemasukan extends cTransaksi{
    cPemasukan(String desc, double nom, String tgl){
        super(desc, nom, tgl);
    }
    public String getTipe() {
        return "Pemasukan";
    }
}
