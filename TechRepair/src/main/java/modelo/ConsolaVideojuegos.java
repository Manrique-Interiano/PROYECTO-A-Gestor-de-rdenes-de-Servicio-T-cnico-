/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author maher
 */
public class ConsolaVideojuegos extends EquipoReparacion{
    
    private int cantidadControles;
    
    public ConsolaVideojuegos(String nombreCliente, String fallaReportada, String urgencia, int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, int cantidadControles){
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        

        setCantidadControles(cantidadControles);
    }
    
    public void setCantidadControles(int cantidad){
        
        if(cantidad<0 || cantidad>4){
            throw new IllegalArgumentException("La cantidad de controles debe estar entre 0 y 4");
        }else{
            this.cantidadControles  = cantidad;
        }
        
    }
    
    public int getCantidadControles(){
        return this.cantidadControles;
    }
    
    
    @Override
    public double calcularPresupuesto(){
        double subtotalConsola;
        double subtotalControles;
        double subtotal;
        
        subtotalConsola = getHorasManoObra()*300;
        subtotalControles = getCantidadControles()*150;
        
        subtotal = subtotalConsola + subtotalControles;
        
        return aplicarExtrasYUrgencia(subtotal);
    }
     
    @Override
    public String getEspecificacionTecnica(){
        
        
        return "Controles : " + getCantidadControles();
    }
    
    @Override 
    public String getTipo(){
        
        return "Consola de Videojuegos";
    }
    
}
