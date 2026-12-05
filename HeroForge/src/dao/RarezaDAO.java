/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Rareza;

/**
 *
 * @author 2DAM
 */
public class RarezaDAO {
    public List<Rareza> obtenerTodos() {
       List<Rareza> lista = new ArrayList<Rareza>();
       String sql = "select * from rareza";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ResultSet rs = ps.executeQuery();
           while(rs.next()) {
               lista.add(mapeo(rs));
           }
           return lista;
       } catch(Exception e) {
           System.out.println(e);
       }
       return null;
   }
    
    public Rareza obtenerPorId(int id) {
       String sql = "select * from rareza where id = ?";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setInt(1, id);
           ResultSet rs = ps.executeQuery();
           if(rs.next()) {
               return mapeo(rs);
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return null;
   }
   
    public int insertar (Rareza rareza) {
       String sql = "insert into rareza (nombre) values (?)";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setString(1, rareza.getNombre());
           int res = ps.executeUpdate();
           if (res > 0) {
               return 0;
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return -1;
   }     
   
    public boolean modificar (Rareza rareza) {
       String sql = "update rareza set nombre = ? where id = ?";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setString(1, rareza.getNombre());
           ps.setInt(2, rareza.getId());
           int res = ps.executeUpdate();
           if (res > 0) {
               return true;
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return false;
   }
    
    public boolean borrar (int id) {
       String sql = "delete from rareza where id = ?s";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setInt(1, id);
           int res = ps.executeUpdate();
           if (res > 0) {
               return true;
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return false;
   }    
   private Rareza mapeo(ResultSet rs) throws SQLException {
       Rareza r = new Rareza();
       r.setId(rs.getInt("id"));
       r.setNombre(rs.getString("nombre"));
       return r;
   }
}
