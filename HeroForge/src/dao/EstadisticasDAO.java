/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author 2DAM
 */
public class EstadisticasDAO {
    public double pesoTotal(int personajeId) {
        String sql = "select sum(t2.peso * t1.cantidad) from inventario t1 join objeto t2 on t1.objeto_id = t2.id where t1.personaje_id = ?";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, personajeId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getDouble(1);
            }
       } catch(Exception e) {
           System.out.println(e);
       }
       return -1;
    }
    
    public int[] atributosTotales(int personajeId) {
        String sql = "select t1.fuerza + ifnull(sum(t3.bonus_fuerza), 0), t1.agilidad + ifnull(sum(t3.bonus_agilidad), 0), t1.inteligencia + ifnull(sum(t3.bonus_inteligencia), 0) from personaje t1 left join inventario t2 on t1.id = t2.personaje_id and t2.equipado = 1 left join objeto t3 on t2.objeto_id = t3.id where t1.id = ? group by t1.id";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, personajeId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                int[] stats = {rs.getInt(1),rs.getInt(2),rs.getInt(3)};
                return stats;
            }
       } catch(Exception e) {
           System.out.println(e);
       }
       return null;
    }
    public Map<String,Integer> objetosPorRareza() {
        Map<String,Integer> mapa = new LinkedHashMap<>();
        String sql = "select t1.nombre,count(t2.rareza_id) from rareza t1 join objeto t2 on t1.id = t2.rareza_id";
        try (Connection con = DatabaseManager.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                mapa.put(rs.getString(1), rs.getInt(2));
            }
       } catch(Exception e) {
           System.out.println(e);
       }
       return null;
    }
}
