/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import java.sql.*;
import java.util.ArrayList;
import modelo.Clase;

/**
 *
 * @author 2DAM
 */
public class ClaseDAO {
    
   public List<Clase> obtenerTodos() {
       List<Clase> lista = new ArrayList<Clase>();
       String sql = "select * from clase";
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
   
      public Clase obtenerPorId(int claseId) {
       List<Clase> lista = new ArrayList<Clase>();
       String sql = "select * from clase  where id = ?";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setInt(1, claseId);
           ResultSet rs = ps.executeQuery();
           if(rs.next()) {
               return mapeo(rs);
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return null;
   }
      
    public int insertar(Clase clase) {
       String sql = "insert into clase(nombre) values (?)";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setString(1, clase.getNombre());
           int res = ps.executeUpdate();
           if (res > 0) {
               return 0;
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return -1;
   }
    public boolean modificar(Clase clase) {
       String sql = "insert clase set nombre = ? where id = ?";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setString(1, clase.getNombre());
           ps.setInt(2, clase.getId());
           int res = ps.executeUpdate();
           if (res > 0) {
               return true;
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return false;
   }
    
    public boolean borrar(int claseId) {
       String sql = "delete from clase where id = ?";
       try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
           ps.setInt(1, claseId);
           int res = ps.executeUpdate();
           if (res > 0) {
               return true;
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return false;
   }
    
    private Clase mapeo(ResultSet rs) throws SQLException{
        Clase c = new Clase();
        c.setId(rs.getInt("id"));
        c.setNombre(rs.getString("nombre"));
        return c;
    }
    
}
