package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioLocal extends Envio{
	private boolean entregaRapida;
	
	public EnvioLocal(LocalDate fecha, String origen, String destino, double pesoPorGramos, boolean entregaRapida) {
		super(fecha, origen, destino, pesoPorGramos);
		this.entregaRapida = entregaRapida;
	}
	
	public double calcularCostoEnvio() {
		if (entregaRapida) {
			return 1500;
		}
		return 1000;
	}
}
