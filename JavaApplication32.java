/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication32;
import java.util.HashMap;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class JavaApplication32 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        HashMap<String, String> productos = new HashMap<>();
        ArrayList<Integer> stockProductos = new ArrayList<>();

        agregarProducto(productos, stockProductos, "P001", "Laptop", 15);
        agregarProducto(productos, stockProductos, "P002", "Mouse", 50);
        agregarProducto(productos, stockProductos, "P003", "Teclado", 30);
        agregarProducto(productos, stockProductos, "P001", "Laptop", 20);

        mostrarProductos(productos, stockProductos);

        buscarProducto(productos, stockProductos, "P002");
        buscarProducto(productos, stockProductos, "P004");

        eliminarProducto(productos, stockProductos, "P003");
        mostrarProductos(productos, stockProductos);
    }

    private static void agregarProducto(HashMap<String, String> productos, ArrayList<Integer> stock, String id, String nombre, int cantidad) {
        if (!productos.containsKey(id)) {
            productos.put(id, nombre);
            stock.add(cantidad);
            System.out.println("Producto " + id + " - " + nombre + " agregado con stock: " + cantidad);
        } else {
            System.out.println("Error: El ID " + id + " ya está registrado. No se puede agregar duplicado.");
        }
    }

    private static void mostrarProductos(HashMap<String, String> productos, ArrayList<Integer> stock) {
        System.out.println("\n--- Catálogo de Productos y Stock ---");
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados en la tienda.");
        } else {
            int indice = 0;
            for (String id : productos.keySet()) {
                System.out.println("ID: " + id + " | Nombre: " + productos.get(id) + " | Stock: " + stock.get(indice));
                indice++;
            }
        }
    }

    private static void buscarProducto(HashMap<String, String> productos, ArrayList<Integer> stock, String id) {
        System.out.println("\nBuscando producto con ID: " + id);
        if (productos.containsKey(id)) {
            int indice = new ArrayList<>(productos.keySet()).indexOf(id);
            System.out.println("Encontrado - Nombre: " + productos.get(id) + " | Stock: " + stock.get(indice));
        } else {
            System.out.println("Producto no encontrado en el catálogo.");
        }
    }

    private static void eliminarProducto(HashMap<String, String> productos, ArrayList<Integer> stock, String id) {
        System.out.println("\nEliminando producto con ID: " + id);
        if (productos.containsKey(id)) {
            int indice = new ArrayList<>(productos.keySet()).indexOf(id);
            productos.remove(id);
            stock.remove(indice);
            System.out.println("Producto eliminado exitosamente.");
        } else {
            System.out.println("Error: Producto no encontrado, no se puede eliminar.");
        }
    }
}
