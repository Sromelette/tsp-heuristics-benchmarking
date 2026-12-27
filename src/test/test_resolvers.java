package test;

import resolvers.*;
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
    	
    	TestGeneticoFuncionesBascicas();
    	

    }


	


	private static void Test1VecinoCercano() {
		Grafo grafo=fabrica.generarGrafoRandomSI(200, 100, 1001, 543);
		RutaPeso r=VecinoMasCercano.VecinoCercanoVertice(1,grafo );
		System.out.println(r.toString());
	}
	public static void Test2VecinoCercano() {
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
		Double factorial=Genetico.getFactorial(50);
		Double resta=(double) (50*50*50);
		System.out.println(factorial.toString());
		System.out.println(resta.toString());
		
		
	}
}
