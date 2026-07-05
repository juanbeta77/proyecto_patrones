/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public class Capsula extends Medicamento {

    private double miligramos;
    private String tipoCapsula;
    private String color;

    public Capsula(double miligramos, String tipoCapsula, String color, String nombre, String categoria, String fechaVencimiento, String lote, double dosis, String contradicciones, String efectosSecundarios, int stock) {
        super(nombre, categoria, fechaVencimiento, lote, dosis, contradicciones, efectosSecundarios, stock);
        this.miligramos = miligramos;
        this.tipoCapsula = tipoCapsula;
        this.color = color;
    }
    
    
    
    @Override
    public void administrar(){
        
    }
      
}
