package Sistema_Pago;

public class TransferenciaBancaria extends MetodoPago {
	private static double COMISION_FIJA = 1.50;

	public TransferenciaBancaria(String titular, double saldo) {
		super(titular, saldo);
	}

	@Override
	public boolean procesarPago(double monto) {
		double total = monto + COMISION_FIJA;

		if (monto <= 0) {

			System.out.println("Monto no valido");

			return false;

		} else if (saldoDisponible >= total) {

			saldoDisponible -= total;

			System.out.println("Transferencia aprobada");
			System.out.println("Monto: " + monto);
			System.out.println("Comision: " + COMISION_FIJA);
			System.out.println("Total: " + total);
			System.out.println("Saldo restante: " + saldoDisponible);
			System.out.println();

			return true;

		} else {
			System.out.println("Saldo insuficiente");

			return false;
		}

	}

}
