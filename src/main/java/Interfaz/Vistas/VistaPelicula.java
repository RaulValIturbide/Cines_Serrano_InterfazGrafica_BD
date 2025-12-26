/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Interfaz.Vistas;

import DTO.PeliculaDTO;
import Tablas.PeliculasBD;
import Utilidades.EstadoEnum;
import Utilidades.ResultadoDTO;
import Utilidades.VentanaMensaje;


/**
 *
 * @author baske
 */
public class VistaPelicula extends javax.swing.JPanel {
    private static PeliculaDTO _peliculaDTO = new PeliculaDTO();

    /**
     * Creates new form VistaPelicula
     */
    public VistaPelicula() {
        initComponents();
        IniciarEstilos();
        CargarDatos();
        tbPeliculasSelectionChanged();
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
            tbPeliculas.setEnabled(false);
            
                        //MTO
            txtNombre.setEnabled(true);
            txtAutor.setEnabled(true);
            txtCalificacionEdad.setEnabled(true);
            lbNombre.setEnabled(true);
            lbAutor.setEnabled(true);
            lbCalificacionEdad.setEnabled(true);
            _peliculaDTO = new PeliculaDTO();
                //Extras
            _peliculaDTO.EsNuevo = true;
            break;
            case EstadoEnum.Edicion:
            BarraBotones.getComponent(0).setVisible(false);
            BarraBotones.getComponent(1).setVisible(false);   
            BarraBotones.getComponent(2).setVisible(true);// -> Guardar
            BarraBotones.getComponent(3).setVisible(true);// -> Cancelar   
            BarraBotones.getComponent(4).setVisible(true);// -> Eliminar
            //Tabla
            tbPeliculas.setEnabled(false);
            
                        //MTO
            txtNombre.setEnabled(true);
            txtAutor.setEnabled(true);
            txtCalificacionEdad.setEnabled(true);
            lbNombre.setEnabled(true);
            lbAutor.setEnabled(true);
            lbCalificacionEdad.setEnabled(true);
                //Extras
            _peliculaDTO.EsNuevo = false;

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
            txtAutor.setEnabled(false);
            txtCalificacionEdad.setEnabled(false);
            lbNombre.setEnabled(false);
            lbAutor.setEnabled(false);
            lbCalificacionEdad.setEnabled(false);
            
                //Tabla
            tbPeliculas.setEnabled(true);
        }
    }
    /**
     * Metodo para cargar la información de la tabla
     */
    private void CargarDatos(){
        tbPeliculas.setModel(PeliculasBD.ObtenerDatos());
        OcultarColumna();
        SeleccionaPrimeraFila();
    }
    
    /**
     * Metodo para ocultar la tabla ID pero mantenerla en los datos de la tabla y así
     * poder seguir accediendo a ella
     */
    private void OcultarColumna(){
        //Ocultar el ID
        tbPeliculas.getTableHeader().getColumnModel().getColumn(0).setPreferredWidth(0);
        tbPeliculas.getTableHeader().getColumnModel().getColumn(0).setMaxWidth(0);      
        tbPeliculas.getTableHeader().getColumnModel().getColumn(0).setMinWidth(0);
        tbPeliculas.getColumnModel().getColumn(0).setPreferredWidth(0); 
        tbPeliculas.getColumnModel().getColumn(0).setMaxWidth(0);
        tbPeliculas.getColumnModel().getColumn(0).setMinWidth(0);
    }
    
    /**
     * Este metodo se usa para registrar lo que el usuario ha escrito en el mantenimiento
     * y grabarlo en el DTO
     */
    private void CargarMTOEnDTO(){
        _peliculaDTO.Nombre = txtNombre.getText();
        _peliculaDTO.Autor = txtAutor.getText();
        try{
        _peliculaDTO.CalificacionEdad = Integer.parseInt(txtCalificacionEdad.getText());
        }catch(NumberFormatException nfe){
            _peliculaDTO.CalificacionEdad = 0;
        }
    }
    /**
     * Este metodo sirve para que el dto vaya cambiando dependiendo de la fila seleccionada,
     * la cual se le pasa por parametros
     * @param fila el numero de la fila seleccionada, se vincula con (tbPeliculasSelectionChanged)
     */
    private void ObtenerDTODesdeTabla(int fila) {
        _peliculaDTO.ID = Integer.parseInt(tbPeliculas.getValueAt(fila, 0).toString());
        _peliculaDTO.Nombre = tbPeliculas.getValueAt(fila, 1).toString();
        _peliculaDTO.Autor = tbPeliculas.getValueAt(fila, 2).toString(); 
        _peliculaDTO.CalificacionEdad = Integer.parseInt(tbPeliculas.getValueAt(fila, 3).toString()); 
        _peliculaDTO.EsNuevo = true;   
    }
    
    /**
     * Este metodo sirve para mostrar el dto en el Mantenimiento, por lo que solo usamos
     * los atributos que nos interesa mostrar al usuario Ej: el ID no lo necesitamos mostrar
     * aunque lo tengamos guardado en el DTO
     */
    private void CargarDTOEnMTO(){
        txtAutor.setText(_peliculaDTO.Autor);
        txtNombre.setText(_peliculaDTO.Nombre);
        txtCalificacionEdad.setText(String.valueOf(_peliculaDTO.CalificacionEdad));
    }
    
    /**
     * Metodo que comprueba si existe al menos una fila y la selecciona para despues
     * cargar el DTO con ella
     */
    private void SeleccionaPrimeraFila(){
        if(tbPeliculas.getRowCount() > 0){
            tbPeliculas.setRowSelectionInterval(0,0);
            btnModificar.setVisible(true);
            ObtenerDTODesdeTabla(0);
            CargarDTOEnMTO();
        }else{
            btnModificar.setVisible(false);
            _peliculaDTO = new PeliculaDTO();
            CargarDTOEnMTO();
        }
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Fondo = new javax.swing.JPanel();
        lbTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbPeliculas = new javax.swing.JTable();
        pnMantenimiento = new javax.swing.JPanel();
        txtNombre = new javax.swing.JTextField();
        lbNombre = new javax.swing.JLabel();
        lbAutor = new javax.swing.JLabel();
        txtAutor = new javax.swing.JTextField();
        lbCalificacionEdad = new javax.swing.JLabel();
        txtCalificacionEdad = new javax.swing.JTextField();
        BarraBotones = new javax.swing.JToolBar();
        btnNuevo = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();

        setName(""); // NOI18N
        setPreferredSize(new java.awt.Dimension(740, 500));

        Fondo.setPreferredSize(new java.awt.Dimension(740, 500));

        lbTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitulo.setText("PELICULAS");

        jScrollPane1.setMinimumSize(new java.awt.Dimension(300, 200));
        jScrollPane1.setName(""); // NOI18N
        jScrollPane1.setPreferredSize(new java.awt.Dimension(0, 0));

        tbPeliculas.setModel(new javax.swing.table.DefaultTableModel(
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
        tbPeliculas.setMinimumSize(new java.awt.Dimension(0, 0));
        tbPeliculas.setPreferredSize(null);
        tbPeliculas.setShowGrid(false);
        tbPeliculas.setShowHorizontalLines(true);
        jScrollPane1.setViewportView(tbPeliculas);

        pnMantenimiento.setPreferredSize(new java.awt.Dimension(300, 268));

        lbNombre.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbNombre.setText("Nombre");

        lbAutor.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbAutor.setText("Autor");

        lbCalificacionEdad.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbCalificacionEdad.setText("Calificación Edad");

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

        javax.swing.GroupLayout pnMantenimientoLayout = new javax.swing.GroupLayout(pnMantenimiento);
        pnMantenimiento.setLayout(pnMantenimientoLayout);
        pnMantenimientoLayout.setHorizontalGroup(
            pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnMantenimientoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnMantenimientoLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lbNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                            .addComponent(lbAutor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbCalificacionEdad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnMantenimientoLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtCalificacionEdad)
                                    .addComponent(txtAutor, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addComponent(BarraBotones, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addGap(26, 26, 26)
                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbAutor)
                    .addComponent(txtAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(pnMantenimientoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbCalificacionEdad)
                    .addComponent(txtCalificacionEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(81, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoLayout = new javax.swing.GroupLayout(Fondo);
        Fondo.setLayout(FondoLayout);
        FondoLayout.setHorizontalGroup(
            FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 740, Short.MAX_VALUE)
            .addGroup(FondoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnMantenimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoLayout.setVerticalGroup(
            FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(lbTitulo)
                .addGap(70, 70, 70)
                .addGroup(FondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnMantenimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FondoLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)))
                .addGap(110, 110, 110))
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

    private void btnNuevoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNuevoMouseClicked
        // TODO add your handling code here:
        EstablecerAspecto(EstadoEnum.Nuevo);
        CargarDTOEnMTO();
    }//GEN-LAST:event_btnNuevoMouseClicked

    private void btnModificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnModificarMouseClicked
        // TODO add your handling code here:
        EstablecerAspecto(EstadoEnum.Edicion);
    }//GEN-LAST:event_btnModificarMouseClicked

    private void btnCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCancelarMouseClicked
        // TODO add your handling code here:
        EstablecerAspecto(EstadoEnum.Consulta);
        SeleccionaPrimeraFila();
    }//GEN-LAST:event_btnCancelarMouseClicked

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnGuardarMouseClicked
        // TODO add your handling code here:
        if(_peliculaDTO != null){
            CargarMTOEnDTO();
            ResultadoDTO res = new ResultadoDTO();        
            res = PeliculasBD.GuardarDatos(_peliculaDTO);

            if(res.numeroError == 0){
                EstablecerAspecto(EstadoEnum.Consulta);
                CargarDatos();
                VentanaMensaje.mostrarCorrecto(this,res.mensaje);               
            }else
            {
                VentanaMensaje.mostrarError(this,res);
            }
        }
    }//GEN-LAST:event_btnGuardarMouseClicked

    private void btnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseClicked
        // TODO add your handling code here:
        ResultadoDTO  res = new ResultadoDTO();
        if(_peliculaDTO != null){
            res = PeliculasBD.BorrarFila(_peliculaDTO);
            
            if(res.numeroError == 0){
                EstablecerAspecto(EstadoEnum.Consulta);
                CargarDatos();
                SeleccionaPrimeraFila();
                VentanaMensaje.mostrarCorrecto(this,res.mensaje);
            }else{
                VentanaMensaje.mostrarError(this, res);
            }
        }
    }//GEN-LAST:event_btnEliminarMouseClicked

    /**
     * Este metodo añade el listener de cambio de seleccion en la tabla para que 
     * el DTO y el MTO cambien de manera dinámica conforme el usuario va eligiendo
     * las distintas filas, si no hay filas, el boton "modificar" desaparece y 
     * se vacía el DTO con uno nuevo al igual que el MTO
     */
    private void tbPeliculasSelectionChanged(){
       tbPeliculas.getSelectionModel().addListSelectionListener(e -> { 
           if (!e.getValueIsAdjusting()) { 
               int fila = tbPeliculas.getSelectedRow();
               if (fila != -1) { 
                   ObtenerDTODesdeTabla(fila);
                   CargarDTOEnMTO();
               }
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbAutor;
    private javax.swing.JLabel lbCalificacionEdad;
    private javax.swing.JLabel lbNombre;
    private javax.swing.JLabel lbTitulo;
    private javax.swing.JPanel pnMantenimiento;
    private javax.swing.JTable tbPeliculas;
    private javax.swing.JTextField txtAutor;
    private javax.swing.JTextField txtCalificacionEdad;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
