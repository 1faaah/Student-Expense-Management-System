package etsbp2;
import java.util.ArrayList;
import java.util.Scanner;
public class keuanganmahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukkan nama : ");
        String nm=sc.nextLine();
        System.out.print("masukkan telepon : ");
        String telp=sc.nextLine();
        cMahasiswa mhs = new cMahasiswa(nm, telp);
        int pilih=0;
        System.out.println("_________________________HEMAT PANGKAL KAYA__________________________");
        System.out.println("_________________________AYO ATUR KEUANGANMU_________________________");
        do{
            System.out.println("\n_________________________________MENU________________________________");
            System.out.println("");
            System.out.println("1. tambah pemasukan");
            System.out.println("2. tambah pengeluaran");
            System.out.println("3. lihat semua transaksi");
            System.out.println("4. lihat total pemasukan & pengeluaran");
            System.out.println("5. selesai");
            System.out.print("pilih menu : ");
            pilih = sc.nextInt();
            switch(pilih){
                case 1:
                    System.out.println("\n______________________________PEMASUKAN______________________________");
                    System.out.println("");
                    System.out.print("masukkan deskripsi           : ");
                    sc.nextLine();
                    String descmasuk = sc.nextLine();
                    System.out.print("masukkan nominal             : ");
                    int nommasuk = sc.nextInt();
                    System.out.print("masukkan tanggal (dd-mm-yyy) : ");
                    sc.nextLine();
                    String tglmasuk = sc.nextLine();
                    mhs.tambahTransaksi(new cPemasukan(descmasuk, nommasuk, tglmasuk));
                    break;
                case 2:
                    System.out.println("\n_____________________________PENGELUARAN______________________________");
                    System.out.println("");
                    System.out.print("masukkan deskripsi           : ");
                    sc.nextLine();
                    String desckeluar = sc.nextLine();
                    System.out.print("masukkan nominal             : ");
                    int nomkeluar = sc.nextInt();
                    System.out.print("masukkan tanggal (dd-mm-yyy) : ");
                    sc.nextLine();
                    String tglkeluar = sc.nextLine();
                    mhs.tambahTransaksi(new cPengeluaran(desckeluar, nomkeluar, tglkeluar));
                    break;
                case 3:
                    System.out.println("\n______________________________TRANSAKSI_______________________________");
                    System.out.println("Transaksi atas nama: " + mhs.getNama());
                    int pilih2;
                    mhs.tampilkanSemuaTransaksi();
                    System.out.println("apakah kamu ingin menfilter transaksimu?");
                    System.out.println("1. iya");
                    System.out.println("2. tidak");
                    System.out.print("jawaban : ");
                    pilih2=sc.nextInt();
                    if(pilih2==1){
                        System.out.print("masukkan tipe transaksi(pemasukan/pengeluaran): ");
                        sc.nextLine();
                        String tipe = sc.nextLine();
                        mhs.filterTransaksiByTipe(tipe); 
                    }
                    break;
                case 4:
                    System.out.println("\n______________________________KEUANGANMU______________________________");
                    System.out.println("");
                    System.out.println("pemasukan   : "+mhs.hitungTotalPemasukan());
                    System.out.println("pengeluaran : "+mhs.hitungTotalPengeluaran());
                    System.out.println("sisa saldo  : "+ (mhs.hitungTotalPemasukan()- mhs.hitungTotalPengeluaran()));
                    break;
                case 5:
                    System.out.println("terimakasih telah menggunakan program ini");
                    break;
                default:
                    System.out.println("pilihan tidak tersedia");
            }
        }while(pilih!=5);
        
    }
}
