package Ejercicios;

public class CuentaDeAhorro extends Cuenta {

	public CuentaDeAhorro(double saldo) {
		super(saldo);
	}

	@Override
	public void depositar(double monto) {
		double interes = monto* 0.05;
		
		double montoFinal = monto + interes;
		
		super.depositar(montoFinal);
		
		System.out.println("¡Interés de ahorro aplicado! (5%): Q" + interes);
		
	}
	
	

}
