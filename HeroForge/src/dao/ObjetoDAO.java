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
import modelo.Objeto;

/**
 *
 * @author 2DAM
 */
public class ObjetoDAO {
    
      public List<Objeto> obtenerTodos() {
        List<Objeto> lista = new ArrayList<Objeto>();
        String sql = "select * from objeto order by nombre";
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
    
    public Objeto obtenerPorId(int objetoId) {
        String sql = "select * from objeto where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, objetoId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return mapeo(rs);
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return null;
    }
    
     public int insertar(Objeto objeto) {
        String sql = "insert into objeto(nombre,tipo,rareza_id,peso,bonus_fuerza,bonus_agilidad,bonus_inteligencia) values(?,?,?,?,?,?,?)";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, objeto.getNombre());
            ps.setString(2, objeto.getTipo());
            ps.setInt(3, objeto.getRarezaId());
            ps.setDouble(4, objeto.getPeso());
            ps.setInt(5, objeto.getBonusFuerza());
            ps.setInt(6, objeto.getBonusAgilidad());
            ps.setInt(7, objeto.getBonusInteligencia());
            int res = ps.executeUpdate();
            if (res > 0) {
                return 0;
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return -1;
    }      
     
     public boolean modificar(Objeto objeto) {
        String sql = "update personaje set nombre = ?,tipo = ?,rareza_id = ?,peso = ?,bonus_fuerza = ?,bonus_agilidad = ?,bonus_inteligencia = ? where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, objeto.getNombre());
            ps.setString(2, objeto.getTipo());
            ps.setInt(3, objeto.getRarezaId());
            ps.setDouble(4, objeto.getPeso());
            ps.setInt(5, objeto.getBonusFuerza());
            ps.setInt(6, objeto.getBonusAgilidad());
            ps.setInt(7, objeto.getBonusInteligencia());
            ps.setInt(8, objeto.getId());
            int res = ps.executeUpdate();
            if (res > 0) {
                return true;
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return false;
    }     
    
    public boolean borrar(int objetoId) {
        String sql = "delete from objeto where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, objetoId);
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
    private Objeto mapeo(ResultSet rs) throws SQLException {
        Objeto o = new Objeto();
        o.setId(rs.getInt("id"));
        o.setNombre(rs.getString("nombre"));
        o.setTipo(rs.getString("tipo"));
        o.setRarezaId(rs.getInt("rareza_id"));
        o.setPeso(rs.getDouble("peso"));
        o.setBonusFuerza(rs.getInt("bonus_fuerza"));
        o.setBonusAgilidad(rs.getInt("bonus_agilidad"));
        o.setBonusInteligencia(rs.getInt("bonus_inteligencia"));
        return o;
    }
}
