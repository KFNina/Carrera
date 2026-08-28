package metodos;

import java.util.ArrayList;

import padres.Recorrido;

public class Mountainbike {
	ArrayList<Ciclista> losCiclista = new ArrayList<>();
	
	public void agregarCiclista(Ciclista p) {
		this.losCiclista.add(p);
	}
	
	public ArrayList<Ciclista> ciclistaMayorPuntaje(){
		ArrayList<Ciclista> mayorPuntaje = new ArrayList<>();
		for(Ciclista p:losCiclista) {
			if(p.puntosCiclista() > 30) {
				mayorPuntaje.add(p);
			}
		}
		return mayorPuntaje;
    }
	
	public Ciclista ciclistaConMayorTiempo() {
		ArrayList<Recorrido> lista = new ArrayList<>();
		Ciclista a = new Ciclista(0, lista);
		for(Ciclista p:losCiclista) {
			if(a.tiempoRecorrido() < p.tiempoRecorrido()) {
				a = p;
			}
		}
		return a;
	}
	
	public boolean terminaMenos2Horas() {
		for(Ciclista p:losCiclista) {
			if(p.recorridoMenos2Horas()) {
				return true;
			}
		}
		return false;
	}
	
}
