package Sistema_Pago;

public class TarjetaCredito extends MetodoPago {
	private double limiteCredito;

	public TarjetaCredito(String titular, double saldo, double limite) {
		super(titular, saldo);

		this.limiteCredito = limite;

	}

	@Override
	public boolean reembolsar(double monto) {
		if (monto > 0) {

			saldoDisponible += monto;

			System.out.println("Reembolso aprobado");
			System.out.println("monto reembolzado: " + monto);
			System.out.println("Salto total restante: " + saldoDisponible);

			return true;

		} else {

			System.out.println("No se pudo reembolsar");

			return false;
		}

	}

	@Override
	public boolean procesarPago(double monto) {
		if (monto <= 0) {

			System.out.println("Transaccion invalida");

			return false;

		} else if (monto <= saldoDisponible + limiteCredito) {

			saldoDisponible -= monto;

			System.out.println("Pago aprobado");
			System.out.println("Monto: " + monto);
			System.out.println("Saldo restante: " + saldoDisponible);
			System.out.println();

			return true;

		} else {
			System.out.println("No tienes creditos");
			System.out.println();

			return false;
		}

	}

	public double getLimiteCredito() {
		return limiteCredito;
	}

}
