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
