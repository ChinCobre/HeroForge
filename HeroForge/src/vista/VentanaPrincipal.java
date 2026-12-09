/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import dao.ClaseDAO;
import dao.DatabaseManager;
import dao.HabilidadDAO;
import dao.InventarioDAO;
import dao.ObjetoDAO;
import dao.PersonajeDAO;
import dao.RarezaDAO;
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import modelo.Clase;
import modelo.Habilidad;
import modelo.Inventario;
import modelo.Objeto;
import modelo.Personaje;
import modelo.Rareza;

/**
 *
 * @author 2DAM
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    public VentanaPrincipal() {
        initComponents();

        configurarTabla();
        configurarBusqueda();
        configurarDetalle();
        configurarPopup();
        cargarDatos();
        setLocationRelativeTo(null);

    }

    private List<Personaje> listaPersonajes;
    private List<Clase> listaClases;
    private List<Objeto> listaObjeto;
    private List<Rareza> listaRarezas;
    private List<Inventario> listaInventario;
    private HabilidadDAO habilidadDAO = new HabilidadDAO();
    private HabilidadTableModel tablaHab;

    private PersonajeTableModel tabla;
    private ObjetoTableModel tablaObj;
    private InventarioTableModel tablaInv;

    private void tablaPersonajes() {

        tabla = new PersonajeTableModel(listaPersonajes, listaClases);
        TablaPersonajes.setModel(tabla);
        filtrar(TablaPersonajes, cuadroBuscarPersonaje.getText(), 1);
    }

    private void tablaObjetos() {

        tablaObj = new ObjetoTableModel(listaObjeto, listaRarezas);
        TablaObjetos.setModel(tablaObj);
        filtrar(TablaObjetos, tBuscarObjeto.getText(), 1, 2);
    }

    private void tablaInventario() {
        tablaInv = new InventarioTableModel(listaInventario, listaPersonajes, listaObjeto);
        TablaInventario.setModel(tablaInv);
        filtrar(TablaInventario, tBuscarInventario.getText(), 1, 2);
    }

    private void cargarDatos() {

        PersonajeDAO personaje = new PersonajeDAO();
        ClaseDAO clase = new ClaseDAO();
        ObjetoDAO objeto = new ObjetoDAO();
        RarezaDAO rareza = new RarezaDAO();
        InventarioDAO inventario = new InventarioDAO();

        listaPersonajes = personaje.obtenerTodos();
        listaClases = clase.obtenerTodos();
        listaObjeto = objeto.obtenerTodos();
        listaInventario = inventario.obtenerTodos();
        listaRarezas = rareza.obtenerTodos();

        if (listaPersonajes == null || listaClases == null || listaObjeto == null || listaInventario == null || listaRarezas == null) {
            JOptionPane.showMessageDialog(this, "Error al cargar los datos");
            return;
        }
        tablaPersonajes();
        tablaInventario();
        tablaObjetos();
        cargarHabilidades();

    }

    private DocumentListener Escribir(Runnable accion) {
        return new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                accion.run();
            }

            public void removeUpdate(DocumentEvent e) {
                accion.run();
            }

            public void changedUpdate(DocumentEvent e) {
                accion.run();
            }
        };
    }

    private void configurarTabla() {
        JTable[] tablas = {TablaPersonajes, TablaInventario, TablaObjetos, TablaHabilidades};

        for (JTable t : tablas) {
            t.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        editar(t);
                    }
                }
            });
        }
        Colores renderer = new Colores();
        TablaObjetos.setDefaultRenderer(Object.class, renderer);
        TablaObjetos.setDefaultRenderer(Number.class, renderer);
        TablaObjetos.setDefaultRenderer(Double.class, renderer);
    }

    private void configurarBusqueda() {
        cuadroBuscarPersonaje.getDocument().addDocumentListener(
                Escribir(() -> filtrar(TablaPersonajes, cuadroBuscarPersonaje.getText(), 1)));

        tBuscarObjeto.getDocument().addDocumentListener(
                Escribir(() -> filtrar(TablaObjetos, tBuscarObjeto.getText(), 1, 2)));

        tBuscarInventario.getDocument().addDocumentListener(
                Escribir(() -> filtrar(TablaInventario, tBuscarInventario.getText(), 1, 2)));
    }

    private void filtrar(JTable t, String texto, int... columnas) {
        if (!(t.getRowSorter() instanceof TableRowSorter)) {
            return;
        }

        TableRowSorter<TableModel> sorter = (TableRowSorter<TableModel>) t.getRowSorter();

        if (texto == null || texto.isBlank()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?iu)" + Pattern.quote(texto.trim()), columnas));
        }
    }

    private void configurarDetalle() {
        TablaHabilidades.setModel(new HabilidadTableModel(new ArrayList<>()));

        TablaPersonajes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarHabilidades();
            }
        });
    }

    private Personaje personajeSeleccionado() {
        int fila = TablaPersonajes.getSelectedRow();

        if (fila == -1 || tabla == null) {
            return null;
        }

        return tabla.getPersonaje(TablaPersonajes.convertRowIndexToModel(fila));
    }

    private void cargarHabilidades() {
        Personaje p = personajeSeleccionado();
        List<Habilidad> lista = new ArrayList<>();

        if (p != null) {
            lista = habilidadDAO.listarPorPersonaje(p.getId());

            if (lista == null) {
                lista = new ArrayList<>();
            }
        }

        if (p == null) {
            LDetalle.setText(" ");
        } else {
            LDetalle.setText("Habilidades de " + p.getNombre() + " | le quedan "
                    + (p.getNivel() - lista.size()) + " por aprender");
        }

        tablaHab = new HabilidadTableModel(lista);
        TablaHabilidades.setModel(tablaHab);
        actualizarEstadisticas();
    }

    private void quitarHabilidad() {
        int fila = TablaHabilidades.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una habilidad primero.");
            return;
        }

        Habilidad h = tablaHab.getHabilidad(fila);

        int r = JOptionPane.showConfirmDialog(this,
                "¿Quitar la habilidad \"" + h.getNombre() + "\"?",
                "Confirmar eliminacion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (r == JOptionPane.YES_OPTION) {
            habilidadDAO.borrar(h.getId());
            cargarHabilidades();
        }
    }

    private void actualizarEstadisticas() {
        if (listaPersonajes == null || listaObjeto == null || listaInventario == null) {
            return;
        }

        List<Habilidad> todas = habilidadDAO.obtenerTodos();

        lPersonajes.setText(" Personajes: " + listaPersonajes.size());
        lObjetos.setText(" | Objetos: " + listaObjeto.size());
        lInventario.setText(" | Inventario: " + listaInventario.size());
        lHabilidades.setText(" | Habilidades: " + (todas == null ? 0 : todas.size()));
    }

    private void configurarPopup() {
        JTable[] tablas = {TablaPersonajes, TablaInventario, TablaObjetos, TablaHabilidades};
        for (JTable t : tablas) {
            t.setComponentPopupMenu(PopUp);
            t.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mousePressed(java.awt.event.MouseEvent e) {
                    int fila = t.rowAtPoint(e.getPoint());

                    if (fila >= 0) {
                        t.setRowSelectionInterval(fila, fila);
                    }
                }
            });
        }
    }

    private JTable tablaActiva() {
        switch (Pestañas.getSelectedIndex()) {
            case 0:
                return TablaPersonajes;
            case 1:
                return TablaInventario;
            default:
                return TablaObjetos;
        }
    }

    private void nuevo() {

        switch (Pestañas.getSelectedIndex()) {
            case 0:
                nuevoPersonaje();
                break;
            case 1:
                nuevoInventario();
                break;
            default:
                nuevoObjeto();

        }
    }

    private void editar(JTable t) {
        if (t == TablaHabilidades) {
            editarHabilidad();
            return;
        }

        if (t.getSelectedRow() == -1) {
            return;
        }

        if (t == TablaPersonajes) {
            editarPersonaje();

        } else if (t == TablaObjetos) {
            editarObjeto();
        } else {
            editarInventario();
        }

    }

    private void eliminar(JTable t) {
        if (t == TablaHabilidades) {
            quitarHabilidad();
            return;
        }

        int fila = t.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila primero");
            return;
        }

        int m = t.convertRowIndexToModel(fila);
        String texto;
        if (t == TablaPersonajes) {
            texto = "el personaje \"" + tabla.getPersonaje(m).getNombre();
        } else if (t == TablaObjetos) {
            texto = "el objeto \"" + tablaObj.getObjeto(m).getNombre();
        } else {
            texto = "esta fila del inventario";
        }

        int r = JOptionPane.showConfirmDialog(this,
                "¿Eliminar " + texto + "?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (r != JOptionPane.YES_OPTION) {
            return;
        }

        boolean ok;

        if (t == TablaPersonajes) {
            ok = new PersonajeDAO().borrar(tabla.getPersonaje(m).getId());
        } else if (t == TablaObjetos) {
            ok = new ObjetoDAO().borrar(tablaObj.getObjeto(m).getId());
        } else {
            ok = new InventarioDAO().borrar(tablaInv.getInventario(m).getId());
        }

        if (!ok) {
            JOptionPane.showMessageDialog(this,
                    "No se ha podido eliminar.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }

        cargarDatos();
    }

    private String csv(Object valor) {
        return valor == null ? "" : valor.toString();
    }

    private void exportarCSV() {
        JTable t = tablaActiva();
        TableModel m = t.getModel();

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Exportar a CSV");
        fc.setFileFilter(new FileNameExtensionFilter("Archivos CSV (*.csv)", "csv"));
        fc.setSelectedFile(new File(
                Pestañas.getTitleAt(Pestañas.getSelectedIndex()).toLowerCase() + ".csv"));

        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File f = fc.getSelectedFile();

        if (!f.getName().toLowerCase().endsWith(".csv")) {
            f = new File(f.getAbsolutePath() + ".csv");
        }

        if (f.exists() && JOptionPane.showConfirmDialog(this,
                "El archivo ya existe ¿Sobrescribir?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }

        try (PrintWriter out = new PrintWriter(f, StandardCharsets.UTF_8)) {
            out.write('\uFEFF');

            StringBuilder linea = new StringBuilder();

            for (int c = 0; c < m.getColumnCount(); c++) {
                if (c > 0) {
                    linea.append(';');
                }

                linea.append(csv(m.getColumnName(c)));
            }

            out.println(linea);

            for (int r = 0; r < t.getRowCount(); r++) {
                int fm = t.convertRowIndexToModel(r);
                linea = new StringBuilder();

                for (int c = 0; c < m.getColumnCount(); c++) {
                    if (c > 0) {
                        linea.append(';');
                    }

                    linea.append(csv(m.getValueAt(fm, c)));
                }

                out.println(linea);
            }

            JOptionPane.showMessageDialog(this,
                    "Exportado a:\n" + f.getAbsolutePath());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo exportar: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void nuevaHabilidad() {
        Personaje p = personajeSeleccionado();

        if (p == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un personaje");
            return;
        }
        DialogoHabilidad dlg = new DialogoHabilidad(this, null);
        dlg.setVisible(true);

        if (dlg.Guardado()) {
            Habilidad h = dlg.getHabilidad();
            h.setPersonajeId(p.getId());
            if (habilidadDAO.Insertar(h) == -1) {
                JOptionPane.showMessageDialog(this,
                        "El personaje tiene el maximo de habilidades o ya tiene una con ese nombre",
                        "Regla incumplida",
                        JOptionPane.ERROR_MESSAGE);
            }
            cargarHabilidades();
        }
    }

    private void editarHabilidad() {
        int fila = TablaHabilidades.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una habilidad primero.");
            return;
        }

        DialogoHabilidad dlg = new DialogoHabilidad(this, tablaHab.getHabilidad(fila));
        dlg.setVisible(true);

        if (dlg.Guardado()) {
            if (!habilidadDAO.modificar(dlg.getHabilidad())) {
                JOptionPane.showMessageDialog(this,
                        "Ya existe una habilidad con ese nombre",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            cargarHabilidades();
        }
    }

    private void nuevoPersonaje() {
        DialogoPersonaje dlg = new DialogoPersonaje(this, null);
        dlg.setVisible(true);
        if (dlg.Guardado()) {
            if (new PersonajeDAO().insertar(dlg.getPersonaje()) == -1) {
                JOptionPane.showMessageDialog(this,
                        "Existe un personaje con ese nombre.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            cargarDatos();
        }
    }

    private void editarPersonaje() {
        Personaje p = personajeSeleccionado();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un personaje");
            return;
        }

        DialogoPersonaje dlg = new DialogoPersonaje(this, p);
        dlg.setVisible(true);

        if (dlg.Guardado()) {
            if (!new PersonajeDAO().modificar(dlg.getPersonaje())) {
                JOptionPane.showMessageDialog(this,
                        "Existe otro perssonaje con ese nombre.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            cargarDatos();
        }
    }

    private void nuevoObjeto() {
        DialogoObjeto dlg = new DialogoObjeto(this, null);
        dlg.setVisible(true);

        if (dlg.Guardado()) {
            if (new ObjetoDAO().insertar(dlg.getObjeto()) == -1) {
                JOptionPane.showMessageDialog(this,
                        "Existe un objeto con ese nombre.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            cargarDatos();
        }
    }

    private void editarObjeto() {
        int fila = TablaObjetos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un objeto primero.");
            return;
        }

        DialogoObjeto dlg = new DialogoObjeto(this,
                tablaObj.getObjeto(TablaObjetos.convertRowIndexToModel(fila)));
        dlg.setVisible(true);

        if (dlg.Guardado()) {
            if (!new ObjetoDAO().modificar(dlg.getObjeto())) {
                JOptionPane.showMessageDialog(this,
                        "Ya existe un objeto con ese nombre.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            cargarDatos();
        }
    }

    private void nuevoInventario() {
        DialogoInventario dlg = new DialogoInventario(this, null);
        dlg.setVisible(true);

        if (dlg.Guardado()) {
            if (new InventarioDAO().Insertar(dlg.getInventario()) == -1) {
                JOptionPane.showMessageDialog(this,
                        "El personaje ya tiene ese objeto, supera su peso máximo o ya lleva equipada un arma o armadura.",
                        "Regla incumplida", JOptionPane.ERROR_MESSAGE);
            }
            cargarDatos();
        }
    }

    private void editarInventario() {
        int fila = TablaInventario.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Elige una fila");
            return;
        }

        DialogoInventario dlg = new DialogoInventario(this,
                tablaInv.getInventario(TablaInventario.convertRowIndexToModel(fila)));
        dlg.setVisible(true);

        if (dlg.Guardado()) {
            if (!new InventarioDAO().modificar(dlg.getInventario())) {
                JOptionPane.showMessageDialog(this,
                        "Superaste el peso maximo o el personaje ya está equipado",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            cargarDatos();
        }
    }
    
    private void abrirCatalogos() {
    DialogoCatalogos dlg = new DialogoCatalogos(this, true);
    dlg.setVisible(true);
    cargarDatos();
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jRadioButtonMenuItem1 = new javax.swing.JRadioButtonMenuItem();
        PopUp = new javax.swing.JPopupMenu();
        pEditar = new javax.swing.JMenuItem();
        pEliminar = new javax.swing.JMenuItem();
        Pestañas = new javax.swing.JTabbedPane();
        Personajes = new javax.swing.JPanel();
        BuscarPersonaje = new javax.swing.JPanel();
        Buscar = new javax.swing.JLabel();
        cuadroBuscarPersonaje = new javax.swing.JTextField();
        slipPersonajes = new javax.swing.JSplitPane();
        Detalles = new javax.swing.JPanel();
        LDetalle = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        TablaHabilidades = new javax.swing.JTable();
        HabilidadBotones = new javax.swing.JPanel();
        bAñadir = new javax.swing.JButton();
        bEditar = new javax.swing.JButton();
        bQuitar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaPersonajes = new javax.swing.JTable();
        Inventario = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TablaInventario = new javax.swing.JTable();
        BuscarInventario = new javax.swing.JPanel();
        iBuscar = new javax.swing.JLabel();
        tBuscarInventario = new javax.swing.JTextField();
        Objetos = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TablaObjetos = new javax.swing.JTable();
        BuscarObjeto = new javax.swing.JPanel();
        lBuscar = new javax.swing.JLabel();
        tBuscarObjeto = new javax.swing.JTextField();
        Estado = new javax.swing.JPanel();
        lPersonajes = new javax.swing.JLabel();
        lObjetos = new javax.swing.JLabel();
        lInventario = new javax.swing.JLabel();
        lHabilidades = new javax.swing.JLabel();
        Menu = new javax.swing.JMenuBar();
        Archivo = new javax.swing.JMenu();
        Exportar_CSV = new javax.swing.JMenuItem();
        Salir = new javax.swing.JMenuItem();
        Edición = new javax.swing.JMenu();
        Nuevo = new javax.swing.JMenuItem();
        Editar = new javax.swing.JMenuItem();
        Eliminar = new javax.swing.JMenuItem();
        Catálogos = new javax.swing.JMenuItem();
        Ver = new javax.swing.JMenu();
        Tema_Claro = new javax.swing.JMenuItem();
        Tema_Oscuro = new javax.swing.JMenuItem();
        Ayuda = new javax.swing.JMenu();
        Acerca_de = new javax.swing.JMenuItem();

        jRadioButtonMenuItem1.setSelected(true);
        jRadioButtonMenuItem1.setText("jRadioButtonMenuItem1");

        pEditar.setText("Editar");
        pEditar.addActionListener(this::pEditarActionPerformed);
        PopUp.add(pEditar);

        pEliminar.setText("Eliminar");
        pEliminar.addActionListener(this::pEliminarActionPerformed);
        PopUp.add(pEliminar);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Personajes.setLayout(new java.awt.BorderLayout());

        BuscarPersonaje.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        Buscar.setText("Buscar");
        BuscarPersonaje.add(Buscar);
        BuscarPersonaje.add(cuadroBuscarPersonaje);

        Personajes.add(BuscarPersonaje, java.awt.BorderLayout.NORTH);

        slipPersonajes.setDividerLocation(250);
        slipPersonajes.setDividerSize(10);
        slipPersonajes.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);
        slipPersonajes.setToolTipText("");

        Detalles.setLayout(new java.awt.BorderLayout());

        LDetalle.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Detalles.add(LDetalle, java.awt.BorderLayout.NORTH);

        jScrollPane5.setToolTipText("");
        jScrollPane5.setColumnHeaderView(null);

        TablaHabilidades.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaHabilidades.setComponentPopupMenu(PopUp);
        TablaHabilidades.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane5.setViewportView(TablaHabilidades);

        Detalles.add(jScrollPane5, java.awt.BorderLayout.CENTER);

        HabilidadBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        bAñadir.setText("Añadir");
        bAñadir.addActionListener(this::bAñadirActionPerformed);
        HabilidadBotones.add(bAñadir);

        bEditar.setText("Editar");
        bEditar.addActionListener(this::bEditarActionPerformed);
        HabilidadBotones.add(bEditar);

        bQuitar.setText("Quitar");
        bQuitar.addActionListener(this::bQuitarActionPerformed);
        HabilidadBotones.add(bQuitar);

        Detalles.add(HabilidadBotones, java.awt.BorderLayout.SOUTH);

        slipPersonajes.setBottomComponent(Detalles);

        TablaPersonajes.setAutoCreateRowSorter(true);
        TablaPersonajes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaPersonajes.setComponentPopupMenu(PopUp);
        TablaPersonajes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(TablaPersonajes);

        slipPersonajes.setTopComponent(jScrollPane1);

        Personajes.add(slipPersonajes, java.awt.BorderLayout.CENTER);

        Pestañas.addTab("Personajes", Personajes);

        Inventario.setLayout(new java.awt.BorderLayout());

        TablaInventario.setAutoCreateRowSorter(true);
        TablaInventario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaInventario.setComponentPopupMenu(PopUp);
        TablaInventario.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(TablaInventario);

        Inventario.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        BuscarInventario.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        iBuscar.setText("Buscar");
        BuscarInventario.add(iBuscar);
        BuscarInventario.add(tBuscarInventario);

        Inventario.add(BuscarInventario, java.awt.BorderLayout.NORTH);

        Pestañas.addTab("Inventario", Inventario);

        Objetos.setLayout(new java.awt.BorderLayout());

        TablaObjetos.setAutoCreateRowSorter(true);
        TablaObjetos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaObjetos.setComponentPopupMenu(PopUp);
        TablaObjetos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane3.setViewportView(TablaObjetos);

        Objetos.add(jScrollPane3, java.awt.BorderLayout.CENTER);

        BuscarObjeto.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lBuscar.setText("Buscar");
        BuscarObjeto.add(lBuscar);
        BuscarObjeto.add(tBuscarObjeto);

        Objetos.add(BuscarObjeto, java.awt.BorderLayout.NORTH);

        Pestañas.addTab("Objetos", Objetos);

        getContentPane().add(Pestañas, java.awt.BorderLayout.CENTER);

        Estado.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lPersonajes.setText("Personajes");
        Estado.add(lPersonajes);

        lObjetos.setText("Objetos");
        Estado.add(lObjetos);

        lInventario.setText("Inventario");
        Estado.add(lInventario);

        lHabilidades.setText("Habilidades");
        Estado.add(lHabilidades);

        getContentPane().add(Estado, java.awt.BorderLayout.SOUTH);

        Archivo.setText("Archivo");

        Exportar_CSV.setText("Exportar CSV");
        Exportar_CSV.addActionListener(this::Exportar_CSVActionPerformed);
        Archivo.add(Exportar_CSV);

        Salir.setText("Salir");
        Salir.addActionListener(this::SalirActionPerformed);
        Archivo.add(Salir);

        Menu.add(Archivo);

        Edición.setText("Edición");

        Nuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        Nuevo.setText("Nuevo");
        Nuevo.addActionListener(this::NuevoActionPerformed);
        Edición.add(Nuevo);

        Editar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        Editar.setText("Editar");
        Editar.addActionListener(this::EditarActionPerformed);
        Edición.add(Editar);

        Eliminar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
        Eliminar.setText("Eliminar");
        Eliminar.addActionListener(this::EliminarActionPerformed);
        Edición.add(Eliminar);

        Catálogos.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        Catálogos.setText("Catálogos");
        Catálogos.addActionListener(this::CatálogosActionPerformed);
        Edición.add(Catálogos);

        Menu.add(Edición);

        Ver.setText("Ver");

        Tema_Claro.setText("Tema Claro");
        Tema_Claro.addActionListener(this::Tema_ClaroActionPerformed);
        Ver.add(Tema_Claro);

        Tema_Oscuro.setText("Tema Oscuro");
        Tema_Oscuro.addActionListener(this::Tema_OscuroActionPerformed);
        Ver.add(Tema_Oscuro);

        Menu.add(Ver);

        Ayuda.setText("Ayuda");

        Acerca_de.setText("Acerca de");
        Acerca_de.addActionListener(this::Acerca_deActionPerformed);
        Ayuda.add(Acerca_de);

        Menu.add(Ayuda);

        setJMenuBar(Menu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bEditarActionPerformed
        // TODO add your handling code here:
        editar(TablaHabilidades);
    }//GEN-LAST:event_bEditarActionPerformed

    private void Exportar_CSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exportar_CSVActionPerformed
        // TODO add your handling code here:
        exportarCSV();
    }//GEN-LAST:event_Exportar_CSVActionPerformed

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_SalirActionPerformed

    private void NuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NuevoActionPerformed
        // TODO add your handling code here:
        nuevo();
    }//GEN-LAST:event_NuevoActionPerformed

    private void EditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditarActionPerformed
        // TODO add your handling code here:
        editar(tablaActiva());
    }//GEN-LAST:event_EditarActionPerformed

    private void EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarActionPerformed
        // TODO add your handling code here:
        eliminar(tablaActiva());
    }//GEN-LAST:event_EliminarActionPerformed

    private void Tema_ClaroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tema_ClaroActionPerformed
        // TODO add your handling code here:
        FlatLightLaf.setup();
        FlatLaf.updateUI();
    }//GEN-LAST:event_Tema_ClaroActionPerformed

    private void Tema_OscuroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Tema_OscuroActionPerformed
        // TODO add your handling code here:
        FlatDarkLaf.setup();

        FlatLaf.updateUI();
    }//GEN-LAST:event_Tema_OscuroActionPerformed

    private void Acerca_deActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Acerca_deActionPerformed
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(this,
                "HeroForge version 1.67 Creador de personajes de rol",
                "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_Acerca_deActionPerformed

    private void pEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pEditarActionPerformed
        // TODO add your handling code here:
        editar((JTable) PopUp.getInvoker());
    }//GEN-LAST:event_pEditarActionPerformed

    private void pEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pEliminarActionPerformed
        // TODO add your handling code here:
        eliminar((JTable) PopUp.getInvoker());
    }//GEN-LAST:event_pEliminarActionPerformed

    private void bQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bQuitarActionPerformed
        // TODO add your handling code here:
        eliminar(TablaHabilidades);
    }//GEN-LAST:event_bQuitarActionPerformed

    private void bAñadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bAñadirActionPerformed
        // TODO add your handling code here:
        nuevaHabilidad();
    }//GEN-LAST:event_bAñadirActionPerformed

    private void CatálogosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CatálogosActionPerformed
        // TODO add your handling code here:
        abrirCatalogos();
    }//GEN-LAST:event_CatálogosActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
// 1. Aplicar FlatLaf ANTES de crear ningún componente Swing
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            System.err.println("No se pudo cargar FlatLaf: " + e.getMessage());
        }
// 2. Crear la tabla SQLite si todavía no existe
        DatabaseManager.inicializar();
// 3. Abrir la ventana en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem Acerca_de;
    private javax.swing.JMenu Archivo;
    private javax.swing.JMenu Ayuda;
    private javax.swing.JLabel Buscar;
    private javax.swing.JPanel BuscarInventario;
    private javax.swing.JPanel BuscarObjeto;
    private javax.swing.JPanel BuscarPersonaje;
    private javax.swing.JMenuItem Catálogos;
    private javax.swing.JPanel Detalles;
    private javax.swing.JMenu Edición;
    private javax.swing.JMenuItem Editar;
    private javax.swing.JMenuItem Eliminar;
    private javax.swing.JPanel Estado;
    private javax.swing.JMenuItem Exportar_CSV;
    private javax.swing.JPanel HabilidadBotones;
    private javax.swing.JPanel Inventario;
    private javax.swing.JLabel LDetalle;
    private javax.swing.JMenuBar Menu;
    private javax.swing.JMenuItem Nuevo;
    private javax.swing.JPanel Objetos;
    private javax.swing.JPanel Personajes;
    private javax.swing.JTabbedPane Pestañas;
    private javax.swing.JPopupMenu PopUp;
    private javax.swing.JMenuItem Salir;
    private javax.swing.JTable TablaHabilidades;
    private javax.swing.JTable TablaInventario;
    private javax.swing.JTable TablaObjetos;
    private javax.swing.JTable TablaPersonajes;
    private javax.swing.JMenuItem Tema_Claro;
    private javax.swing.JMenuItem Tema_Oscuro;
    private javax.swing.JMenu Ver;
    private javax.swing.JButton bAñadir;
    private javax.swing.JButton bEditar;
    private javax.swing.JButton bQuitar;
    private javax.swing.JTextField cuadroBuscarPersonaje;
    private javax.swing.JLabel iBuscar;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lBuscar;
    private javax.swing.JLabel lHabilidades;
    private javax.swing.JLabel lInventario;
    private javax.swing.JLabel lObjetos;
    private javax.swing.JLabel lPersonajes;
    private javax.swing.JMenuItem pEditar;
    private javax.swing.JMenuItem pEliminar;
    private javax.swing.JSplitPane slipPersonajes;
    private javax.swing.JTextField tBuscarInventario;
    private javax.swing.JTextField tBuscarObjeto;
    // End of variables declaration//GEN-END:variables
}
