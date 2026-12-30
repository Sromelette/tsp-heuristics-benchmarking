package resolvers;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import modelo.*;
import resolvers.*;
import java.util.Random;
public class Genetico {
	public static double calcularCosteV1(int[] ruta,Grafo grafo) {
		if (ruta == null || ruta.length < 2) {
	        return 0.0;
	    }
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
		
		double[] costePorRuta = new double[rutas.length+1];
		double media=0.0;
		for (int j=0; j<rutas.length;j++) {
			int[] ruta=rutas[j];
			costePorRuta[j]=costePorRuta[j]+grafo.getDistancia(ruta[ruta.length-1], ruta[0]);
			media+=grafo.getDistancia(ruta[ruta.length-1], ruta[0]);
			for (int i=1; i<ruta.length;i++) {
				int origen=ruta[i-1];
				int destino=ruta[i];
				costePorRuta[j]=costePorRuta[j]+grafo.getDistancia(origen, destino);
				media+=grafo.getDistancia(origen, destino);
			}
		}
		media=media/rutas.length;
		costePorRuta[rutas.length]=media;
		//el ultimo de coste por ruta lleva la media de todas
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
		
		return 0.0;
	}
	public static int[] GeneticoV1(int mutts,int generaciones, int tamañoini,Grafo grafo) {
		int n=grafo.getNumNodos();
		int[][] rutas=new int[tamañoini][n];
		int[][] poblacion = generarRandomRutas(rutas,grafo,tamañoini);
		for (int i=0;i<=generaciones;i++) {
			int[] padres=selecionarPadres(poblacion,grafo);
			
		}
		return null;
	}
	private static int[] selecionarPadres(int[][] poblacion, Grafo grafo) {
		double[] costes = calcularCosteCOMV1(poblacion, grafo);
		int primero = -1;
		int segundo = -1;
		double mejorCoste = Double.POSITIVE_INFINITY;
		double segundoCoste = Double.POSITIVE_INFINITY;

		for (int i = 0; i < costes.length; i++) {
		    double c = costes[i];
		    if (c < mejorCoste) {
		        segundoCoste = mejorCoste;
		        segundo = primero;
		        mejorCoste = c;
		        primero = i;
		    } else if (c < segundoCoste) {
		        segundoCoste = c;
		        segundo = i;
		    }
		}
		int k=20;
		int[] padres=new int[k];
		padres[0]=primero;
		padres[1]=segundo;
		//se han selecionadi los dos mejores padres y se guarda su posicion en la lista de posiciones de padres
		return null;
	}
	public static int[][] generarRandomRutas(int[][] rutas, Grafo grafo,int tamaño) {
		//se escoge un num random de la n y las poblaciones seran suceciones desde ese num ej:
		//num:2 ruta1=23451 ruta2:34512...
		Random rand = new Random();
		int original=rand.nextInt(0, grafo.getNumNodos());
		for (int j=0; j<rutas.length;j++) {
			int[] ruta=rutas[j]; //por cada ruta
			//rutas[cada ruta][tamaño de la ruta(n)]
			int siguiente = original;
			
			for (int i=0; i<ruta.length;i++) {
				ruta[i]=siguiente;
				siguiente+=1;
			}
			original+=1;
		}
		return rutas;
		
	}
	public static double getFactorial(int n) {
		double acu = 1;
		
		for (int i=1;i<=n;i++) {
			acu=acu*i;
		}
		return acu;
	}

}
