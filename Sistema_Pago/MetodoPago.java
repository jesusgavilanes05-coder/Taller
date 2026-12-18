package Sistema_Pago;

import java.util.Random;

public abstract class MetodoPago implements Reembolsable {

	private String titular;
	protected double saldoDisponible;
	protected final String idAuditoria;
	protected static int totalMetodosCreados;

	static {
		totalMetodosCreados = 0;

		System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
		System.out.println();
	}
	{
		totalMetodosCreados++;

		System.out.println("[TRAZABILIDAD] Instrumento: " + totalMetodosCreados);

	}

	public MetodoPago(String titular, double saldo) {
		this.titular = titular;
		this.saldoDisponible = saldo;
		this.idAuditoria = generarId();

		System.out.println("Identificador: " + idAuditoria);
		System.out.println();

	}

	public String generarId() {

		String caracter = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ0123456789";

		String idBase = "AUD-";

		Random rd = new Random();

		for (int i = 0; i < 8; i++) {

			int pos = rd.nextInt(caracter.length());

			idBase += caracter.charAt(pos);
		}

		return idBase;
	}

	public abstract boolean procesarPago(double monto);

	public boolean procesarPago(double monto, String moneda) {

		double tasa;

		if (moneda.equals("EUR")) {

			tasa = 1.10;

		} else if (moneda.equals("MXN")) {
			tasa = 0.055;

		} else {
			tasa = 1.0;
		}

		double montoUSD = monto * tasa;

		System.out.println(" CONVERSION DE MONEDA ");
		System.out.println("Monto: " + monto + " " + moneda);
		System.out.println("Tasa: " + tasa);
		System.out.println("monto final: " + montoUSD + "USD");

		return procesarPago(montoUSD);
	}

	public String getTitular() {
		return titular;
	}

	public double getSaldoDisponible() {
		return saldoDisponible;
	}

	public static int getTotalMetodosCreados() {
		return totalMetodosCreados;
	}

	@Override
	public boolean reembolsar(double monto) {
		// TODO Auto-generated method stub
		return false;
	}

	public void info() {
		System.out.println("");
		System.out.println("Titular: " + titular);
		System.out.println("Saldo: " + saldoDisponible);
		System.out.println("ID: " + idAuditoria);
		System.out.println();

	}

}
