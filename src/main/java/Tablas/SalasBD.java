/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tablas;

import ConexionBD.ComunServicioCS;
import DTO.SalaDTO;
import Utilidades.ResultadoDTO;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author baske
 */
public class SalasBD {
    
    public static DefaultTableModel ObtenerDatos(){
        
        String sql = " SELECT s.ID,s.Nombre,p.Nombre as PeliculaNombre,s.PeliculaID,s.CapacidadSala "
                +    " FROM peliculas p inner join salas s on (p.ID = s.PeliculaID) ";
        
        return ComunServicioCS.ObtenerTabla(sql);
    }
    
    public static ResultadoDTO GuardarDatos(SalaDTO pSalaDTO){
        ResultadoDTO res = new ResultadoDTO();
        res = pSalaDTO.ValidarDatos();
        
        if(res.numeroError == 0){
            
            if(pSalaDTO.EsNuevo){
                res = AltaFila(pSalaDTO);
            }else{
                res = ModificarFila(pSalaDTO);
            }
        }       
        return res;
    }
    
    private static ResultadoDTO AltaFila(SalaDTO pSalaDTO){
        ResultadoDTO res = new ResultadoDTO();
       
        if(YaExiste(pSalaDTO.Nombre)){
            res.numeroError = 333;
            res.mensaje = "Esta sala ya existe";
        }else{
            String sql = " INSERT INTO Salas(Nombre,PeliculaID,CapacidadSala) "
                    +    " VALUES(?,?,?) ";

            Object[] parametros = new Object[]{
                pSalaDTO.Nombre,pSalaDTO.PeliculaID,pSalaDTO.CapacidadSala
            };

            int filasAfectadas = ComunServicioCS.EjecutarActualizar(sql, parametros);

            if(filasAfectadas > 0){
                res.mensaje = "Registro agregado correctamente";
            }else{
                res.numeroError = 104;
                res.mensaje = "Error agregando el registro, consulte Base de datos";
            }
        }
        return res;
    }
    
    private static ResultadoDTO ModificarFila(SalaDTO pSalaDTO){
        ResultadoDTO res = new ResultadoDTO();
        
        String sql = " UPDATE Salas "
                +    " SET Nombre = ?,"
                +    "     PeliculaID = ?,"
                +    "     CapacidadSala = ? ";
        
        Object[] parametros = new Object[]{
            pSalaDTO.Nombre,
            pSalaDTO.PeliculaID,
            pSalaDTO.CapacidadSala
        };
        int filasAfectadas = ComunServicioCS.EjecutarActualizar(sql, parametros);
        
        if(filasAfectadas > 0){
            res.mensaje = "Registro actualizado correctamente";
        }else{
            res.numeroError = 500;
            res.mensaje = "Error a la hora de actualizar el registro, consulte la base de datos";
        }
        return res;
    }
    
    public static ResultadoDTO BorrarFila(SalaDTO pSalaDTO){
        ResultadoDTO res = new ResultadoDTO();
        
       String sql = " DELETE FROM Salas "
               +    " WHERE ID = ? ";
       
       Object[] parametros = new Object[]{
           pSalaDTO.ID
       };
       
       int filasAfectadas = ComunServicioCS.EjecutarActualizar(sql, parametros);
       
       if(filasAfectadas > 0){
           res.mensaje = "Registro borrado con éxito";
       }else{
           res.numeroError = 500;
           res.mensaje ="Error borrando el registro,consulte base de datos";
       }
       return  res;
    }
    
    private static boolean YaExiste(String Nombre){
        
        String sql = " SELECT COUNT(*) "
                +    " FROM Salas "
                +    " WHERE Nombre = ? ";
        
        Object[] parametros = new Object[]{
            Nombre
        };
        
        return ComunServicioCS.EjecutarContar(sql,parametros) > 0;
    }
   
    
}
