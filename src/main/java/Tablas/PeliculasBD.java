/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tablas;

import ConexionBD.ComunServicioCS;
import DTO.PeliculaDTO;
import Utilidades.ComboItem;
import Utilidades.ResultadoDTO;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author baske
 */
public class PeliculasBD {
    
    public static DefaultTableModel ObtenerDatos(){
        String sql = " SELECT * "
                +    " FROM Peliculas ";
        
        return ComunServicioCS.ObtenerTabla(sql);
    }
    
    public static ResultadoDTO GuardarDatos(PeliculaDTO pPeliculaDTO){
        ResultadoDTO res = new ResultadoDTO();
        res = pPeliculaDTO.ValidarDatos();
        if(res.numeroError == 0){
            if(pPeliculaDTO.EsNuevo){
                res = AltaFila(pPeliculaDTO);
            }else{
                res = ModificarFila(pPeliculaDTO);
            }
        }        
        return res;
    }
    
    private static ResultadoDTO AltaFila(PeliculaDTO pPeliculaDTO){
        ResultadoDTO res = new ResultadoDTO();
        if(YaExiste(pPeliculaDTO.Nombre)){
            res.numeroError = 333;
            res.mensaje = "Este registro ya existe en la base de datos";
        }else{
                String sql = " INSERT INTO Peliculas(Nombre,Autor,CalificacionEdad)"
                +    " VALUES(?,?,?) ";
        
                int filasAfectadas = ComunServicioCS.EjecutarActualizar(sql,pPeliculaDTO.Nombre,pPeliculaDTO.Autor,pPeliculaDTO.CalificacionEdad);

                if(filasAfectadas > 0){
                    res.mensaje = "Registro agregado con éxito";
                }
                else{
                    res.numeroError = 101;
                    res.mensaje = "Error agregando el registro, intentelo de nuevo";
                }
        }       
       return res;
    }
    
    private static ResultadoDTO ModificarFila(PeliculaDTO pPeliculaDTO){
        ResultadoDTO res = new ResultadoDTO();
        
        String sql = " UPDATE Peliculas "
                +    " SET Nombre = ?,"
                +    "     Autor = ?,"
                +    "     CalificacionEdad = ? "
                +    "     WHERE ID = ?";
        
         Object[] parametros = new Object[]{
                    pPeliculaDTO.Nombre,
                    pPeliculaDTO.Autor,
                    pPeliculaDTO.CalificacionEdad,
                    pPeliculaDTO.ID
                };

        
        int filasAfectadas = ComunServicioCS.EjecutarActualizar(sql,parametros);
        
        if(filasAfectadas > 0){
            res.mensaje = "Registro actualizado con éxito";
        }else{
            res.numeroError = 101;
            res.mensaje = "Error al intentar modificar el registro, intentelo de nuevo";
        }
        return res;
    }
    
    public static ResultadoDTO BorrarFila(PeliculaDTO pPeliculaDTO){
        ResultadoDTO res = new ResultadoDTO();
        
        String sql = " DELETE FROM Peliculas "
                +    " WHERE ID = ? ";
        
        Object[] parametros = new Object[]{
            pPeliculaDTO.ID
        };
        
        int filasAfectadas = ComunServicioCS.EjecutarActualizar(sql, parametros);
        
        if(filasAfectadas > 0){
            res.mensaje = "Registro eliminado con éxito";
        }else{
            res.numeroError = 104;
            res.mensaje = "Error al agregar el registro,intentelo de nuevo";
        }
        return res;
    }
    
public static void ObtenerListaPeliculas(JComboBox cbo){ 
    DefaultComboBoxModel<ComboItem> modelo = new DefaultComboBoxModel<>();
    String sql = " SELECT ID, Nombre "
            +    " FROM Peliculas "
            +    " ORDER BY Nombre";
    ArrayList<ComboItem> peliculas = ComunServicioCS.RellenarComboBox(sql);
    
    for (ComboItem item : peliculas) {
        modelo.addElement(item);
    }
    cbo.setModel(modelo);
}
    
    private static boolean YaExiste(String nombre){
        String sql = " Select Count(*) "
                +    " From Peliculas "
                +    " Where Nombre = ? ";
        
        Object[] parametros = new Object[]{
            nombre
        };
        int filasAfectadas = ComunServicioCS.EjecutarContar(sql,parametros);
        
        return filasAfectadas > 0;
    }
    
}
