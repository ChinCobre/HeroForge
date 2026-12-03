/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Inventario;
/**
 *
 * @author 2DAM
 */
public class InventarioDAO {
    
    public List<Inventario> obtenerTodos(int personajeId) {
        List<Inventario> lista = new ArrayList<Inventario>();
        String sql = "select * from inventario";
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
    
    public int Insertar(Inventario i) {
        String sql = "insert inventario (personaje_id,objeto_id,cantidad,equipado) values (?,?,?,?)";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,i.getPersonajeId());
            ps.setInt(2, i.getObjetoId());
            ps.setInt(3, i.getCantidad());
            ps.setBoolean(4, i.isEquipado());
            int res = ps.executeUpdate();
            if (res > 0) {
                return 0;
            }
        } catch(Exception e) {
            System.out.println(e);
        }
        return -1;
    }
    
    public boolean modificar(Inventario i) {
        String sql = "update inventario set personaje_id = ?,objeto_id =?,cantidad = ?,equipado = ? where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,i.getPersonajeId());
            ps.setInt(2, i.getObjetoId());
            ps.setInt(3, i.getCantidad());
            ps.setBoolean(4, i.isEquipado());
            ps.setInt(5, i.getId());
            int res = ps.executeUpdate();
            if (res > 0) {
                return true;
            }            
        } catch(Exception e) {
            System.out.println(e);
        }
        return false;
    }
        
    public boolean borrar(int id) {
        String sql = "delete from inventario where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            int res = ps.executeUpdate();
            if (res > 0) {
                return true;
            }            
        } catch(Exception e) {
            System.out.println(e);
        }
        return false;
    }  
    
    public List<Inventario> listarPorPersonaje(int personajeId) {
        List<Inventario> lista = new ArrayList<Inventario>();
        String sql = "select * from inventario where personaje_id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, personajeId);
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
    
    public List<Inventario> listarPorObjeto(int objetoId) {
        List<Inventario> lista = new ArrayList<Inventario>();
        String sql = "select * from inventario where objeto_id = ?";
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
    
    private Inventario mapeo(ResultSet rs) throws SQLException {
        Inventario i = new Inventario();
        i.setId(rs.getInt("id"));
        i.setPersonajeId(rs.getInt("personaje_id"));
        i.setObjetoId(rs.getInt("objeto_id"));
        i.setCantidad(rs.getInt("cantidad"));
        i.setEquipado(rs.getBoolean("equipado"));
        return i;
    }
}
