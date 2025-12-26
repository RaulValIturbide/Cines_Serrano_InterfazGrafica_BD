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
public class SalaDTO {
    
    public int ID;
    public String Nombre;
    public String PeliculaNombre;
    public int PeliculaID;
    public int CapacidadSala;
    public boolean EsNuevo;
    
    public ResultadoDTO ValidarDatos(){
        ResultadoDTO res = new ResultadoDTO();
        int numError = 0;
        StringBuilder mensajero = new StringBuilder();
        if(Nombre.isEmpty() || Nombre.isBlank()){
            numError++;
            res.numeroError = 101;
            mensajero.append(numError).append("-Rellene el campo Nombre");
        }     
        if(PeliculaNombre.isEmpty() || PeliculaNombre.isBlank()){
            numError++;
            res.numeroError = 102;
            mensajero.append(numError).append("-Rellene el nombre de la pelicula de la sala");
        }
        if(CapacidadSala <= 0 ){
            numError++;
            res.numeroError = 103;
            mensajero.append(numError).append("-Rellene el campo CapacidadSala");
        }       
        if(res.numeroError != 0){
            res.mensaje = "Compruebe los siguientes campos: \n" + mensajero.toString();
        }
        return res;
    }
    
    @Override
    public String toString(){
        return " ID: " + ID + "\nNombre: " +  Nombre + "\nPeliculaNombre: "+ PeliculaNombre + "\nPeliculaId: " + PeliculaID +
                "\nCapacidadSALA: " + CapacidadSala + "\nEsnuevo: "+ EsNuevo;
    }
    
}
