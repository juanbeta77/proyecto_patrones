/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) { 
        
        Administrador admin = Administrador.getSingletonInstance(1, "Juan", "EAS@gmail.com", "pass", "Administrador");
        
        Administrador admin2 = Administrador.getSingletonInstance(2, "Juan", "EAS@gmail.com", "pass", "Administrador");
        
        System.out.println("Datos: "+ admin.getNombre());
        
        admin.agregarMedicamento();
        
        Medicamento medi1 = new Capsula(500, "dura", "roja y blanca","Amoxicilina", "Antibiótico", "2026-03-15", "L12345",500, "alergia a penicilina", "náuseas leves", 150);
        
        medi1.mostrarInfo();
        
    }
    
    
    
}
