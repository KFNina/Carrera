package padres;

public class RecorridoFacil extends Recorrido  {
	protected double puntos;
	
	
	public RecorridoFacil(double distancia, double puntos) {
		super(distancia);
		this.puntos = puntajePorRecorrido();
	}
	
	public double tiempoEstimado() {
		return distancia/30;
	}
	
	public double puntajePorRecorrido() {
		return 1.00;
	}
	
	public double getPuntos() {
		return puntos;
	}
}
