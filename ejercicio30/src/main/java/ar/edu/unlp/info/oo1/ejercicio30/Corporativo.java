package ar.edu.unlp.info.oo1.ejercicio30;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Corporativo extends Cliente{
	private String CUIT;
	
	public Corporativo(String nombre, String direccion, String CUIT) {
		super(nombre, direccion);
		this.CUIT = CUIT;
	}

	public double calcularCostoTotalEnvios(DateLapse periodo) {
		List<Envio> EnviosFiltrados = new ArrayList<>(this.getEnvios().
				stream().filter(e -> !e.getFecha().isBefore(periodo.getFrom()) //Incluyendo extremos - fecha No es anterior y fecha no es posterior
				          && !e.getFecha().isAfter(periodo.getTo())).
				collect(Collectors.toList()));
		return EnviosFiltrados.stream().mapToDouble(e1 -> e1.calcularCostoEnvio()).sum();
	}
}
