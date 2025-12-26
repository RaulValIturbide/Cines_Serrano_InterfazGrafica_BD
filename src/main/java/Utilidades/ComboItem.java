/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utilidades;

/**
 *
 * @author baske
 */
public class ComboItem {
    public int Identificador;
    public String Texto;
    
    public ComboItem(int Identificador,String Texto){
        this.Identificador = Identificador;
        this.Texto = Texto;
    }
    
    @Override
    public String toString(){
        return Texto;
    }
}
