package Sistema_Pago;

public interface Reembolsable {
	boolean reembolsar(double monto);

	default void mostrarPoliticaReembolso() {
		System.out.println("Politica de reembolso: 30 dias calendario para admisiones de devolución.");
	}

}
