/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Inventario;
import modelo.Objeto;
import modelo.Personaje;
/**
 *
 * @author 2DAM
 */
public class InventarioDAO {
    
    private static final EstadisticasDAO statsDao = new EstadisticasDAO();
    private static final ObjetoDAO objetoDao = new ObjetoDAO();
    private static final PersonajeDAO personajeDao = new PersonajeDAO();    
    
    
    public List<Inventario> obtenerTodos() {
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
    
    public Inventario obtenerPorId(int inventarioId) {
        String sql = "select * from inventario where id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, inventarioId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return mapeo(rs);
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return null;
    }    
    
    public int Insertar(Inventario i) {
        //Para comprobar el inventario máximo
        Personaje p = personajeDao.obtenerPorId(i.getPersonajeId());
        double peso_inventario = statsDao.pesoTotal(i.getPersonajeId());
        int maximo = p.getFuerza() * 5;
        Objeto o = objetoDao.obtenerPorId(i.getObjetoId());
        peso_inventario += o.getPeso() * i.getCantidad();
        //Para comprobar lo equipado        
        int ya_equipado = 0;
        if((o.getTipo().equalsIgnoreCase("arma") || o.getTipo().equalsIgnoreCase("armadura")) && i.isEquipado()) {
            ya_equipado = equipado(o.getTipo(),i.getPersonajeId(),0);
        }
        if (peso_inventario > maximo || ya_equipado >= 1) {
            return -1;
        }
        String sql = "insert into inventario (personaje_id,objeto_id,cantidad,equipado) values (?,?,?,?)";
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
        //Para comprobar el inventario máximo
        Personaje p = personajeDao.obtenerPorId(i.getPersonajeId());
        int maximo = p.getFuerza() * 5;
        double peso_inventario = statsDao.pesoTotal(i.getPersonajeId());
        Objeto o = objetoDao.obtenerPorId(i.getObjetoId());
        Inventario inven = obtenerPorId(i.getId());
        peso_inventario += (o.getPeso() * i.getCantidad()) - (o.getPeso() * inven.getCantidad());
        //Para comprobar lo equipado
        if(o.getTipo().equalsIgnoreCase("arma") || o.getTipo().equalsIgnoreCase("armadura")) {
            int equipado = equipado(o.getTipo(), i.getPersonajeId(),i.getId());
            if(peso_inventario > maximo || equipado >= 1 && inven.isEquipado() == false && i.isEquipado()) {
                return false;
            }
        } else if (peso_inventario > maximo) {
            return false;
        }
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
    
    private int equipado(String tipo,int personajeId,int inventarioId) {
        String sql = "select count(*) from inventario t1 join objeto t2 on t1.objeto_id = t2.id where t1.personaje_id = ? and t2.tipo = ? and t1.equipado = 1 and id != ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, personajeId);
            ps.setString(2, tipo);
            ps.setInt(3, inventarioId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println(e);             
        }
        return 1;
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
