package Ejercicios;

public class ProductoDigital extends Producto {
	private String enlaceDescarga;

    public ProductoDigital(String nombre, double precio, String enlaceDescarga) {
        super(nombre, precio);
        this.enlaceDescarga = enlaceDescarga;
    }

    @Override
    public void mostrarDescripcion() {
        // Aprovechamos la descripción básica del padre
        super.mostrarDescripcion();
        System.out.println("Tipo: Producto Digital");
        System.out.println("Enlace de entrega: " + enlaceDescarga);
    }

}
