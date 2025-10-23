/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciapolimorfismoejercicio3;

/**
 *
 * @author Esteban
 */
public abstract class Empleado {
    private String nombre;
    private int id;
    
    //Constructor
    public Empleado(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }
    
    //Metodo abstracto
    public abstract double calcularSueldo();
    
    
    public void mostrarInfo() {
        System.out.println("ID: " + id + ", Nombre: " + nombre);
    }
    

    
    
    
    
    
    
    
    
}
