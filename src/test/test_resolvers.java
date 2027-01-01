package test;

import resolvers.*;
import resolvers.RutaPeso;
import modelo.*;
public class test_resolvers {
	public static void main(String[] args) {
//		medir memoria
//		System.out.println("maxMemory MB = " + (Runtime.getRuntime().maxMemory() / (1024 * 1024)));

		
// 		medir tiempo
//		long start=System.nanoTime();
//    	
//    	long duration=(System.nanoTime()-start)/1000000;
//    	System.out.println(duration);
		
//    	Test1VecinoCercano();
//    	
//    	Test2VecinoCercano();
    	
//    	TestGeneticoFuncionesBascicas();
//    	TestGeneticoSesion1();
		TestGeneticoSesion3();
		TestVecinoYGen();
    }


	


	private static void Test1VecinoCercano() {
		Grafo grafo=fabrica.generarGrafoRandomSI(200, 100, 1001, 543);
		RutaPeso r=VecinoMasCercano.VecinoCercanoVertice(1,grafo );
		System.out.println(r.toString());
	}
	private static void Test2VecinoCercano() {
		Grafo grafo=fabrica.generarGrafoRandomSI(5000, 100, 1001, 543);
		long start=System.nanoTime();
		RutaPeso r=VecinoMasCercano.VecinoCercanoVertice(1,grafo );
    	long duration=(System.nanoTime()-start)/1000000;
    	System.out.println(duration);
    	
    	long start2=System.nanoTime();
		RutaPeso r2=VecinoMasCercano.VecinoCercanoVertice(grafo);
    	long duration2=(System.nanoTime()-start2)/1000000;
    	System.out.println(duration2);
	
	System.out.println(r.toString());
	System.out.println(r2.toString());
	}
	private static void TestGeneticoFuncionesBascicas() {
		Grafo grafo=fabrica.generarGrafoRandomSI(5, 100, 1001, 543);
		int[] ruta=new int[5];
		Double coste = Genetico.calcularCosteV1(ruta, grafo);
		System.out.println(coste.toString());
		
		Double resta=(double) (50*50*50);
		
		System.out.println(resta.toString());
		
		
	}
	private static void TestGeneticoSesion1(){
		
		Grafo grafo=fabrica.generarGrafoRandomSI(50, 100, 1001, 543);
		int n=grafo.getNumNodos();
		int tamañoini=1000;
		int[][] rutas=new int[tamañoini][n];
//		rutas=Genetico.generarRandomRutas(rutas,grafo,tamañoini);
		System.out.println(formatearMatriz(rutas,tamañoini,n));
	}
	//siguiente funcion generada enteramente con ia
	public static String formatearMatriz(int[][] matriz, int maxFilas, int maxCols) {
	    if (matriz == null) return "null";

	    StringBuilder sb = new StringBuilder();
	    int filas = Math.min(matriz.length, maxFilas);

	    for (int i = 0; i < filas; i++) {
	        int[] fila = matriz[i];
	        sb.append(String.format("fila %2d: ", i));
	        if (fila == null) {
	            sb.append("null\n");
	            continue;
	        }
	        int cols = Math.min(fila.length, maxCols);
	        sb.append('[');
	        for (int j = 0; j < cols; j++) {
	            if (j > 0) sb.append(", ");
	            sb.append(fila[j]);
	        }
	        if (fila.length > maxCols) sb.append(", ...");
	        sb.append("]\n");
	    }
	    if (matriz.length > maxFilas) {
	        sb.append("... (").append(matriz.length - maxFilas).append(" filas más)\n");
	    }
	    return sb.toString();
	}
	
	
	
	private static void TestGeneticoSesion3() {
		int[] a = {0, 1, 2, 4, 3, 5};
		int[] b = {0, 1, 4, 2, 3, 5};
		int[] ruta = Genetico.reproducir(a, b);
		for(int i=0;i<ruta.length;i++) {
			System.out.println(ruta[i]);
		}
		Grafo grafo=fabrica.generarGrafoRandomSI(1500, 100, 1001, 543);
		long start=System.nanoTime();
		Genetico.GeneticoV1(0.25, 10, 1000, grafo);
		long duration=(System.nanoTime()-start)/1000000;
		System.out.println(duration+"Genetico");
		long start2=System.nanoTime();
		RutaPeso r=VecinoMasCercano.VecinoCercanoVertice(1,grafo );
    	long duration2=(System.nanoTime()-start2)/1000000;
    	System.out.println(duration2+"Vecino"+"y el peso:"+r.peso());
	}
	private static void TestVecinoYGen() {
		Grafo grafo=fabrica.generarGrafoRandomSI(10, 100, 1001, 543);
		RutaPeso prueba = VecinoMasCercano.VecinoCercanoVertice(1, grafo);
		System.out.println(prueba.toString());
		int[] ruta = VecinoMasCercano.VecinoCercanoVerticeIMP(1, grafo);
		int[][] matriz = new int[1][ruta.length];
		System.out.println(formatearMatriz(matriz,2,2));
	}
}
