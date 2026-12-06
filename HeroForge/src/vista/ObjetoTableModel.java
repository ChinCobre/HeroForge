/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.Objeto;
import modelo.Rareza;

public class ObjetoTableModel extends AbstractTableModel {

    private static final String[] COLS = {
        "Id", "Nombre", "Tipo", "Rareza", "Peso", "Bonus Fuerza", "Bonus Agilidad", "Bonus Inteligencia"
    };

    private List<Objeto> objetos;
    private List<Rareza> listaRarezas;

    public ObjetoTableModel(List<Objeto> objetos, List<Rareza> listaRarezas) {
        this.objetos = objetos;
        this.listaRarezas = listaRarezas;
    }

    public Objeto getObjeto(int fila) {
        return objetos.get(fila);
    }

    @Override
    public int getRowCount() {
        return objetos.size();
    }
    
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0, 5, 6, 7 -> Integer.class;
            case 4 -> Double.class;
            default -> String.class;
        };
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
        Objeto o = objetos.get(rowIndex);
        return switch (columnIndex) {
            case 0 ->
                o.getId();
            case 1 ->
                o.getNombre();
            case 2 ->
                o.getTipo();
            case 3 ->
                o.getNombreRareza(listaRarezas);
            case 4 ->
                o.getPeso();
            case 5 ->
                o.getBonusFuerza();
            case 6 ->
                o.getBonusAgilidad();
            case 7 ->
                o.getBonusInteligencia();
            default ->
                "";
        };
    }
}
