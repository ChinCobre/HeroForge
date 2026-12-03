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
    
        public List<Personaje> obtenerTodos(int personajeId) {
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
        
    private Personaje mapeo(ResultSet rs) throws SQLException {
        Personaje p = new Personaje();
        p.setId(rs.getInt("id"));
        p.setNombre(rs.getString("nombre"));
        p.setClaseId(rs.getInt("clase_id"));
        p.setNivel(rs.getInt("nivel"));
        p.setFuerza(rs.getInt("fuerza"));
        p.setAgilidad(rs.getInt("agilidad"));
        p.setInteligencia(rs.getInt("inteligencia"));
        return p;
    }
}
