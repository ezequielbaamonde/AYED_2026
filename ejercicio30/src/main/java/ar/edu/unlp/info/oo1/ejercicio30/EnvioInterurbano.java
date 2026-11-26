package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioInterurbano extends Envio{
	private double distanciaEnKM;

	public EnvioInterurbano(LocalDate fecha, String origen, String destino, double pesoPorGramos, double distanciaEnKM) {
		super(fecha, origen, destino, pesoPorGramos);
		this.distanciaEnKM = distanciaEnKM;
	}
	
	public double calcularCostoEnvio() {
		if (this.distanciaEnKM < 100) {
			return 20 * this.getPesoPorGramos();
		}else if(this.distanciaEnKM >= 100 && this.distanciaEnKM <= 500) {
			return 25 * this.getPesoPorGramos();
		}else { //mayor a 500
			return 30 * this.getPesoPorGramos();
		}
	}
}
