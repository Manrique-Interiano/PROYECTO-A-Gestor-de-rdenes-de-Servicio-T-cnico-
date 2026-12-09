/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author maher
 */
public abstract class EquipoReparacion {
    
    /*ATRIBUTOS DE LA CLASE EQUIPOREPARACION*/
    private String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private String estado;
    private String urgencia;
    private int horasManoObra;
    private boolean respaldoDatos;
    private boolean limpiezaInterna;
    
    //CONTADOR DE ORDENES GENERAL
    private static int contadorOrdenes = 101;
    
    //CONSTRUCTOR

    public EquipoReparacion(String nombreCliente, String fallaReportada, String urgencia, int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna) {
        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        this.estado = "RECIBIDO";
        setHorasManoObra(horasManoObra);
        setRespaldoDatos(respaldoDatos);
        setLimpiezaInterna(limpiezaInterna);
        codigoOrden = "ORD-"+contadorOrdenes++;
    }
    
    
    
    
    
    //VALIDACIONES CON LOS SETTERS
    public void setNombreCliente(String nombre){
        if(nombre == null || nombre.isEmpty() == true){
            throw new IllegalArgumentException("El campo nombre no puede estar vacio");
        }else{
            this.nombreCliente = nombre;
        }
    }
    
    public void setFallaReportada(String falla){
        if(falla == null || falla.length()<5 || falla.isEmpty()){
            throw new IllegalArgumentException("La Falla reportada debe tener al menos 5 Caracteres");
        }else{
            this.fallaReportada = falla;
        }
    }
    
    public void setEstado(String estado){
        if(estado == null || estado.isEmpty() == true){
            throw new IllegalArgumentException("El estado debe ser RECIBIDO, EN DIAGNOSTICO o LISTO ENTREGA");
        }
        
        if(estado.equals("RECIBIDO") || estado.equals("EN_DIAGNOSTICO") || estado.equals("LISTO_ENTREGA")){
            this.estado = estado;
        }else{
            throw new IllegalArgumentException("El estado debe ser RECIBIDO, EN DIAGNOSTICO o LISTO ENTREGA");
        }
               
    }
    
     public void setUrgencia(String urgencia){
        if(urgencia == null || urgencia.isEmpty() == true){
            throw new IllegalArgumentException("La urgencia debe ser NORMAL, PRIORITARIO o GARANTIA");
        }
        
        if(urgencia.equals("NORMAL") || urgencia.equals("PRIORITARIO") || urgencia.equals("GARANTIA")){
            this.urgencia = urgencia;
        }else{
            throw new IllegalArgumentException("La urgencia debe ser NORMAL, PRIORITARIO o GARANTIA");

        }
     } 
     
     public void setHorasManoObra(int horas){
         if(horas<1 || horas>40){
             throw new IllegalArgumentException("Las horas de mano de obra deben estar entre 1 y 40");
         }else{
             this.horasManoObra = horas;
         }
     }
     
     public void setRespaldoDatos(boolean datos){
         this.respaldoDatos = datos;
     }
     
     public void setLimpiezaInterna(boolean datos){
         this.limpiezaInterna = datos;
     }
             
     
     
     //LOS GETTERS
     public String getCodigoOrden(){
         return this.codigoOrden;
     }
     
     public String getNombreCliente(){
         return this.nombreCliente;
     }
     
     public String getFallaReportada(){
         return this.fallaReportada;
     }
     
     public String getEstado(){
         return this.estado;
     }
     
     public String getUrgencia(){
         return this.urgencia;
     }
     
     public int getHorasManoObra(){
         return this.horasManoObra;
     }
     
     public boolean getRespaldoDatos(){
         return this.respaldoDatos;
     }
     
     public boolean getLimpiezaInterna(){
         return this.limpiezaInterna;
     }
     
     //METODOS EXTRAS
     
     protected double aplicarExtrasYUrgencia(double subtotal){
         double total = subtotal;
         if(getRespaldoDatos()){
           total = total + 200;  
         }
         
         if(getLimpiezaInterna()){
            total = total + 150;
         }
         
         if(getUrgencia().equals("PRIORITARIO")){
            total = total * 1.25;
         }
         
         if(getUrgencia().equals("GARANTIA")){
            total = 0;
         }
         
         return total;
     }
     
     public void avanzarEstado(){
         if(getEstado().equals("RECIBIDO")){
             this.estado = "EN_DIAGNOSTICO";
         }else if(getEstado().equals("EN_DIAGNOSTICO")){
             this.estado = "LISTO_ENTREGA";
         }else{
             throw new IllegalArgumentException("La orden ya esta lista para entrega y no puede avanzar mas");
         }
     }
     
     
     
     
     //METODO ABSTRACTOS
     public abstract double calcularPresupuesto();
     
     public abstract String getEspecificacionTecnica();
     
     public abstract String getTipo();
     
    }
    
    

