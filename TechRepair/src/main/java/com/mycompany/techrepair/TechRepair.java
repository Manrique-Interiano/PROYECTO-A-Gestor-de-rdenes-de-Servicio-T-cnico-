/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.techrepair;
import vista.FrmTechRepair;
import modelo.EquipoReparacion;
import modelo.Laptop;
import modelo.Smartphone;
import modelo.ConsolaVideojuegos;
import servicio.GestorTaller;


/**
 *
 * @author maher
 */
public class TechRepair {

    public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(() -> new FrmTechRepair().setVisible(true));
        
        //EquipoReparacion cliente = new EquipoReparacion("Manrique Interiano", "Tiene un problema con la Pantalla", "GARANTIA",25, 1,1);
        
        //nombreCliente, fallaReportada, urgencia, horasManoObra, respaldoDatos, limpiezaInterna, cambioPantalla, sistemaOperativo
        /*
        EquipoReparacion samsung = new Smartphone("Manrique",  "Tiene un problema con la pantalla","GARANTIA",4, true, false, "Android",true);
        
        System.out.println(samsung.getCodigoOrden());
        System.out.println(samsung.getNombreCliente());
        System.out.println(samsung.getEstado());
        System.out.println(samsung.calcularPresupuesto());
        System.out.println(samsung.getEspecificacionTecnica());
        
        System.out.println("----------------------------------");
        
        EquipoReparacion iphone = new Smartphone("Samuel","Tiene un problema un boton","PRIORITARIO",  4, false, false, "IOS",false);
        
        System.out.println(iphone.getCodigoOrden());
        System.out.println(iphone.getNombreCliente());
        System.out.println(iphone.getEstado());
        System.out.println(iphone.calcularPresupuesto());
        System.out.println(iphone.getEspecificacionTecnica());
        
        System.out.println("----------------------------------");
        
        EquipoReparacion pc = new Laptop("Ricardo","Tiene un problema un boton","NORMAL",  4, false, false, true, false);
        System.out.println(pc.getCodigoOrden());
        System.out.println(pc.getNombreCliente());
        System.out.println(pc.getUrgencia());
        System.out.println(pc.calcularPresupuesto());
        System.out.println(pc.getEspecificacionTecnica());
        
        System.out.println("----------------------------------");
        
        EquipoReparacion xbox = new ConsolaVideojuegos("Pablo", "Necesita una Limpieza", "NORMAL", 4, false,true, 2);
        System.out.println(xbox.getCodigoOrden());
        System.out.println(xbox.getNombreCliente());
        System.out.println(xbox.getEstado());
        System.out.println(xbox.getUrgencia());
        System.out.println(xbox.calcularPresupuesto());
        System.out.println(xbox.getEspecificacionTecnica());
               
        System.out.println("----------------------------------");
        GestorTaller ordenes = new GestorTaller();
        ordenes.registroOrden(xbox);
        ordenes.registroOrden(iphone);
        ordenes.registroOrden(pc);
        ordenes.registroOrden(samsung);
        
        System.out.println("Ordenes Registradas : " + ordenes.getOrdenes().size());
        System.out.println("Recaudacion total :" +ordenes.calcularRecaudacion("TODOS"));
        
        */
    }

    
}
