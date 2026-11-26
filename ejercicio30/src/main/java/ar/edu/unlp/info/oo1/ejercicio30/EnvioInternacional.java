package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

/*
 * Los envíos internacionales tienen un costo que depende del país destino y del peso del paquete.
 * Por ahora, utilice $5000 para cualquier destino y $10 por gramo de peso para envíos de hasta 1 kg
 * y $12 para envíos de más de 1 kg. Además si tiene entrega rápida debe cobrarse un adicional de 800$
*/
public class EnvioInternacional extends Envio{
	private boolean entregaRapida;

	public EnvioInternacional(LocalDate fecha, String origen, String destino, double pesoPorGramos,
			boolean entregaRapida) {
		super(fecha, origen, destino, pesoPorGramos);
		this.entregaRapida = entregaRapida;
	}

	
	public double calcularCostoEnvio() {
		//Si es mayor a 1KG
		if(this.getPesoPorGramos() > 1000){
			//Si tiene entregaRapida +800
			if (entregaRapida) {
				return (5800 + (this.getPesoPorGramos()*12));
			}
			//si no tiene entregaRapida
			return (5000 + (this.getPesoPorGramos()*12));
		//Si no es mayor a 1 KG y tiene entrega rapida + 800
		}else if (entregaRapida) {
				return (5800 + (this.getPesoPorGramos()*10));
		}
		//Si no es mayor a 1KG y no tiene entrega rapida
		return (5000 + (this.getPesoPorGramos()*10));
	}
}
