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
		
		double[] costePorRuta = new double[rutas.length];

		for (int j=0; j<rutas.length;j++) {
			int[] ruta=rutas[j];
			costePorRuta[j]=costePorRuta[j]+grafo.getDistancia(ruta[ruta.length-1], ruta[0]);

			for (int i=1; i<ruta.length;i++) {
				int origen=ruta[i-1];
				int destino=ruta[i];
				costePorRuta[j]=costePorRuta[j]+grafo.getDistancia(origen, destino);

			}
		}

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
	public static int[] GeneticoV1(double mutts,int generaciones, int tamañoPoblacion,Grafo grafo) {
		int n=grafo.getNumNodos();
		int[][] poblacion=new int[tamañoPoblacion][n];
//		int[][] 
//		poblacion = generarRandomRutas(rutas,grafo);
		 Random rand = new Random();
		 generarPoblacionAleatoria(poblacion,grafo,rand);
		
		for (int i=0;i<=generaciones;i++) {
			poblacion=mutar(poblacion,mutts,rand,1);
			int[] padres=seleccionarPadres(poblacion,grafo,tamañoPoblacion);
			
			
			double[] sumas = calcularCosteCOMV1(poblacion,grafo);
			double media = 0.0;
			for (int j=0; j<sumas.length;j++) {
				media+=sumas[j];
			}
			System.out.println("Generacion:"+i+", mejor actual:"+calcularCosteV1(poblacion[padres[0]],grafo)+", y la media:"+(media/sumas.length));
//			te da las referencias de los padres seleccionados para su repodruccion, se conservan los dos mejores para asegurar elitismo
			double[] costes = calcularCosteCOMV1(poblacion, grafo);
			if (i == 0 || i == 4 || i == 8 || i == 12 || i % 25 == 0) {
			    logDiversidad(i, costes);
			}
			
			poblacion=reproduccion(poblacion,padres,tamañoPoblacion,n);
			
			
		}
		return poblacion[0];
	}
	private static int[][] mutar(int[][] poblacion,double mutts, Random rand,int numSwaps) {
		int numMutaciones = (int) (poblacion.length * mutts);
		
		for(int i=0;i<numMutaciones;i++) {
			int[] mutado = poblacion[rand.nextInt(poblacion.length-1)];
			
			for(int j=0;j<numSwaps;j++) {
				int posicion1 = rand.nextInt(mutado.length-1);
				int posicion2 = rand.nextInt(mutado.length-1);
				int vertice1 = mutado[posicion1];
				int vertice2 = mutado[posicion2];
				int tmp=mutado[posicion1];
				mutado[posicion1]=vertice2;
				mutado[posicion2]=vertice1;
				
			}
		}
		return poblacion;
	}
//	private static int[][] mutar(int[][] poblacion, double mutts, Random rand, int swapsPorIndividuo) {
//	    if (poblacion.length == 0 || mutts <= 0.0) return poblacion;
//
//	    int numMutaciones = (int) Math.round(poblacion.length * mutts);
//	    numMutaciones = Math.min(numMutaciones, poblacion.length);
//
//	    for (int i = 0; i < numMutaciones; i++) {
//	        int idx = rand.nextInt(poblacion.length);
//	        int[] ruta = poblacion[idx];
//	        int n = ruta.length;
//	        if (n < 2) continue;
//
//	        for (int j = 0; j < swapsPorIndividuo; j++) {
//	            int p1 = rand.nextInt(n);
//	            int p2 = rand.nextInt(n);
//	            if (p1 == p2) continue;
//
//	            int tmp = ruta[p1];
//	            ruta[p1] = ruta[p2];
//	            ruta[p2] = tmp;
//	        }
//	    }
//	    return poblacion;
//	}
	private static int[][] reproduccion(int[][] poblacion, int[] padres, int tamañoPoblacion,int n) {
		int[][] poblacionNueva = new int[tamañoPoblacion][n];
		int espacioElite=(int)tamañoPoblacion/30;
		poblacionNueva[0]=poblacion[padres[0]];
		poblacionNueva[1]=poblacion[padres[1]];
		//copiamos los dos mejores
		Random rand = new Random();
		for (int i=2;i<tamañoPoblacion-espacioElite;i++) {
			
			int[] rutaPadre1 = poblacion[padres[rand.nextInt(poblacion.length-1)]];
			int[] rutaPadre2 = poblacion[padres[rand.nextInt(poblacion.length-1)]];

			int[] ruta=reproducir(rutaPadre1,rutaPadre2);
			poblacionNueva[i]=ruta;
			//metemos la ruta resultante del emparejamiento
		}
		for (int j=tamañoPoblacion-espacioElite;j<tamañoPoblacion;j++) {
			int[] rutaPadre1=poblacionNueva[0];
			int[] rutaPadre2 = poblacion[padres[rand.nextInt(poblacion.length-1)]];
			int[] ruta=reproducir(rutaPadre1,rutaPadre2);
			poblacionNueva[j]=ruta;
		}
		for (int j=tamañoPoblacion-espacioElite;j<tamañoPoblacion;j++) {
			int[] rutaPadre1=poblacionNueva[1];
			int[] rutaPadre2 = poblacion[padres[rand.nextInt(poblacion.length-1)]];
			int[] ruta=reproducir(rutaPadre1,rutaPadre2);
			poblacionNueva[j]=ruta;
		}
		return poblacionNueva;
	}
	
	public static int[] reproducir(int[] rutaPadre1, int[] rutaPadre2) {
		
		int n = rutaPadre1.length;
		boolean[] visitado = new boolean[n];
		int[] rutaHija = new int[n];
		rutaHija[0]=rutaPadre1[0];
		visitado[rutaHija[0]]=true;
		int[] anexos = new int[4];
		for (int i=0;i<n-1;i++) {
			int buscado = rutaHija[i];
			int posicion1 = -1;
			int posicion2=-1;
			
			for (int j=0;j<n;j++) {
				if(rutaPadre1[j]==buscado) {
					posicion1 = j;
					
				}
				if(rutaPadre2[j]==buscado) {
					posicion2 = j;
					
				}
				if(posicion1>=0 &&posicion2>=0) {
					break;
				}
			}
			if (posicion1 < 0 || posicion2 < 0) {
			    throw new IllegalArgumentException(
			        "Nodo " + buscado + " no encontrado (pos1=" + posicion1 + ", pos2=" + posicion2 + ")"
			    );
			}
			if (posicion1==0) {
				 anexos[0]= rutaPadre1[1];
				 anexos[1]= rutaPadre1[n-1];
				 
			}
			else if(posicion1==n-1) {
				 anexos[0]= rutaPadre1[n-2];
				 anexos[1]= rutaPadre1[0];
			}
			else {
				anexos[0]= rutaPadre1[posicion1-1];
				anexos[1]= rutaPadre1[posicion1+1];
			}
			if (posicion2==0) {
				 anexos[2]= rutaPadre2[1];
				 anexos[3]= rutaPadre2[n-1];
				 
			}
			else if(posicion2==n-1) {
				 anexos[2]= rutaPadre2[n-2];
				 anexos[3]= rutaPadre2[0];
			}
			else {
				anexos[2]= rutaPadre2[posicion2-1];
				anexos[3]= rutaPadre2[posicion2+1];
			}
			
			
			boolean encontrado = false;
			for (int anexo = 0; anexo < 4; anexo++) {
			    int anexoActual = anexos[anexo];
			    if (!visitado[anexoActual]) {
			        rutaHija[i + 1] = anexoActual;
			        visitado[anexoActual] = true;
			        encontrado = true;
			        break;
			    }
			}

			if (!encontrado) {
			    for (int candidato = 0; candidato < n; candidato++) {
			        if (!visitado[candidato]) {
			            rutaHija[i + 1] = candidato;
			            visitado[candidato] = true;
			            break;
			        }
			    }
			}
			
		}
		return rutaHija;
	}
//	public static int[] reproducir2(int[] rutaPadre1, int[] rutaPadre2) {
//		int n = rutaPadre1.length;
//		int[] rutaHija = new int[n];
//		for (int i=0, j=1, z=2; z<n;i++,j++,z++) {
//			
//		}
//	}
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
		for(int i=2;i<numPadres;i++) {
			padres[i]=seleccionarPadreTorneo(costes,3,rand);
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
			if(puntuacionPadreNew<puntuacionPadreOld) {
				mejorPadre=idPadreNew;
			}
		}
		return mejorPadre;
		
		
	}
	

	
	
	public static int[][] generarRandomRutas(int[][] rutas, Grafo grafo) {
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
			if (original>grafo.getNumNodos()-1) {
				original=0;
			}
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
	public static void generarPoblacionAleatoria(int[][] rutas, Grafo grafo, Random rng) {
	    if (rutas == null || grafo == null || rng == null) {
	        throw new IllegalArgumentException("Argumentos nulos no permitidos");
	    }
	    
	    int n = grafo.getNumNodos();
	    int reservaVecinoCercano = (int) (n/4)*(rutas.length/4/100);
	    if (n <= 0) return;

	    for (int j = 0; j < rutas.length-reservaVecinoCercano; j++) {
	        int[] ruta = rutas[j];
	        if (ruta == null || ruta.length != n) {
	            throw new IllegalArgumentException("Fila " + j + " con longitud inválida");
	        }

	        // 1. Identidad 0..n-1
	        for (int i = 0; i < n; i++) {
	            ruta[i] = i;
	        }

	        // 2. Fisher-Yates shuffle in-place
	        for (int i = n - 1; i > 0; i--) {
	            int k = rng.nextInt(i + 1);
	            int tmp = ruta[i];
	            ruta[i] = ruta[k];
	            ruta[k] = tmp;
	        }
	    }
	    for (int j=0;j<reservaVecinoCercano;j++) {
	    rutas[j+rutas.length-reservaVecinoCercano]=VecinoMasCercano.VecinoCercanoVerticeIMP(j, grafo);
	    }
	    
	}
	//funcion logDiversidad entera con ia
	private static void logDiversidad(int gen, double[] costes) {
	    double min = Double.POSITIVE_INFINITY;
	    double max = Double.NEGATIVE_INFINITY;
	    double suma = 0.0;
	    Set<Long> costesUnicos = new HashSet<>();

	    for (double c : costes) {
	        if (c < min) min = c;
	        if (c > max) max = c;
	        suma += c;
	        // Redondeo a 6 decimales para evitar ruido de coma flotante (ej. 4777.5015858 vs .5015859)
	        costesUnicos.add(Math.round(c * 1_000_000.0));
	    }

	    int distintosDelMejor = 0;
	    double umbral = min * 1.001; // 0.1% peor que el élite
	    for (double c : costes) {
	        if (c > umbral) {
	            distintosDelMejor++;
	        }
	    }

	    double media = suma / costes.length;
	    System.out.printf(
	        "Gen %3d | min=%.2f | media=%.2f | max=%.2f | unicos=%d/%d | >0.1%% del mejor=%d%n",
	        gen, min, media, max, costesUnicos.size(), costes.length, distintosDelMejor
	    );
	}
}
