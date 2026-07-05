/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public class Administrador extends Usuario {

    
    private static Administrador admin;
    
    public Administrador(int id, String password, String nombre, String tipo_usuario, String Correo) {
        super(id, password, nombre, tipo_usuario, Correo);
    }
    
    // Método estático para obtener la instancia
    public static Administrador getSingletonInstance(int id, String password, String nombre, String tipoUsuario, String correo) {
        if (admin == null) {
            admin = new Administrador(id, password, nombre,tipoUsuario, correo);
        }
        else{
            System.out.println("Ya hay un administrador existente");
        }
        return admin;
    }

    public static Administrador getLiderSoft() {
        return admin;
    }

    public static void setLiderSoft(Administrador admin) {
        Administrador.admin = admin;
    }    
    
    
    
    public void eliminarMedicamento(){
        
    }
    
    public void editarMedicamento(){
        
    }
    
    public void actualizarMedicamento(){
        
    }
    
    public void agregarMedicamento(){
        System.out.println(nombre + " ha agregado un medicamento");
    }
}
