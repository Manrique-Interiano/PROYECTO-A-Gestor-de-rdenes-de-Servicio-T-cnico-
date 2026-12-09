/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


/**
 *
 * @author maher
 */
public class Laptop extends EquipoReparacion{
    double tarifa = 0;
    
    //ATRIBUTOS PROPIOS
    private boolean esGamer;
    private boolean requiereRepuestoImportado;
    
    public Laptop(String nombreCliente, String fallaReportada, String urgencia, int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna, boolean esGamer, boolean requiereRepuestoImportado){
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        
        setEsGamer(esGamer);
        setRequiereRepuestoImportado(requiereRepuestoImportado);
    }
    
    //SETTERS DE LOS ATRIBUTOS
    public void setEsGamer(boolean gamer){
        this.esGamer = gamer;
    }
    
    public void setRequiereRepuestoImportado(boolean repuesto){
        this.requiereRepuestoImportado = repuesto;
    }
    
    //GETTERS DE LOS ATRIBUTOS
    public boolean getEsGamer(){
        return this.esGamer;
    }
    
    public boolean getRequiereRepuestoImportado(){
        return this.requiereRepuestoImportado;
    }
    
    //DEPENDIENDO SI ES GAMER O NO VA DEVOLVER LA TARIFA
    public double valortarifa(){
        if(getEsGamer()){
            tarifa = 500;
        }else{
            tarifa = 350;
        }
 
        return tarifa;
    }
    

    @Override
    public double calcularPresupuesto(){
        double subtotal;
        
        if(getRequiereRepuestoImportado()){
            subtotal = (getHorasManoObra() * valortarifa()) + 1200;
        }else{
            subtotal = getHorasManoObra() * valortarifa();
        }

        
        return aplicarExtrasYUrgencia(subtotal);
    }
     
    @Override
    public String getEspecificacionTecnica(){
        String gamer;
        String repuesto;
        
        if(getEsGamer()){
            gamer = "Gamer : Si";
        }else{
            gamer = "Gamer : No";
        }
        
        if(getRequiereRepuestoImportado()){
            repuesto = "Repuesto Importado : Si";
        }else{
            repuesto = "Repuesto Importado : No";
        }
        
        
        return gamer + " | " + repuesto;
    }
    
    @Override 
    public String getTipo(){
        
        return "Laptop";
    }
    
}
