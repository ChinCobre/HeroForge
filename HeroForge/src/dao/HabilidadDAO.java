/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Habilidad;
import modelo.Personaje;

/**
 *
 * @author 2DAM
 */
public class HabilidadDAO {
    
    private static final PersonajeDAO personajeDao = new PersonajeDAO();        
    
    public List<Habilidad> obtenerTodos() {
        List<Habilidad> lista = new ArrayList<>();
        String sql = "select * from habilidad";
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
    
    public Habilidad obtenerPorId(int habilidadId) {
        String sql = "select * from habilidad where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, habilidadId);
           ResultSet rs = ps.executeQuery();
           if(rs.next()) {
               return mapeo(rs);
           }
       } catch(Exception e) {
           System.out.println(e);
       }
       return null;
    }
    
    public int Insertar (Habilidad habilidad) {
        List<Habilidad> lista = listarPorPersonaje(habilidad.getPersonajeId());
        Personaje p = personajeDao.obtenerPorId(habilidad.getPersonajeId());
        if(p.getNivel() <= lista.size()) {
            return -1;
        }
        String sql = "insert into habilidad(personaje_id,nombre,nivel,descripcion) values(?,?,?,?)";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, habilidad.getPersonajeId());
            ps.setString(2, habilidad.getNombre());
            ps.setInt(3, habilidad.getNivel());
            ps.setString(4, habilidad.getDescripcion());
            int res = ps.executeUpdate();
            if(res > 0) {
                return 0;
            }
       } catch(Exception e) {
           System.out.println(e);
       }
       return -1;
    }
    
    public boolean modificar (Habilidad habilidad) {
        String sql = "update habilidad set personaje_id = ?,nombre = ?,nivel = ?,descipcion=? where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, habilidad.getPersonajeId());
            ps.setString(2, habilidad.getNombre());
            ps.setInt(3, habilidad.getNivel());
            ps.setString(4, habilidad.getDescripcion());
            ps.setInt(5, habilidad.getId());
            int res = ps.executeUpdate();
            if(res > 0) {
                return true;
            }
       } catch(Exception e) {
           System.out.println(e);
       }
       return false;
    }
    
    public boolean borrar (int habilidadId) {
        String sql = "delete from habilidad where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, habilidadId);
            int res = ps.executeUpdate();
            
            if(res > 0) {
                return true;
            }
       } catch(Exception e) {
           System.out.println(e);
       }
       return false;
    }      
    
        public List<Habilidad> listarPorPersonaje(int personajeId) {
        List<Habilidad> lista = new ArrayList<>();
        String sql = "select * from habilidad where personaje_id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, personajeId);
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
    
    private Habilidad mapeo(ResultSet rs) throws SQLException {
        Habilidad h = new Habilidad();
        h.setId(rs.getInt("id"));
        h.setPersonajeId(rs.getInt("personaje_id"));
        h.setNombre(rs.getString("nombre"));
        h.setNivel(rs.getInt("nivel"));
        h.setDescripcion(rs.getString("descripcion"));
        return h;
    }
}
