/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bestcoffe;


public class persona {
    private String id_producto;
    private String nombre;
    private String sabor;
    private double precio;
    private int stock; 

    public persona(String id_prodcuto, String nombre, String sabor, double precio, int stock) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.sabor = sabor;
        this.precio = precio;
        this.stock = stock;
    }

    public String getId_producto() {
        return id_producto;
    }

    public void setId_prodcuto(String id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public double getprecio() {
        return precio;
    }

    public void setprecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    
    
    
    
}
