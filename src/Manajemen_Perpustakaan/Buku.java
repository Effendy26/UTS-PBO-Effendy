/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Manajemen_Perpustakaan;

public class Buku {
private String judul;    
private String penulis;
private String kode;

//constructor 
public  Buku(String judul, String penulis, String kode){
    this.judul = judul;
    this.penulis = penulis;
    this.kode = kode;
}

//getter
public String GetJudul()    {    return judul;   }
public String GetPenulis()    {    return penulis;   }
public String GetKode()    {    return kode;   }

//setter
public void SetJudul(String judul){
    if (judul == null || judul.isEmpty()){
        System.out.println("Judul Tidak Boleh Kosong");
    }else{
        this.judul = judul;
    }
}

public void SetPenulis(String penulis){
    if(penulis == null || penulis.isEmpty()){
        System.out.println("Nama Penulis Tidak Boleh Kosong");
    }else{
        this.penulis = penulis;
    }
}


//Method tampil buku
public void infoBuku(){
    System.out.println(kode+ "-" + judul + penulis);
}
public String kategori(){
    return "Umum";
}
}
