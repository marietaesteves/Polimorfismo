package Ejercicios;

public class Main {
    
    public static void main(String[] args) {
        
        // --- RESULTADOS EJERCICIO #1: Animal y Perro ---
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #1");
        
        // Referencia de tipo base (Animal) apuntando a subtipo (Perro)
        Animal miMascota = new Perro();
        
        System.out.println("Comportamiento de animal: ");
        miMascota.hacerSonido();
        
        // --- RESULTADOS EJERCICIO #2: Figura y Rectangulo ---
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #2");
        
        // Referencia de tipo Figura (base) apuntando a Rectangulo (subtipo)
        // Usamos los valores 5.10 y 10.5 que definiste
        Figura miFigura = new Rectangulo(5.10, 10.5);
        
        System.out.println("El área del rectángulo es: " + miFigura.area());
        System.out.println("===============================================");
        
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #3");
        // Ejercicio #3
        // Referencia de tipo Empleado (base) apuntando a Vendedor (subtipo)
        Empleado miEmpleado = new Vendedor("Juan Pérez", 1500.0);

        // Esto llamará al resumen que incluye la comisión
        miEmpleado.resumen();
        System.out.println("===============================================");
        
     // Ejercicio #4
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #4");

        // Referencia de tipo Cuenta (base) apuntando a CuentaAhorro (subtipo)
        Cuenta miCuenta = new CuentaDeAhorro(1000.0);

        // Al depositar 100, el polimorfismo hará que se ejecute la versión con interés
        miCuenta.depositar(100.0);
        miCuenta.mostrarSaldo(); 

        System.out.println("===============================================");
        
     // Ejercicio #5
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #5");

        // Referencia de tipo Transporte (base) apuntando a Avion (subtipo)
        Transporte miTransporte = new Avion();

        // El polimorfismo hará que se ejecute el mensaje de volar
        miTransporte.moverse();

        System.out.println("===============================================");
        
     // Ejercicio #6
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #6");

        // Referencia de tipo Persona (base) apuntando a Estudiante (subtipo)
        Persona alguien = new Estudiante("Marieta Esteves", "0905-24-11409", "Ingeniería en Sistemas");

        // El polimorfismo ejecutará la presentación completa del estudiante
        alguien.presentarse();

        System.out.println("===============================================");
        
     // Ejercicio #7
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #7");

        // Referencia de tipo Vehiculo (base) apuntando a Motocicleta (subtipo)
        Vehiculo miMoto = new Motocicleta();

        // El polimorfismo detecta que es una moto y ejecuta su rugido
        miMoto.encender();

        System.out.println("===============================================");
        
     // Ejercicio #8
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #8");

        // Referencia de tipo Producto (base) apuntando a ProductoDigital (subtipo)
        Producto miArticulo = new ProductoDigital("Curso Java OOP", 250.00, "www.umg.edu.gt/descargas");

        // El polimorfismo mostrará la descripción completa con el enlace
        miArticulo.mostrarDescripcion();

        System.out.println("===============================================");
        
     // Ejercicio #9
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #9");

        // Referencia de tipo Instrumento (base) apuntando a Guitarra (subtipo)
        Instrumento miInstrumento = new Guitarra();

        // El polimorfismo asegura que escuchemos la guitarra y no un sonido genérico
        miInstrumento.tocar();

        System.out.println("===============================================");
        
     // Ejercicio #10
        System.out.println("===============================================");
        System.out.println("RESULTADOS EJERCICIO #10");

        // Referencia de tipo Trabajador (base) apuntando a TrabajadorPorHora (subtipo)
        Trabajador miTrabajador = new TrabajadorPorHora(40, 50.0); // 40 horas a Q50 cada una

        // El polimorfismo llama al cálculo específico de la clase hija
        System.out.println("El pago total del trabajador es: Q." + miTrabajador.calcularPago());

        System.out.println("===============================================");
    
    
    
    }
}