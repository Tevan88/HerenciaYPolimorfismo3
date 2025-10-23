/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package herenciapolimorfismoejercicio3;

import java.util.ArrayList;

/**
 *
 * @author Esteban
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Creamos la lista de empleados:
        ArrayList<Empleado> empleados = new ArrayList<>();
        
        //Creamos y agregamos empleados:
        empleados.add(new EmpleadoPlanta("Jorge Oldbery", 101, 15000, 5));
        empleados.add(new EmpleadoTemporal("Osvaldo Laport", 135, 500, 8));
        empleados.add(new EmpleadoPlanta("Natacha Paez", 109, 15000, 8));
        empleados.add(new EmpleadoPlanta("Ana Belen", 136, 12000, 2));
        empleados.add(new EmpleadoTemporal("Leo Dan", 155, 500, 6));
        empleados.add(new EmpleadoTemporal("Rosa Maria Juana Martinez", 141, 500, 10));
        
        for (Empleado empleado : empleados) {
            empleado.mostrarInfo();
            double sueldo = empleado.calcularSueldo();        //AQUÍ ME HICE UN LÍO POR LO QUE TUVE QUE PEDIRLE A LA IA UNA AYUDA
            if (empleado instanceof EmpleadoPlanta) {
                // Downcasting seguro: convertimos a EmpleadoPlanta
                EmpleadoPlanta ep = (EmpleadoPlanta) empleado;
                System.out.println("-> CLASIFICACION: Empleado de Planta. Antiguedad: " + ep.getAntiguedadAnios() + " anios.");
            } else if (empleado instanceof EmpleadoTemporal) {
                // Downcasting seguro: convertimos a EmpleadoTemporal
                EmpleadoTemporal et = (EmpleadoTemporal) empleado;
                System.out.println("-> CLASIFICACION: Empleado Temporal. Horas: " + et.getHorasTrabajadas() + " horas.");
            }
            System.out.println("-------------------------------------------");
        }
    }
}
        
        
        
    
    

