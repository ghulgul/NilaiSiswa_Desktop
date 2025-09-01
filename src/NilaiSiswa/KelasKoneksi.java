/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NilaiSiswa;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author ThinkPad
 */
public class KelasKoneksi {
   private static Connection conDB;
   public static Connection koneksiDB(){
       if (conDB == null)
           try{
               Class.forName("com.mysql.jdbc.Driver");
               String url = "jdbc:mysql://localhost:3306/dbnilai";
               String username ="root";
               String pass = "";
               conDB = DriverManager.getConnection(url, username, pass);
               System.out.println("koneksi berhasil");
           }catch(ClassNotFoundException | SQLException e){
               System.out.println("Koneksi gagal, "+e.getMessage());
               
           
           }
        return conDB;
        
    } 
   public static void main (String [] args){
    KelasKoneksi klskon = new KelasKoneksi();
    klskon.koneksiDB();
   }
                                    
}
