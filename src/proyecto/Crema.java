/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public class Crema extends Medicamento{

    private double mililitros;
    private String tipoBase;
    private String zonaAplicada;

    public Crema(double mililitros, String tipoBase, String zonaAplicada, String nombre, String categoria, String fechaVencimiento, String lote, double dosis, String contradicciones, String efectosSecundarios, int stock) {
        super(nombre, categoria, fechaVencimiento, lote, dosis, contradicciones, efectosSecundarios, stock);
        this.mililitros = mililitros;
        this.tipoBase = tipoBase;
        this.zonaAplicada = zonaAplicada;
    }
    
    @Override
    public void administrar(){
        
    }
      
}
