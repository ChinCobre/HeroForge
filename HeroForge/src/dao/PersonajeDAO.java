/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import modelo.Personaje;

public class PersonajeDAO {
    
    public List<Personaje> obtenerTodos() {
        List<Personaje> lista = new ArrayList<Personaje>();
        String sql = "select * from personaje order by nombre";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                lista.add(mapeo(rs));
            }
            return lista;
        } catch (Exception e) {
            System.out.println(e);             
        }
        return null;
    }
    
    public Personaje obtenerPorId(int personajeId) {
        String sql = "select * from personaje where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, personajeId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return mapeo(rs);
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return null;
    }
    
     public int insertar(Personaje personaje) {
        String sql = "insert into personaje(nombre,clase_id,nivel,fuerza,agilidad,inteligencia,avatar) values(?,?,?,?,?,?,?)";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, personaje.getNombre());
            ps.setInt(2, personaje.getClaseId());
            ps.setInt(3, personaje.getNivel());
            ps.setInt(4, personaje.getFuerza());
            ps.setInt(5, personaje.getAgilidad());
            ps.setInt(6, personaje.getInteligencia());
            ps.setString(7, personaje.getAvatar());
            int res = ps.executeUpdate();
            if (res > 0) {
                return 0;
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return -1;
    }      
     
     public boolean modificar(Personaje personaje) {
        String sql = "update personaje set nombre = ?,clase_id = ?,nivel = ?,fuerza = ?,agilidad = ?,inteligencia = ?,avatar = ? where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, personaje.getNombre());
            ps.setInt(2, personaje.getClaseId());
            ps.setInt(3, personaje.getNivel());
            ps.setInt(4, personaje.getFuerza());
            ps.setInt(5, personaje.getAgilidad());
            ps.setInt(6, personaje.getInteligencia());
            ps.setString(7, personaje.getAvatar());
            ps.setInt(8, personaje.getId());
            int res = ps.executeUpdate();
            if (res > 0) {
                return true;
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return false;
    }     
    
    public boolean borrar(int personajeId) {
        String sql = "delete from personaje where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, personajeId);
            ResultSet rs = ps.executeQuery();
            int res = ps.executeUpdate();
            if (res > 0) {
                return true;
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return false;
    }     
    private Personaje mapeo(ResultSet rs) throws SQLException {
        Personaje p = new Personaje();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setClaseId(rs.getInt("clase_id"));
        p.setNivel(rs.getInt("nivel"));
        p.setFuerza(rs.getInt("fuerza"));
        p.setAgilidad(rs.getInt("agilidad"));
        p.setInteligencia(rs.getInt("inteligencia"));
        p.setAvatar(rs.getString("avatar"));
        return p;
    }
}
