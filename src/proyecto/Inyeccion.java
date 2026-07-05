/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public class Inyeccion extends Medicamento {
    
    private double miligramos;
    private String tipoAguja;
    private String viaAdministracion;

    public Inyeccion( double miligramos, String tipoAguja, String viaAdministracion, String nombre, String categoria, String fechaVencimiento, String lote, double dosis, String contradicciones, String efectosSecundarios, int stock) {
        super(nombre, categoria, fechaVencimiento, lote, dosis, contradicciones, efectosSecundarios, stock);
        this.miligramos = miligramos;
        this.tipoAguja = tipoAguja;
        this.viaAdministracion = viaAdministracion;
    }

    
    
    @Override
    public void administrar(){
        
    }
    
}
