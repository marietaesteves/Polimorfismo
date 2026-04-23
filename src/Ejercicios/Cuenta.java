package Ejercicios;

public class Cuenta {
	private double saldo;

	public Cuenta(double saldo) {
		super();
		this.saldo = saldo;
	}
	
	public void depositar(double monto) {
		this.saldo = this.saldo + monto;
		System.out.println("Depósito realizado.");
		
	}
	
	public void mostrarSaldo() {
		System.out.println("Saldo Actual: Q." + saldo);
	}

}
