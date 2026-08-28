package padres;

public abstract class Recorrido {
	protected double distancia;
	
	public Recorrido(double distancia) {
		this.distancia = distancia; 
	}
	
	public abstract double tiempoEstimado(); 
	
	public abstract double puntajePorRecorrido();

	public abstract double getPuntos();
	
	public double getDistancia() {
		return distancia;
	}
}
