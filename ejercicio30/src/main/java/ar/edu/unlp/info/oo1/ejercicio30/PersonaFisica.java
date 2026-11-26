package ar.edu.unlp.info.oo1.ejercicio30;

import java.util.*;
import java.util.stream.Collectors;

public class PersonaFisica extends Cliente{
	private String DNI;

	public PersonaFisica(String nombre, String direccion, String DNI) {
		super(nombre, direccion);
		this.DNI = DNI;
	}
	
	public double calcularCostoTotalEnvios(DateLapse periodo) {
		List<Envio> EnviosFiltrados = new ArrayList<>(this.getEnvios().
				stream().filter(e -> !e.getFecha().isBefore(periodo.getFrom()) //Incluyendo extremos - fecha No es anterior y fecha no es posterior
				          && !e.getFecha().isAfter(periodo.getTo())).
				collect(Collectors.toList()));
		int suma = (int) EnviosFiltrados.stream().mapToDouble(e1 -> e1.calcularCostoEnvio()).sum();
		return suma - ((suma*10)/100); //Le restamos el 10%
	}
}
