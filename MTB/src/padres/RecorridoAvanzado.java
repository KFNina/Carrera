package padres;

public class RecorridoAvanzado extends Recorrido {
	protected int obstaculos;
	protected double puntos;
	
	
	public RecorridoAvanzado(double distancia, double puntos, int obstaculos) {
		super(distancia);
		this.puntos = puntajePorRecorrido();
		this.obstaculos = obstaculos;
	}
	
	public double tiempoEstimado() {
		return distancia/ 20 * obstaculos;
	}
	
	public double puntajePorRecorrido() {
		return distancia*0.5;
	}
	
	public double getPuntos() {
		return puntos;
	}

}
