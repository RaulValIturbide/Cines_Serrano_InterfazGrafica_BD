/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import Utilidades.ResultadoDTO;

/**
 *
 * @author baske
 */
public class PeliculaDTO {
    
    public int ID;
    public String Nombre;
    public String Autor;
    public int CalificacionEdad;
    public boolean EsNuevo;
    
    
    public ResultadoDTO ValidarDatos(){
        int numeroErrores = 0;
        StringBuilder mensajero = new StringBuilder();
        ResultadoDTO res = new ResultadoDTO();
        if(Nombre.isEmpty() || Nombre.isBlank())
        {
            
            numeroErrores++;
            res.numeroError = 101;
            mensajero.append(numeroErrores).append("-Introduzca un Nombre\n");
        }
        if(Autor.isEmpty() || Autor.isBlank()){
            numeroErrores++;
            res.numeroError = 102;
            mensajero.append(numeroErrores).append("-Introduzca un autor\n");
        }
        if(CalificacionEdad == 0){
            numeroErrores++;
            res.numeroError = 103;
            mensajero.append(numeroErrores).append("-Introduzca una calificación de edad");
        }
        
        if(res.numeroError != 0){
            res.mensaje = "Compruebe los siguientes campos: \n" + mensajero.toString();
        }
        
        return res;
    }
    
}
