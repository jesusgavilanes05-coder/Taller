package Sistema_Pago;

public class App_Pago {

	public static void main(String[] args) {

		MetodoPago tarjeta = new TarjetaCredito("Carlos", 1500, 750);

		MetodoPago transferencia = new TransferenciaBancaria("Joaquin", 7000);

		MetodoPago[] pg = new MetodoPago[2];

		pg[0] = tarjeta;
		pg[1] = transferencia;

		System.out.println("--- SISTEMA DE PAGOS ---");
		System.out.println();

		for (int i = 0; i < pg.length; i++) {

			pg[i].procesarPago(1530);
		}
		System.out.println("=== TARJETA ===");
		System.out.println("--- PAGOS EN USD ---");
		tarjeta.procesarPago(450);
		System.out.println();

		System.out.println("--- PAGO EN EUROS ---");
		tarjeta.procesarPago(250, "EUR");
		System.out.println();

		System.out.println("--- PAGO EN PESOS MEXICANOS ---");
		tarjeta.procesarPago(745, "MXM");
		System.out.println();

		System.out.println("---- REEMBOLSO ----");

		tarjeta.reembolsar(70);
		tarjeta.mostrarPoliticaReembolso();
		System.out.println();

		System.out.println("=== TRANSFERENCIA ===");

		System.out.println("--- PAGOS EN USD ---");
		transferencia.procesarPago(430);
		System.out.println();

		System.out.println("--- PAGOS EN EURO ---");
		transferencia.procesarPago(4156, "EUR");
		System.out.println();

		System.out.println("--- PAGOS EN PESOS MEXICANOS ---");
		transferencia.procesarPago(710, "MXM");
		System.out.println();

		transferencia.mostrarPoliticaReembolso();
		System.out.println();

		System.out.println("--- Mostrar informacion general ---");
		for (int i = 0; i < pg.length; i++) {
			pg[i].info();
		}
		System.out.println("Total metodos: " + MetodoPago.totalMetodosCreados);

	}

}
