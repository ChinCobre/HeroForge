/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package vista;

import dao.ClaseDAO;
import dao.ObjetoDAO;
import dao.PersonajeDAO;
import dao.RarezaDAO;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import modelo.Clase;
import modelo.Objeto;
import modelo.Personaje;
import modelo.Rareza;

/**
 *
 * @author paluo
 */
public class DialogoCatalogos extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoCatalogos.class.getName());
    private final ClaseDAO claseDAO = new ClaseDAO();
    private final RarezaDAO rarezaDAO = new RarezaDAO();

    private List<Clase> clases = new ArrayList<>();
    private List<Rareza> rarezas = new ArrayList<>();

    private final DefaultListModel<String> modeloClases = new DefaultListModel<>();
    private final DefaultListModel<String> modeloRarezas = new DefaultListModel<>();

    /**
     * Creates new form DialogoCatalogos
     */
    public DialogoCatalogos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        lClase.setModel(modeloClases);
        lRareza.setModel(modeloRarezas);

        bRenombrar.addActionListener(e -> renombrarClase());
        bBorrar.addActionListener(e -> borrarClase());
        bRenombrarR.addActionListener(e -> renombrarRareza());
        bBorrarR.addActionListener(e -> borrarRareza());

        cargarClases();
        cargarRarezas();
        setLocationRelativeTo(parent);
    }

    private String pedirNombre(String titulo, String inicial) {
        String nombre = (String) JOptionPane.showInputDialog(this, "Nombre:", titulo, JOptionPane.PLAIN_MESSAGE, null, null, inicial);

        if (nombre == null) {
            return null;
        }

        nombre = nombre.trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Introduce un nombre.");
            return null;
        }

        return nombre;
    }

    private void cargarClases() {
        clases = claseDAO.obtenerTodos();

        modeloClases.clear();

        if (clases == null) {
            clases = new ArrayList<>();
        }

        for (Clase clase : clases) {
            modeloClases.addElement(clase.getNombre());
        }
    }

    private boolean claseEnUso(int id) {
        List<Personaje> personajes = new PersonajeDAO().obtenerTodos();

        if (personajes == null) {
            return true;
        }

        for (Personaje personaje : personajes) {
            if (personaje.getClaseId() == id) {
                return true;
            }
        }

        return false;
    }

    private void anadirClase() {
        String nombre = pedirNombre("Añadir clase", "");

        if (nombre == null) {
            return;
        }

        if (claseDAO.insertar(new Clase(nombre)) == -1) {
            JOptionPane.showMessageDialog(this, "No se pudo añadir la clase.");
        }

        cargarClases();
    }

    private void renombrarClase() {
        int indice = lClase.getSelectedIndex();

        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una clase.");
            return;
        }

        Clase clase = clases.get(indice);
        String nombre = pedirNombre("Renombrar clase", clase.getNombre());

        if (nombre == null) {
            return;
        }

        clase.setNombre(nombre);

        if (!claseDAO.modificar(clase)) {
            JOptionPane.showMessageDialog(this, "No se pudo renombrar.");
        }

        cargarClases();
    }

    private void borrarClase() {
        int indice = lClase.getSelectedIndex();

        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una clase.");
            return;
        }

        Clase clase = clases.get(indice);

        if (claseEnUso(clase.getId())) {
            JOptionPane.showMessageDialog(this, "La clase está en uso.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Borrar esta clase?", "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (!claseDAO.borrar(clase.getId())) {
            JOptionPane.showMessageDialog(this, "No se pudo borrar.");
        }

        cargarClases();
    }

    private void cargarRarezas() {
        rarezas = rarezaDAO.obtenerTodos();

        modeloRarezas.clear();

        if (rarezas == null) {
            rarezas = new ArrayList<>();
        }

        for (Rareza rareza : rarezas) {
            modeloRarezas.addElement(rareza.getNombre());
        }
    }

    private boolean rarezaEnUso(int id) {
        List<Objeto> objetos = new ObjetoDAO().obtenerTodos();

        if (objetos == null) {
            return true;
        }

        for (Objeto objeto : objetos) {
            if (objeto.getRarezaId() == id) {
                return true;
            }
        }

        return false;
    }

    private void anadirRareza() {
        String nombre = pedirNombre("Añadir rareza", "");

        if (nombre == null) {
            return;
        }

        if (rarezaDAO.insertar(new Rareza(nombre)) == -1) {
            JOptionPane.showMessageDialog(this, "No se pudo añadir la rareza.");
        }

        cargarRarezas();
    }

    private void renombrarRareza() {
        int indice = lRareza.getSelectedIndex();

        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una rareza.");
            return;
        }

        Rareza rareza = rarezas.get(indice);
        String nombre = pedirNombre("Renombrar rareza", rareza.getNombre());

        if (nombre == null) {
            return;
        }

        rareza.setNombre(nombre);

        if (!rarezaDAO.modificar(rareza)) {
            JOptionPane.showMessageDialog(this, "No se pudo renombrar.");
        }

        cargarRarezas();
    }

    private void borrarRareza() {
        int indice = lRareza.getSelectedIndex();

        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una rareza.");
            return;
        }

        Rareza rareza = rarezas.get(indice);

        if (rarezaEnUso(rareza.getId())) {
            JOptionPane.showMessageDialog(this, "La rareza está en uso.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Borrar esta rareza?", "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (!rarezaDAO.borrar(rareza.getId())) {
            JOptionPane.showMessageDialog(this, "No se pudo borrar.");
        }

        cargarRarezas();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lClase = new javax.swing.JList<>();
        bAniadir = new javax.swing.JButton();
        bRenombrar = new javax.swing.JButton();
        bBorrar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        lRareza = new javax.swing.JList<>();
        bAniadirR = new javax.swing.JButton();
        bRenombrarR = new javax.swing.JButton();
        bBorrarR = new javax.swing.JButton();
        Cerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Clases");

        lClase.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lClase.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(lClase);

        bAniadir.setText("Añadir");
        bAniadir.addActionListener(this::bAniadirActionPerformed);

        bRenombrar.setText("Renombrar");
        bRenombrar.addActionListener(this::bRenombrarActionPerformed);

        bBorrar.setText("Borrar");
        bBorrar.addActionListener(this::bBorrarActionPerformed);

        jLabel2.setText("Rarezas");

        lRareza.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lRareza.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(lRareza);

        bAniadirR.setText("Añadir");
        bAniadirR.addActionListener(this::bAniadirRActionPerformed);

        bRenombrarR.setText("Renombrar");
        bRenombrarR.addActionListener(this::bRenombrarRActionPerformed);

        bBorrarR.setText("Borrar");
        bBorrarR.addActionListener(this::bBorrarRActionPerformed);

        Cerrar.setText("Cerrar");
        Cerrar.addActionListener(this::CerrarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel2)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(bAniadir)
                            .addGap(48, 48, 48)
                            .addComponent(bRenombrar)
                            .addGap(39, 39, 39)
                            .addComponent(bBorrar))
                        .addComponent(jLabel1)
                        .addComponent(jScrollPane1)
                        .addComponent(jScrollPane2))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bAniadirR)
                        .addGap(48, 48, 48)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(bRenombrarR)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(Cerrar)
                                .addGap(8, 8, 8)))
                        .addGap(39, 39, 39)
                        .addComponent(bBorrarR)))
                .addContainerGap(53, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bAniadir)
                    .addComponent(bRenombrar)
                    .addComponent(bBorrar))
                .addGap(26, 26, 26)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bAniadirR)
                    .addComponent(bRenombrarR)
                    .addComponent(bBorrarR))
                .addGap(18, 18, 18)
                .addComponent(Cerrar)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bAniadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bAniadirActionPerformed
        anadirClase();
    }//GEN-LAST:event_bAniadirActionPerformed

    private void bAniadirRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bAniadirRActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bAniadirRActionPerformed

    private void CerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CerrarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CerrarActionPerformed

    private void bRenombrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bRenombrarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bRenombrarActionPerformed

    private void bBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bBorrarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bBorrarActionPerformed

    private void bRenombrarRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bRenombrarRActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bRenombrarRActionPerformed

    private void bBorrarRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bBorrarRActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bBorrarRActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                DialogoCatalogos dialog = new DialogoCatalogos(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Cerrar;
    private javax.swing.JButton bAniadir;
    private javax.swing.JButton bAniadirR;
    private javax.swing.JButton bBorrar;
    private javax.swing.JButton bBorrarR;
    private javax.swing.JButton bRenombrar;
    private javax.swing.JButton bRenombrarR;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JList<String> lClase;
    private javax.swing.JList<String> lRareza;
    // End of variables declaration//GEN-END:variables
}
