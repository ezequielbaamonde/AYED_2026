package ar.edu.unlp.info.oo1.ejercicio30;
import java.time.LocalDate;
public abstract class Envio {
	private LocalDate fecha;
	private String origen;
	private String destino;
	private double pesoPorGramos;
	
	public Envio(LocalDate fecha, String origen, String destino, double pesoPorGramos) {
		this.fecha = fecha;
		this.origen = origen;
		this.destino = destino;
		this.pesoPorGramos = pesoPorGramos;
	}
	
	public abstract double calcularCostoEnvio();
	
	public double getPesoPorGramos() {
		return this.pesoPorGramos;
	}
	
	public LocalDate getFecha() {
		return this.fecha;
	}
}
