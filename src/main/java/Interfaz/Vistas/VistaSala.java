/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Interfaz.Vistas;

import DTO.SalaDTO;
import Tablas.PeliculasBD;
import Tablas.SalasBD;
import Utilidades.ComboItem;
import Utilidades.EstadoEnum;
import Utilidades.ResultadoDTO;
import Utilidades.VentanaMensaje;

/**
 *
 * @author baske
 */
public class VistaSala extends javax.swing.JPanel {

    /**
     * Creates new form VistaSala
     */
    private static SalaDTO _SalaDTO = new SalaDTO();
    public VistaSala() {
        initComponents();
        IniciarEstilos();       
        PeliculasBD.ObtenerListaPeliculas(cboPeliculaNombre);
        tbSalas_SelectionChanged();
        ComboListener();
        CargarDatos();
    }
    
    private void IniciarEstilos(){
        lbTitulo.putClientProperty( "FlatLaf.style", "font: 300% semibold.font" );
        EstablecerAspecto(EstadoEnum.Consulta);
    }
    

    private void EstablecerAspecto(EstadoEnum estadoEnum){
        switch(estadoEnum)
        {
            case EstadoEnum.Nuevo:
                //BarraBotones
            BarraBotones.getComponent(0).setVisible(false);
            BarraBotones.getComponent(1).setVisible(false);   
            BarraBotones.getComponent(2).setVisible(true);// -> Guardar
            BarraBotones.getComponent(3).setVisible(true);// -> Cancelar   
            BarraBotones.getComponent(4).setVisible(false);// -> Eliminar
                //Tabla
            tbSalas.setEnabled(false);
            
                        //MTO
            txtNombre.setEnabled(true);
            txtCapacidadSala.setEnabled(true);
            cboPeliculaNombre.setEnabled(true);
            lbNombre.setEnabled(true);
            lbNombrePelicula.setEnabled(true);
            lbCapacidadSala.setEnabled(true);
                //Extras
            _SalaDTO.EsNuevo = true;
            break;
            case EstadoEnum.Edicion:
            BarraBotones.getComponent(0).setVisible(false);
            BarraBotones.getComponent(1).setVisible(false);   
            BarraBotones.getComponent(2).setVisible(true);// -> Guardar
            BarraBotones.getComponent(3).setVisible(true);// -> Cancelar   
            BarraBotones.getComponent(4).setVisible(true);// -> Eliminar
            //Tabla
            tbSalas.setEnabled(false);
            
                        //MTO
            txtNombre.setEnabled(true);
            txtCapacidadSala.setEnabled(true);
            cboPeliculaNombre.setEnabled(true);
            lbNombre.setEnabled(true);
            lbNombrePelicula.setEnabled(true);
            lbCapacidadSala.setEnabled(true);
                //Extras
            _SalaDTO.EsNuevo = false;

            break;
            case EstadoEnum.Consulta:
               //BarraBotones
            BarraBotones.getComponent(0).setVisible(true);
            BarraBotones.getComponent(1).setVisible(true);   
            BarraBotones.getComponent(2).setVisible(false);// -> Guardar
            BarraBotones.getComponent(3).setVisible(false);// -> Cancelar   
            BarraBotones.getComponent(4).setVisible(false);// -> Eliminar
            
            //MTO
            txtNombre.setEnabled(false);
            txtCapacidadSala.setEnabled(false);
            cboPeliculaNombre.setEnabled(false);
            lbNombre.setEnabled(false);
            lbNombrePelicula.setEnabled(false);
            lbCapacidadSala.setEnabled(false);
            
                //Tabla
            tbSalas.setEnabled(true);
        }
    }
    
    private void CargarDatos(){
        tbSalas.setModel(SalasBD.ObtenerDatos());
        OcultarColumna();
        SeleccionaPrimeraFila();
    }
    
    /**
     * Este metodo sirve para ocultar la columna PeliculaNombre y el ID,pero poder cargarla en el DTO sin que 
     * se muestre en la interfaz
     */
    private void OcultarColumna(){
        //Ocultar el ID
        tbSalas.getTableHeader().getColumnModel().getColumn(0).setPreferredWidth(0);
        tbSalas.getTableHeader().getColumnModel().getColumn(0).setMaxWidth(0);      
        tbSalas.getTableHeader().getColumnModel().getColumn(0).setMinWidth(0);
        tbSalas.getColumnModel().getColumn(0).setPreferredWidth(0); 
        tbSalas.getColumnModel().getColumn(0).setMaxWidth(0);
        tbSalas.getColumnModel().getColumn(0).setMinWidth(0);
        //Ocultar el PeliculaNombre
        tbSalas.getTableHeader().getColumnModel().getColumn(2).setPreferredWidth(0);
        tbSalas.getTableHeader().getColumnModel().getColumn(2).setMaxWidth(0);      
        tbSalas.getTableHeader().getColumnModel().getColumn(2).setMinWidth(0);
        tbSalas.getColumnModel().getColumn(2).setPreferredWidth(0); 
        tbSalas.getColumnModel().getColumn(2).setMaxWidth(0);
        tbSalas.getColumnModel().getColumn(2).setMinWidth(0);
    }
    
    private void ObtenerDTODesdeTabla(int fila) {       
        if (fila != -1) {
            _SalaDTO.ID = Integer.parseInt(tbSalas.getValueAt(fila, 0).toString());
            _SalaDTO.Nombre = tbSalas.getValueAt(fila, 1).toString();
            _SalaDTO.PeliculaID = Integer.parseInt(tbSalas.getValueAt(fila, 3).toString());
            _SalaDTO.PeliculaNombre = tbSalas.getValueAt(fila,2).toString();
            _SalaDTO.CapacidadSala = Integer.parseInt(tbSalas.getValueAt(fila, 4).toString()); 
        }
    }
    
    private void CargarDTOEnMTO() { 
        if (_SalaDTO != null){
            txtNombre.setText(_SalaDTO.Nombre);
            txtCapacidadSala.setText(String.valueOf(_SalaDTO.CapacidadSala));

            for (int i = 0; i < cboPeliculaNombre.getItemCount(); i++) {
                Object item = cboPeliculaNombre.getItemAt(i);
                if (item instanceof ComboItem combo && combo.Identificador == _SalaDTO.PeliculaID) {
                    cboPeliculaNombre.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    
    private void CargarMTOEnDTO(){
        if(_SalaDTO != null){
            _SalaDTO.Nombre = txtNombre.getText();

            Object item = cboPeliculaNombre.getSelectedItem();
            if (item instanceof ComboItem combo) {
                _SalaDTO.PeliculaID = combo.Identificador;
                _SalaDTO.PeliculaNombre = combo.Texto;
            }

            try {
                _SalaDTO.CapacidadSala = Integer.parseInt(txtCapacidadSala.getText());
            } catch(NumberFormatException nfe){
                _SalaDTO.CapacidadSala = 0;
            }
        }
    }

    
    private void SeleccionaPrimeraFila(){        
        if(tbSalas.getRowCount() > 0){
            tbSalas.setRowSelectionInterval(0,0);
            CargarDTOEnMTO();
            btnModificar.setVisible(true);
        }else{
            _SalaDTO = new SalaDTO();
            CargarDTOEnMTO();
            btnModificar.setVisible(false);
        }   
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        lbTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbSalas = new javax.swing.JTable();
        pnMantenimiento = new javax.swing.JPanel();
        txtNombre = new javax.swing.JTextField();
        lbNombre = new javax.swing.JLabel();
        lbNombrePelicula = new javax.swing.JLabel();
        lbCapacidadSala = new javax.swing.JLabel();
        txtCapacidadSala = new javax.swing.JTextField();
        BarraBotones = new javax.swing.JToolBar();
        btnNuevo = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        cboPeliculaNombre = new javax.swing.JComboBox<>();

        setPreferredSize(new java.awt.Dimension(740, 500));

        Fondo.setPreferredSize(new java.awt.Dimension(740, 500));

        lbTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitulo.setText("SALAS");

        tbSalas.setModel(new javax.swing.table.DefaultTableModel(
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
        tbSalas.setMinimumSize(new java.awt.Dimension(0, 0));
        tbSalas.setPreferredSize(null);
        tbSalas.setShowGrid(false);
        jScrollPane1.setViewportView(tbSalas);

        pnMantenimiento.setRequestFocusEnabled(false);

        lbNombre.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbNombre.setText("Nombre Sala");

        lbNombrePelicula.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbNombrePelicula.setText("Nombre pelicula");

        lbCapacidadSala.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbCapacidadSala.setText("Capacidad Sala");

        BarraBotones.setBorder(null);
        BarraBotones.setRollover(true);

        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo-btn.png"))); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNuevo.setFocusable(false);
        btnNuevo.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnNuevo.setIconTextGap(3);
        btnNuevo.setMaximumSize(new java.awt.Dimension(70, 30));
        btnNuevo.setPreferredSize(new java.awt.Dimension(66, 20));
        btnNuevo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNuevoMouseClicked(evt);
            }
        });
        BarraBotones.add(btnNuevo);

        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/btn-modificar.png"))); // NOI18N
        btnModificar.setText("Modificar");
        btnModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnModificar.setFocusable(false);
        btnModificar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnModificar.setIconTextGap(3);
        btnModificar.setMaximumSize(new java.awt.Dimension(80, 30));
        btnModificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnModificarMouseClicked(evt);
            }
        });
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        BarraBotones.add(btnModificar);

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/btn-guardar.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.setFocusable(false);
        btnGuardar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnGuardar.setMaximumSize(new java.awt.Dimension(80, 30));
        btnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnGuardarMouseClicked(evt);
            }
        });
        BarraBotones.add(btnGuardar);

        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/btn-cancelar.png"))); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelar.setFocusable(false);
        btnCancelar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnCancelar.setMaximumSize(new java.awt.Dimension(85, 30));
        btnCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCancelarMouseClicked(evt);
            }
        });
        BarraBotones.add(btnCancelar);

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/btn-eliminar.png"))); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEliminar.setFocusable(false);
        btnEliminar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnEliminar.setIconTextGap(3);
        btnEliminar.setMaximumSize(new java.awt.Dimension(80, 30));
        btnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnEliminarMouseClicked(evt);
            }
        });
        BarraBotones.add(btnEliminar);

        cboPeliculaNombre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout pnMantenimientoLayout = new javax.swing.GroupLayout(pnMantenimiento);
        pnMantenimiento.setLayout(pnMantenimientoLayout);
        pnMantenimientoLayout.setHorizontalGroup(
            pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnMantenimientoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnMantenimientoLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbNombrePelicula, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                            .addComponent(lbNombre, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbCapacidadSala, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                                .addComponent(txtCapacidadSala))
                            .addComponent(cboPeliculaNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(BarraBotones, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnMantenimientoLayout.setVerticalGroup(
            pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnMantenimientoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BarraBotones, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombrePelicula)
                    .addComponent(cboPeliculaNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbCapacidadSala)
                    .addComponent(txtCapacidadSala, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(63, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoLayout = new javax.swing.GroupLayout(Fondo);
        Fondo.setLayout(FondoLayout);
        FondoLayout.setHorizontalGroup(
            FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(FondoLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnMantenimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        FondoLayout.setVerticalGroup(
            FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(lbTitulo)
                .addGap(67, 67, 67)
                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnMantenimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(125, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Fondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Fondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseClicked
        // TODO add your handling code here:
        if(_SalaDTO != null){
            ResultadoDTO res = new ResultadoDTO();
            
            res = SalasBD.BorrarFila(_SalaDTO);
            if(res.numeroError == 0){
                EstablecerAspecto(EstadoEnum.Consulta);
                CargarDatos();
                SeleccionaPrimeraFila();
                VentanaMensaje.mostrarCorrecto(this,res.mensaje);
            }else{
                VentanaMensaje.mostrarError(this,res);
            }
        }
    }//GEN-LAST:event_btnEliminarMouseClicked

    private void btnCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCancelarMouseClicked
        // TODO add your handling code here:
        EstablecerAspecto(EstadoEnum.Consulta);
      
    }//GEN-LAST:event_btnCancelarMouseClicked

    private void btnGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnGuardarMouseClicked
        // TODO add your handling code here:
        if(_SalaDTO != null){
            CargarMTOEnDTO();
            ResultadoDTO res = new ResultadoDTO();
            res = SalasBD.GuardarDatos(_SalaDTO);
            if(res.numeroError == 0){
                VentanaMensaje.mostrarCorrecto(this,res.mensaje);
                EstablecerAspecto(EstadoEnum.Consulta);
                CargarDatos();
                System.out.println(_SalaDTO.toString());
            }else{
                VentanaMensaje.mostrarError(this, res);
            }
        }
    }//GEN-LAST:event_btnGuardarMouseClicked

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnModificarMouseClicked
        // TODO add your handling code here:
        EstablecerAspecto(EstadoEnum.Edicion);
    }//GEN-LAST:event_btnModificarMouseClicked

    private void btnNuevoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNuevoMouseClicked
        // TODO add your handling code here:
        EstablecerAspecto(EstadoEnum.Nuevo);
       
    }//GEN-LAST:event_btnNuevoMouseClicked

    /**
     * Metodo para agregar un "selection changed" para que se cambie el dto
     * de manera dinamica según vaya seleccionando el usuario
     */
    private void tbSalas_SelectionChanged(){
        tbSalas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) { 
               int fila = tbSalas.getSelectedRow();
               if (fila != -1) { 
                   ObtenerDTODesdeTabla(fila);
                   CargarDTOEnMTO();
               }
           } 
        });      
    }
    private void ComboListener(){
        cboPeliculaNombre.addActionListener(e -> {
            Object item = cboPeliculaNombre.getSelectedItem();
            if (item instanceof ComboItem combo) {
                _SalaDTO.PeliculaID = combo.Identificador;
                _SalaDTO.PeliculaNombre = combo.Texto;
            }
        });
    }

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToolBar BarraBotones;
    private javax.swing.JPanel Fondo;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JComboBox<String> cboPeliculaNombre;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbCapacidadSala;
    private javax.swing.JLabel lbNombre;
    private javax.swing.JLabel lbNombrePelicula;
    private javax.swing.JLabel lbTitulo;
    private javax.swing.JPanel pnMantenimiento;
    private javax.swing.JTable tbSalas;
    private javax.swing.JTextField txtCapacidadSala;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
