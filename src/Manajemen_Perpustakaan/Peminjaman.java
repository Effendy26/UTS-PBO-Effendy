
package Manajemen_Perpustakaan;


public class Peminjaman {
    private Anggota anggota;
    private Buku buku;
    private String tanggal;
    
    public Peminjaman(Anggota anggota,Buku buku,String tanggal){
        this.anggota = anggota;
        this.buku = buku;
        this.tanggal = tanggal;
    }
    
    public void infoPeminjaman(){
        System.out.println("Anggota:"+anggota.GetNama() );
        System.out.println("Buku yang Dipinjam:"+buku.GetJudul());
        System.out.println("Alamat:"+anggota.GetAlamat());
    }
    
    public  String getStatus(){
        return "Dipinjam";
    }
}
