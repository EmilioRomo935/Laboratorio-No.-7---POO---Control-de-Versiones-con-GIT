/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labuiiproductmanagergitlab;

/**
 *
 * @author Emiro
 */
public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;

        if (precio < 0) {
            this.precio = 0;
            System.out.println("Precio invalido. Se asigna 0.");
        } else {
            this.precio = precio;
        }
    }

    public void mostrarInformacion() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
    }
}