/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public class Usuario {
    protected int id;
    protected String password;
    protected String nombre;
    protected String tipo_usuario;
    protected String correo;

    public Usuario(int id, String nombre,String correo, String password, String tipoUsuario) {
        this.id = id;
        this.password = password;
        this.nombre = nombre;
        this.tipo_usuario = tipoUsuario;
        this.correo = correo;
    }
    
    public void iniciarSesion(){
        
    }
    
    public void cerrarPerfil(){
        
    }
    
    public void verPerfil(){
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo_usuario() {
        return tipo_usuario;
    }

    public void setTipo_usuario(String tipoUsuario) {
        this.tipo_usuario = tipoUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    
}
