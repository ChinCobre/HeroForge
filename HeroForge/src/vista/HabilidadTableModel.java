/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.Habilidad;

public class HabilidadTableModel extends AbstractTableModel {

    private static final String[] COLS = {"Nombre", "Nivel", "Descripción"};

    private List<Habilidad> habilidades;

    public HabilidadTableModel(List<Habilidad> habilidades) {
        this.habilidades = habilidades;
    }

    public Habilidad getHabilidad(int fila) {
        return habilidades.get(fila);
    }

    @Override
    public int getRowCount() {
        return habilidades.size();
    }

    @Override
    public int getColumnCount() {
        return COLS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Habilidad h = habilidades.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> h.getNombre();
            case 1 -> h.getNivel();
            case 2 -> h.getDescripcion();
            default -> "";
        };
    }
}