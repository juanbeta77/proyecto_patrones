/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author UTP
 */
public abstract class  Medicamento {
    
    protected String nombre;
    protected String lote;
    protected String fechaVencimiento;
    protected double dosis;
    protected String categoria;
    protected String contradicciones;
    protected String efectosSecundarios;
    protected int stock;

    public Medicamento(String nombre, String categoria, String fechaVencimiento, String lote, double dosis, String contradicciones, String efectosSecundarios, int stock) {
        this.nombre = nombre;
        this.lote = lote;
        this.fechaVencimiento = fechaVencimiento;
        this.dosis = dosis;
        this.categoria = categoria;
        this.contradicciones = contradicciones;
        this.efectosSecundarios = efectosSecundarios;
        this.stock = stock;
    }
    
    
    
    public abstract void administrar();
    
    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre + "\nCategoria: " + categoria);
        System.out.println("Fecha de vencimiento: " + fechaVencimiento + "\nLote: " + lote);
        System.out.println("Dosis: " + dosis + "\nContradicciones: " + contradicciones);
        System.out.println("Efectos Secundarios: " + efectosSecundarios);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public double getDosis() {
        return dosis;
    }

    public void setDosis(double dosis) {
        this.dosis = dosis;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getContradicciones() {
        return contradicciones;
    }

    public void setContradicciones(String contradicciones) {
        this.contradicciones = contradicciones;
    }

    public String getEfectosSecundarios() {
        return efectosSecundarios;
    }

    public void setEfectosSecundarios(String efectosSecundarios) {
        this.efectosSecundarios = efectosSecundarios;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    

}
