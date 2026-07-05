/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public class Pasta extends Medicamento {

    private double miligramos;
    private String sabor;
    private String presentacion;

    public Pasta(double miligramos, String sabor, String presentacion, String nombre, String categoria, String fechaVencimiento, String lote, double dosis, String contradicciones, String efectosSecundarios, int stock) {
        super(nombre, categoria, fechaVencimiento, lote, dosis, contradicciones, efectosSecundarios, stock);
        this.miligramos = miligramos;
        this.sabor = sabor;
        this.presentacion = presentacion;
    }
    
    
    
    @Override
    public void administrar(){
        
    }
      
}
