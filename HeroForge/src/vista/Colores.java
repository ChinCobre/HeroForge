/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.Color;
import java.awt.Component;
import java.text.NumberFormat;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Usuario
 */
public class Colores extends DefaultTableCellRenderer{
    
    private final NumberFormat formato = NumberFormat.getInstance();
    
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,boolean hasFocus, int row, int column) {
        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        
        if (value instanceof Number) {
            label.setText(formato.format(value));
        }
        if (!isSelected) {
            int filaModelo = table.convertRowIndexToModel(row);
            Object val = table.getModel().getValueAt(filaModelo, 3);
            String rareza = val != null ? val.toString() : "";
            Color bg = switch (rareza) {
                case "Común","Comun" ->
                    new Color(159,159,159);
                case "Rara" ->
                    new Color(47,107,214);
                case "Épica","Epica" ->
                    new Color(145,14,214);
                case "Legendaria" ->
                    new Color(214,127,13);
                default ->
                    new Color(199,23,12);
            };
            label.setBackground(bg);
            label.setForeground(Color.WHITE);
        }
        return label;
    }
}
