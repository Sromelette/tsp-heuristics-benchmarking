package resolvers;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import modelo.*;
import resolvers.*;

public class Genetico {
	public static double calcularCosteV1(int[] ruta,Grafo grafo) {
		double coste=0.0;
		for (int i=1; i<=ruta.length;i++) {
			int origen=ruta[i-1];
			int destino=ruta[i];
			coste=coste+grafo.getDistancia(origen, destino);
		}
		//sumarle el ult para cerrar el ciclo
		coste=coste+grafo.getDistancia(ruta[ruta.length], ruta[0]);
		return coste;
	}
	public static boolean verificarRuta(int[] ruta,Grafo grafo) {
		boolean r=true;
		//tienen la misma longitud?
		int n=grafo.getNumNodos();
		if (n!=ruta.length) {
			return r=false;
		}
		//son todos distintos unos de otros?
		Set<Integer> nodos=new HashSet<>();
		for (int i=0; i<ruta.length;i++) {
			nodos.add(ruta[i]);
		}
		if(n!=ruta.length) {
			return r=false;
		}
		return r;
	}
}
