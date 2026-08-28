package padres;

public class RecorridoIntermedio extends Recorrido {
	protected double indice;
	protected double puntos;
	protected boolean pendienteAscDes;
	
	
	public RecorridoIntermedio(double distancia, double puntos, int indice, boolean pendienteAscDes) {
		super(distancia);
		this.indice = pendiente();
		this.puntos = puntajePorRecorrido();
	}
	
	public double pendiente(){
		if(pendienteAscDes == true) {
			return 1.5;
		}
		else {
			return 0.5;
		}
	}
	
	public double tiempoEstimado() {
		return distancia/25 * indice;
	}
	
	public double puntajePorRecorrido() {
		return 1 + indice;
	}
	
	public double getPuntos() {
		return puntos;
	}
}
