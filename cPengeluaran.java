package etsbp2;
public class cPengeluaran extends cTransaksi{
    cPengeluaran(String desc, double nom, String tgl){
        super(desc, nom, tgl);
    }
    public String getTipe() {
        return "Pengeluaran";
    }
}
