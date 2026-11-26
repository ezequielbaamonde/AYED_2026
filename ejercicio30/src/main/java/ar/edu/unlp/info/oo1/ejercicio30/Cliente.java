package ar.edu.unlp.info.oo1.ejercicio30;
import java.util.*;

public abstract class Cliente {
	private String nombre;
	private String direccion;
	private List<Envio> envios;
	
	protected Cliente (String nombre, String direccion) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.envios = new ArrayList<Envio>(); 
	}
	
	public void agregarEnvio(Envio e) {
		this.envios.add(e);
	}
	
	public List<Envio> getEnvios(){
		return new ArrayList<Envio>(this.envios);
	}
	
	protected abstract double calcularCostoTotalEnvios(DateLapse periodo);
}


