package resolvers;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import modelo.*;
import resolvers.*;

public class Genetico {
	public static double calcularCosteV1(int[] ruta,Grafo grafo) {
		double coste=0.0;
		for (int i=1; i<ruta.length;i++) {
			int origen=ruta[i-1];
			int destino=ruta[i];
			coste=coste+grafo.getDistancia(origen, destino);
		}
		//sumarle el ult para cerrar el ciclo
		coste=coste+grafo.getDistancia(ruta[ruta.length-1], ruta[0]);
		return coste;
	}
	public static double[] calcularCosteCOMV1(int[][] rutas,Grafo grafo) {
		double[] costePorRuta = new double[rutas.length];
		for (int j=0; j<rutas.length;j++) {
			int[] ruta=rutas[j];
			for (int i=0; i<ruta.length;i++) {
				int origen=ruta[i-1];
				int destino=ruta[i];
				costePorRuta[j]=costePorRuta[j]+grafo.getDistancia(origen, destino);
				costePorRuta[j]=costePorRuta[j]+grafo.getDistancia(ruta[ruta.length-1], ruta[0]);
			}
		}
		//sumarle el ult para cerrar el ciclo

		return costePorRuta;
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
	
	public static double fitnessV1(double coste) {
		
		return null;
	}
	public static int[] GeneticoV1(int mutts,int generaciones, int tamañoini,Grafo grafo) {
		int n=grafo.getNumNodos();
		
		
		return null;
	}
	public static double getFactorial(int n) {
		double acu = 1;
		
		for (int i=1;i<=n;i++) {
			acu=acu*i;
		}
		return acu;
	}

}
