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
	private static double[] calcularCosteCOMV1(int[][] rutas,Grafo grafo) {
		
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
	
	private static double fitnessV1(double coste) {
		
		return 0.0;
	}
	public static int[] GeneticoV1(int mutts,int generaciones, int tamañoPoblacion,Grafo grafo) {
		int n=grafo.getNumNodos();
		int[][] rutas=new int[tamañoPoblacion][n];
		int[][] poblacion = generarRandomRutas(rutas,grafo,tamañoPoblacion);
		
		for (int i=0;i<=generaciones;i++) {
			int[] padres=seleccionarPadres(poblacion,grafo,tamañoPoblacion);
			System.out.println("Generacion:"+i+", mejor actual:"+calcularCosteV1(poblacion[padres[0]],grafo));
			//te da las referencias de los padres seleccionados para su repodruccion, se conservan los dos mejores para asegurar elitismo
			poblacion=reproduccion(poblacion,padres,tamañoPoblacion,n);
			
		}
		return null;
	}
	private static int[][] reproduccion(int[][] poblacion, int[] padres, int tamañoPoblacion,int n) {
		int[][] poblacionNueva = new int[tamañoPoblacion][n];
		poblacionNueva[0]=poblacion[padres[0]];
		poblacionNueva[1]=poblacion[padres[1]];
		//copiamos los dos mejores
		for (int i=2;i<tamañoPoblacion;i++) {
			Random rand = new Random();
			int[] rutaPadre1 = poblacion[rand.nextInt()];
			int[] rutaPadre2 = poblacion[rand.nextInt()];
			int[] ruta=reproducir(rutaPadre1,rutaPadre2);
			
		}
		return null;
	}
	private static int[] reproducir(int[] rutaPadre1, int[] rutaPadre2) {
		
		int n = rutaPadre1.length;
		boolean[] visitada = new boolean[n];
		int[] rutaHija = new int[n];
		rutaHija[0]=rutaPadre1[0];
		visitada[rutaHija[0]]=true;
		for (int i=0;i<n;i++) {
			
		}
		return null;
	}
	private static int[] seleccionarPadres(int[][] poblacion, Grafo grafo,int numPadres) {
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
		
		int[] padres=new int[numPadres];
		padres[0]=primero;
		padres[1]=segundo;
		//se han selecionadi los dos mejores padres y se guarda su posicion en la lista de posiciones de padres
		Random rand = new Random();
		for(int i=0;i<numPadres-2;i++) {
			padres[i+2]=seleccionarPadreTorneo(costes,3,rand);
		}
		
		return padres;
	}
	private static int seleccionarPadreTorneo(double[] costes, int k, Random rng) {
		int tamaño=costes.length;
		int mejorPadre = rng.nextInt(tamaño);
		for (int i=0;i<k;i++) {
			int idPadreNew = rng.nextInt(tamaño);
			double puntuacionPadreNew=costes[idPadreNew];
			double puntuacionPadreOld=costes[mejorPadre];
			if(puntuacionPadreNew>puntuacionPadreOld) {
				mejorPadre=idPadreNew;
			}
		}
		return mejorPadre;
		
		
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
	private static double getFactorial(int n) {
		double acu = 1;
		
		for (int i=1;i<=n;i++) {
			acu=acu*i;
		}
		return acu;
	}

}
