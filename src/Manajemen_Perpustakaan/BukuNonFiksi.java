
package Manajemen_Perpustakaan;


public class BukuNonFiksi extends Buku{
    
    public BukuNonFiksi(String kode, String judul, String penulis){
        super(judul, penulis, kode);
    }
    
@Override    
    public void infoBuku(){
      System.out.println("Kode Buku: " + GetKode());
      System.out.println("Judul Buku: "+ GetJudul());
      System.out.println("Jenis Buku: Non Fiksi");
      System.out.println("Nama Penulis: "+ GetPenulis());
      System.out.println("---------------------------------------");
    }
    public String status(){
        return "Non Fiksi";
    }

}
