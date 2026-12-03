/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;


import java.util.List;
import javax.swing.table.AbstractTableModel;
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
    
    public PersonajeTableModel(List<Personaje> personajes){
        this.personajes= personajes;
    }
    
    public Personaje getPersonaje(int fila){
        return personajes.get(fila);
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
    public Object getValueAt(int rowIndex, int columnIndex) {
        Personaje p = personajes.get(rowIndex);
        return switch (columnIndex){
            case 0 -> rowIndex +1;
            case 1 -> p.getId();
                case 2 -> p.getNombre();
                    case 3 -> p.getNombreClase(lista);
                        case 4 -> p.getId();
                            case 5 -> p.getId();
                                case 6 -> p.getId();
                                    case 7 -> p.getId();
                                        case 8 -> p.getId();
        };

    }
    
    
}
