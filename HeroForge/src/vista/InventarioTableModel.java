/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.Inventario;
import modelo.Objeto;
import modelo.Personaje;

public class InventarioTableModel extends AbstractTableModel {

    private static final String[] COLS = {
        "Id", "Personaje", "Objeto", "Cantidad", "Equipado"
    };

    private List<Inventario> inventario;
    private List<Personaje> listaPersonajes;
    private List<Objeto> listaObjetos;

    public InventarioTableModel(List<Inventario> inventario, List<Personaje> listaPersonajes, List<Objeto> listaObjetos) {
        this.inventario = inventario;
        this.listaPersonajes = listaPersonajes;
        this.listaObjetos = listaObjetos;
    }

    public Inventario getInventario(int fila) {
        return inventario.get(fila);
    }

    @Override
    public int getRowCount() {
        return inventario.size();
    }

    @Override
    public int getColumnCount() {
        return COLS.length;
    }
    
        
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0, 3 -> Integer.class;
            default -> String.class;
        };
    }

    @Override
    public String getColumnName(int column) {
        return COLS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Inventario i = inventario.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> i.getId();
            case 1 -> i.getNombrePersonaje(listaPersonajes);
            case 2 -> i.getNombreObjeto(listaObjetos);
            case 3 -> i.getCantidad();
            case 4 -> i.isEquipado() ? "Si" : "No";
            default -> "";
        };
    }
}