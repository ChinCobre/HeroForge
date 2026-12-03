/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 *
 * @author 2DAM
 */
public class Personaje {
    private int id;
    private String nombre;
    private int claseId;
    private int nivel;
    private int fuerza;
    private int agilidad;
    private int inteligencia;
    private String avatar;

    public Personaje(int id, String nombre, int claseId, int nivel, int fuerza, int agilidad, int inteligencia, String avatar) {
        this.id = id;
        this.nombre = nombre;
        this.claseId = claseId;
        this.setNivel(nivel);
        this.setFuerza(fuerza);
        this.setAgilidad(agilidad);
        this.setInteligencia(inteligencia);
        this.avatar = avatar;
    }

    public Personaje() {
    }

    public Personaje(String nombre, int claseId, int nivel, int fuerza, int agilidad, int inteligencia, String avatar) {
        this.nombre = nombre;
        this.claseId = claseId;
        this.setNivel(nivel);
        this.setFuerza(fuerza);
        this.setAgilidad(agilidad);
        this.setInteligencia(inteligencia);
        this.avatar = avatar;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String getNombreClase(List<Clase> lista){
        for ( Clase c : lista){
            if(c.getId()== this.claseId){
                return c.getNombre();
            }
        }
        return "sin clase";
    }

    public int getClaseId() {
        return claseId;
    }

    public int getNivel() {
        return nivel;
    }

    public int getFuerza() {
        return fuerza;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setClaseId(int claseId) {
        this.claseId = claseId;
    }

    public void setNivel(int nivel) {
        if(nivel > 20) {
            this.nivel = 20;
        } else if (nivel < 1) {
            this.nivel  = 1;
        } else {
            this.nivel = nivel;
        }
    }

    public void setFuerza(int fuerza) {
        if(fuerza > 20) {
            this.fuerza = 20;
        } else if (fuerza < 1) {
            this.fuerza  = 1;
        } else {
            this.fuerza = fuerza;
        }
    }

    public void setAgilidad(int agilidad) {
        if(agilidad > 20) {
            this.agilidad = 20;
        } else if (agilidad < 1) {
            this.agilidad  = 1;
        } else {
            this.agilidad = agilidad;
        }
    }

    public void setInteligencia(int inteligencia) {
        if(inteligencia > 20) {
            this.inteligencia = 20;
        } else if (inteligencia < 1) {
            this.inteligencia  = 1;
        } else {
            this.inteligencia = inteligencia;
        }
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    @Override
    public String toString() {
        return "Personaje{" + "id=" + id + ", nombre=" + nombre + ", claseId=" + claseId + ", nivel=" + nivel + ", fuerza=" + fuerza + ", agilidad=" + agilidad + ", inteligencia=" + inteligencia + ", avatar=" + avatar + '}';
    }

    
    
    
}
