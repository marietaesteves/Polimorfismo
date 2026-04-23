package Ejercicios;

public class Producto {
	private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarDescripcion() {
        System.out.println("Producto: " + nombre + " | Precio: Q." + precio);
    }

}
