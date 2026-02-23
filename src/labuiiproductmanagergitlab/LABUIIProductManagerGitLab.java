/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labuiiproductmanagergitlab;

/**
 *
 * @author Emiro
 */
public class LABUIIProductManagerGitLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Producto producto = new Producto("Monitor",3500);
        producto.mostrarInformacion();
        double nuevoPrecio = producto.calcularDescuento(15);
        System.out.println("Precio con 15% descuento: $" + nuevoPrecio);
    }
    
    
}
