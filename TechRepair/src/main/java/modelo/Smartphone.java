/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author maher
 */
public class Smartphone extends EquipoReparacion {
    
    //ATRIBUTOS PROPIOS DE SMARTPHONE
    private String sistemaOperativo;
    private boolean cambioPantalla;
    
    //EL CONSTRUCTOR DE LA CLASE SMARTPHONE
    public Smartphone(String nombreCliente, String fallaReportada, String urgencia, int horasManoObra, 
                boolean respaldoDatos, boolean limpiezaInterna, String sistemaOperativo, boolean cambioPantalla){
        super(nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna);
        
        setCambioPantalla(cambioPantalla);
        setSistemaOperativo(sistemaOperativo);
        
    }
    
    //SETTERS DE LOS ATRIBUTOS DE SMARTPHONE
    public void setSistemaOperativo(String sistema){
        if(sistema == null || sistema.isEmpty()){
            throw new IllegalArgumentException("El sistema operativo debe ser Android o IOS");
        }
        
        if(sistema.equals("Android") || sistema.equals("IOS")){
            this.sistemaOperativo = sistema;
        }else{
            throw new IllegalArgumentException("El sistema operativo debe ser Android o IOS");
        }
    }
    
    public void setCambioPantalla(boolean opcion){
        this.cambioPantalla = opcion;
    }
    
    //GETTERS DE LOS ATRIBUTOS DE SMARTPHONE
    public String getSistemaOperativo(){
        return this.sistemaOperativo;
    }
    
    public boolean getCambioPantalla(){
        return this.cambioPantalla;
    }
    
    
    @Override
    public double calcularPresupuesto(){
        double subtotal;
        double subtotalPantalla = 0;
        double total;
        subtotal = getHorasManoObra()*250;
        
        if(getCambioPantalla() == true){
            subtotalPantalla = subtotalPantalla + 1800;
        }
        
        total = subtotal + subtotalPantalla;
        return aplicarExtrasYUrgencia(total);
    }
     
    @Override
    public String getEspecificacionTecnica(){
        String opcionPantalla;
        
        if(getCambioPantalla() == true){
            opcionPantalla = "Si";
        }else{
            opcionPantalla = "No";
        }

        return "Sistema Operativo: " + getSistemaOperativo() + " | " + "Cambio de pantalla: " + opcionPantalla;
    }
    
    @Override 
    public String getTipo(){
        
        return "Smartphone";
    }
    
    
}
