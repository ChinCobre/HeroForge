/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;


import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.Clase;
import modelo.Personaje;

/**
 *
 * @author 2DAM
 */
public class PersonajeTableModel extends AbstractTableModel{

    private static final String[] COLS={
        "Id", "Nombre", "Clase", "Nivel", "Fuerza", "Agilidad", "Inteligencia", "Avatar"
    };
    
    private List<Personaje> personajes;
    private List<Clase> listaClases;
    
    public PersonajeTableModel(List<Personaje> personajes, List<Clase> listaClases){
        this.personajes= personajes;
        this.listaClases= listaClases;
    }
    
    public Personaje getPersonaje(int fila){
        return personajes.get(fila);
    }
    
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0, 3, 4, 5, 6 -> Integer.class;
            default -> String.class;
        };
    }
    
    @Override
    public int getRowCount() {
        return personajes.size();
    }

    @Override
    public int getColumnCount() {
        return COLS.length;
    }
    
    @Override
    public String getColumnName(int column){
        return COLS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Personaje p = personajes.get(rowIndex);
        return switch (columnIndex){
           
            case 0 -> p.getId();
            case 1 -> p.getNombre();
            case 2 -> p.getNombreClase(listaClases);
            case 3 -> p.getNivel();
            case 4 -> p.getFuerza();
            case 5 -> p.getAgilidad();
            case 6 -> p.getInteligencia();
            case 7 -> p.getAvatar();
            default ->"";
        };

    }
    
    
}
