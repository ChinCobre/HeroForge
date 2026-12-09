/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package vista;

import dao.EstadisticasDAO;
import dao.ObjetoDAO;
import dao.PersonajeDAO;
import java.util.ArrayList;
import java.util.List;
import modelo.Inventario;
import modelo.Objeto;
import modelo.Personaje;

/**
 *
 * @author paluo
 */
public class DialogoInventario extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoInventario.class.getName());

    /**
     * Creates new form DialogoInventario
     */
    private Inventario inventario;
    private boolean guardado = false;
    private boolean editando;
    private boolean listo = false;
    private int cantidadOriginal;
    private List<Personaje> personajes;
    private List<Objeto> objetos;

    public DialogoInventario(java.awt.Frame parent, Inventario inventarioEditar) {
        super(parent, true);
        initComponents();
        setLocationRelativeTo(parent);
        cargarCombos();
        editando = inventarioEditar != null;
        if (editando) {
            this.inventario = inventarioEditar;
            cantidadOriginal = inventarioEditar.getCantidad();
            setTitle("Editar inventario");
            rellenarCampos();
        } else {
            this.inventario = new Inventario();
            setTitle("Añadir al inventario");
        }
        listo = true;
        actualizarPeso();
    }

    private void cargarCombos() {
        personajes = new PersonajeDAO().obtenerTodos();
        objetos = new ObjetoDAO().obtenerTodos();
        if (personajes == null) {
            personajes = new ArrayList<>();
        }
        if (objetos == null) {
            objetos = new ArrayList<>();
        }

        cPersonaje.removeAllItems();
        for (Personaje p : personajes) {
            cPersonaje.addItem(p.getNombre());
        }

        cObjeto.removeAllItems();
        for (Objeto o : objetos) {
            cObjeto.addItem(o.getNombre());
        }
    }

    private void rellenarCampos() {
        for (int i = 0; i < personajes.size(); i++) {
            if (personajes.get(i).getId() == inventario.getPersonajeId()) {
                cPersonaje.setSelectedIndex(i);
            }
        }

        for (int i = 0; i < objetos.size(); i++) {
            if (objetos.get(i).getId() == inventario.getObjetoId()) {
                cObjeto.setSelectedIndex(i);
            }
        }

        spinnerCantidad.setValue(inventario.getCantidad());
        checkEquipado.setSelected(inventario.isEquipado());
        cPersonaje.setEnabled(false);
        cObjeto.setEnabled(false);
    }

    private Personaje personajeActual() {
        int i = cPersonaje.getSelectedIndex();
        return i == -1 ? null : personajes.get(i);
    }

    private Objeto objetoActual() {
        int i = cObjeto.getSelectedIndex();
        return i == -1 ? null : objetos.get(i);
    }

    private double pesoFinal(Personaje p, Objeto o) {
        double base = new EstadisticasDAO().pesoTotal(p.getId());

        if (base < 0) {
            base = 0;
        }

        if (editando) {
            base -= o.getPeso() * cantidadOriginal;
        }
        return base + o.getPeso() * (Integer) spinnerCantidad.getValue();
    }

    private void actualizarPeso() {
        if (!listo) {
            return;
        }
        Personaje p = personajeActual();
        Objeto o = objetoActual();

        if (p == null || o == null) {
            return;
        }

        double total = pesoFinal(p, o);
        double max = p.getFuerza() * 5;

        int escala = 10;
        barraPeso.setMaximum((int) Math.round(max * escala));
        barraPeso.setValue((int) Math.min(Math.round(total * escala), barraPeso.getMaximum()));

        double totalDecimal = Math.round(total * 10) / 10.0;
        double maxDecimal = Math.round(max * 10) / 10.0;

        barraPeso.setString(totalDecimal + " / " + maxDecimal);
        barraPeso.setForeground(total > max ? java.awt.Color.RED : null);

        Error.setText(total > max ? "Superaste el peso maxiimo" : "");
    }

    private void guardar() {
        Personaje p = personajeActual();
        Objeto o = objetoActual();

        if (p == null || o == null) {
            Error.setText("Debes elegir un personaje y un objeto.");
            return;
        }

        double total = pesoFinal(p, o);

        if (total > p.getFuerza() * 5) {
            double max = p.getFuerza() * 5;
            double totalDecimal = Math.round(total * 10) / 10.0;
            double maxDecimal = Math.round(max * 10) / 10.0;

            Error.setText("Superas el peso maximo (" + totalDecimal + " de " + maxDecimal + ").");
            return;
        }

        inventario.setPersonajeId(p.getId());
        inventario.setObjetoId(o.getId());
        inventario.setCantidad((Integer) spinnerCantidad.getValue());
        inventario.setEquipado(checkEquipado.isSelected());

        guardado = true;
        dispose();
    }

    public boolean Guardado() {
        return guardado;
    }

    public Inventario getInventario() {
        return inventario;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        Error = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cPersonaje = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cObjeto = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        spinnerCantidad = new javax.swing.JSpinner();
        checkEquipado = new javax.swing.JCheckBox();
        jLabel4 = new javax.swing.JLabel();
        barraPeso = new javax.swing.JProgressBar();
        Guardar = new javax.swing.JButton();
        Cancelar = new javax.swing.JButton();

        jLabel5.setText("jLabel5");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        Error.setForeground(new java.awt.Color(255, 0, 0));

        jLabel1.setText("Personaje");

        cPersonaje.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cPersonaje.addActionListener(this::cPersonajeActionPerformed);

        jLabel2.setText("Objeto");

        cObjeto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cObjeto.addActionListener(this::cObjetoActionPerformed);

        jLabel3.setText("Cantidad");

        spinnerCantidad.setModel(new javax.swing.SpinnerNumberModel(1, 1, 99, 1));
        spinnerCantidad.addChangeListener(this::spinnerCantidadStateChanged);

        checkEquipado.setText("Equipado");
        checkEquipado.addActionListener(this::checkEquipadoActionPerformed);

        jLabel4.setText("Peso");

        barraPeso.setStringPainted(true);

        Guardar.setText("Guardar");
        Guardar.addActionListener(this::GuardarActionPerformed);

        Cancelar.setText("Cancelar");
        Cancelar.addActionListener(this::CancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(checkEquipado)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(barraPeso, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(cPersonaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 108, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(cObjeto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(59, 59, 59)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(spinnerCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(93, 93, 93))))
            .addGroup(layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(Guardar)
                .addGap(45, 45, 45)
                .addComponent(Cancelar)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(200, 200, 200)
                    .addComponent(Error)
                    .addContainerGap(322, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cPersonaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cObjeto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spinnerCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(checkEquipado)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(barraPeso, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Cancelar)
                    .addComponent(Guardar))
                .addContainerGap(49, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(150, 150, 150)
                    .addComponent(Error)
                    .addContainerGap(150, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void checkEquipadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkEquipadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_checkEquipadoActionPerformed

    private void GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarActionPerformed
        // TODO add your handling code here:
        guardar();
    }//GEN-LAST:event_GuardarActionPerformed

    private void CancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_CancelarActionPerformed

    private void cPersonajeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cPersonajeActionPerformed
        // TODO add your handling code here:
        actualizarPeso();
    }//GEN-LAST:event_cPersonajeActionPerformed

    private void cObjetoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cObjetoActionPerformed
        // TODO add your handling code here:
        actualizarPeso();
    }//GEN-LAST:event_cObjetoActionPerformed

    private void spinnerCantidadStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spinnerCantidadStateChanged
        // TODO add your handling code here:
        actualizarPeso();
    }//GEN-LAST:event_spinnerCantidadStateChanged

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
                DialogoInventario dialog = new DialogoInventario(new javax.swing.JFrame(), null);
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
    private javax.swing.JButton Cancelar;
    private javax.swing.JLabel Error;
    private javax.swing.JButton Guardar;
    private javax.swing.JProgressBar barraPeso;
    private javax.swing.JComboBox<String> cObjeto;
    private javax.swing.JComboBox<String> cPersonaje;
    private javax.swing.JCheckBox checkEquipado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JSpinner spinnerCantidad;
    // End of variables declaration//GEN-END:variables
}
