
package Manajemen_Perpustakaan;


public class Anggota {
    private String id;
    private String nama;
    private String alamat;
    
    public Anggota(String id,String nama,String alamat){
        this.id = id;
        this.nama = nama;
        this.alamat = alamat;
    }
    
    // getter
    public String GetId(){return  id;}
    public String GetNama(){return nama;}
    public String GetAlamat(){return alamat;}
    

//   Method Tambahan 
    public void tampilAnggota(){
        System.out.println(id + "-" + nama  + "-" + alamat);
    }
    public String status(){
        return "aktif";
    }
    
}
