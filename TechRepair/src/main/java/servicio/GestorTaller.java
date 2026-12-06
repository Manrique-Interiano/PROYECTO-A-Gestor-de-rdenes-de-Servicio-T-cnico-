/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;
import java.util.ArrayList;
import modelo.EquipoReparacion;


/**
 *
 * @author maher
 */
public class GestorTaller {
    
    private ArrayList<EquipoReparacion> ordenes = new ArrayList();
    
    public GestorTaller(){
        ordenes = new ArrayList();
    }
    
    //VERIFICAMOS QUE LA ORDEN NO SEA NULA
    public void registroOrden(EquipoReparacion orden){
        if(orden == null){
            throw new IllegalArgumentException("La orden no puede ser nula");
        }else{
            ordenes.add(orden);
        }
        
    }
    
    //GETTER DE ORDEN
    public ArrayList<EquipoReparacion> getOrdenes(){
        return this.ordenes;
    }
    
    
    //FILTRAR POR ESTADO
    public ArrayList<EquipoReparacion> filtrarPorEstado(String estado){
        ArrayList<EquipoReparacion> resultado = new ArrayList();
        int indice = 0;
        while(indice < ordenes.size()){
            EquipoReparacion orden = ordenes.get(indice);
            if(estado.equals("TODOS") || orden.getEstado().equals(estado)){
                resultado.add(orden);
            }
            indice +=1;
        }
        return resultado;
    }
    
    //BUSCAR POR CODIGO
    public EquipoReparacion BuscarCodigo(String codigo){
        int indice = 0;
        
        while(indice < ordenes.size()){
            EquipoReparacion orden = ordenes.get(indice);
            if(orden.getCodigoOrden().equals(codigo)){
                return orden;
            }
            indice +=1;
        }
       return null;
    }
    
    //AvanzarEstado
    public void AvanzarEstado(String codigo){
        EquipoReparacion orden = BuscarCodigo(codigo);
        
        if(orden == null){
            throw new IllegalArgumentException("No existe una orden con ese Codigo");
        }else{
            orden.avanzarEstado();
        }
    }
    
    //CALCULAR RECAUDACION
    public double calcularRecaudacion(String estado){
        ArrayList<EquipoReparacion> filtradas = filtrarPorEstado(estado);
        double total = 0;
        int indice = 0;
        while(indice < filtradas.size()){
            EquipoReparacion orden = filtradas.get(indice);
            total += orden.calcularPresupuesto();
            indice +=1;
        }
        return total;
    }
    
}
