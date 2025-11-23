
package Manajemen_Perpustakaan;
import java.util.ArrayList;
import java.util.Scanner;

public class main {
    static ArrayList<Buku> daftarBuku = new ArrayList<>();
    static ArrayList<Anggota> daftarAnggota = new ArrayList<>();
    static ArrayList<Peminjaman> daftarPinjam = new ArrayList<>();
    static Scanner input  = new Scanner(System.in);

    public static void main(String[] args) {
        int   pilih;
    do{
        System.out.println("\n ========= Perpustakaan =========");
        System.out.print
        ("1.Tambah Buku \n2.Daftar Buku \n3.Cari Buku \n4.Ubah Buku  \n5.Tambah Anggota \n6.Peminjaman \n7.Cek Peminjaman\n0.Keluar \n");
        System.out.print("Pilih Menu: ");
        pilih = input.nextInt();
        input.nextLine();
        
        switch(pilih){
            case 1:
                tambahBuku();
                break;
            case 2:
                daftarBuku();
                break;
                
            case 3:
                cariBuku();
                break;
                
            case 4:
                ubahBuku();
                break;
                
            case 5:
                tambahAnggota();
                break;
                
            case 6:
                peminjaman();
                break;
                
            case 7:
                cekPeminjaman();
                break;
                
            case 0:
                System.out.println("Terimakasih Sudah Mampir :)");
                break;
            default:
                System.out.println("Pilihan tidak valid");
        }
    } while (pilih !=0);
    }
    
//    Daftar Menu
//    Menu 1 
    static void daftarBuku(){
        System.out.println("\n===== DAFTAR BUKU =====");
        for(Buku b : daftarBuku)  b.infoBuku();
    }
    
//    Menu 2
static void tambahBuku(){
    System.out.print("Masukan Kode Buku: ");
    String kode  = input.nextLine();
    
    System.out.print("Masukan Judul Buku: ");
    String judul = input.nextLine();
    
    System.out.print("Masukan Nama Penulis: ");
    String penulis = input.nextLine();

    System.out.println("Jenis Buku:");
    System.out.print("1.Buku Fiksi \n2.Buku Non Fiksi\n");
    System.out.print("Pilih: ");
    int jenis = input.nextInt(); input.nextLine();
    
    Buku b;
    if(jenis == 1)  b = new BukuFiksi(kode, judul, penulis);
    else b = new BukuNonFiksi(kode, judul, penulis);
    
    daftarBuku.add(b);
    System.out.println("Buku Berhasil Ditambahkan");
}
//    Menu 3
static void cariBuku(){
    System.out.print("Masukan Kode Buku: ");
    String kode = input.nextLine();
    
    for (Buku b : daftarBuku) {
        if (b.GetKode().equalsIgnoreCase(kode)){
                         System.out.println("Buku Ditemukan: ");
                         b.infoBuku();
                         return;
        }
        System.out.println("Buku Ga Ada");
    }
}
    
//    Menu 4
static void  ubahBuku(){
    System.out.println("Kode Buku yang Akan Diubah: ");
    String kode = input.nextLine();
    
    for (Buku b : daftarBuku) {
        if(b.GetKode().equalsIgnoreCase(kode)){
            System.out.println("Judul Baru: ");
            b.SetJudul(input.nextLine());
            System.out.println("Penulis Baru: ");
            b.SetPenulis(input.nextLine());
            System.out.println("Data Berhasil Diperbaharui");
            return;
        }
    }
    System.out.println("Buku Ga Ada");
}
//    Menu 5
static void tambahAnggota(){
    System.out.print("ID Anggota: ");
    String id = input.nextLine();
    System.out.print("Nama: ");
    String nama = input.nextLine();
    System.out.print("Alamat: ");
    String alamat = input.nextLine();
    
    daftarAnggota.add(new  Anggota(id, nama, alamat));
    System.out.println("Anggota Berhasil Ditambahkan");
}

//    Menu 6
static void peminjaman(){
    System.out.print("ID Anggota: ");
    String id = input.nextLine();
    
    Anggota a = null;
    for(Anggota x : daftarAnggota)
        if(x.GetId().equalsIgnoreCase(id))  a = x;
    
    if  (a == null  )   {
        System.out.println("Anggota Ga Ada");
        return;
    }
    System.out.print("Kode Buku: ");
    String kode = input.nextLine();
    
    Buku b = null;
    for (Buku x : daftarBuku)
        if (x.GetKode().equalsIgnoreCase(kode)) b = x;
    
    if (b == null ) {
        System.out.println("Buku Tidak Ditemukan");
        return;
    }
    
    System.out.print("Tanggal Pinjam: ");
        String tgl = input.nextLine();
        
        daftarPinjam.add(new Peminjaman(a, b, tgl));
        System.out.println("Peminjaman Berhasil!");
}
//    Menu 7
static void cekPeminjaman(){
    System.out.println("\n==============================");
    System.out.println("        DATA PEMINJAMAN       ");
    System.out.println("==============================");

    if (daftarPinjam.isEmpty()) {
        System.out.println("Belum ada data peminjaman.");
        return;
    }

    int no = 1;
    for (Peminjaman p : daftarPinjam) {
        System.out.println("\nPeminjaman ke-" + no++);
        System.out.println("------------------------------");
        p.infoPeminjaman();
    }
}

}



