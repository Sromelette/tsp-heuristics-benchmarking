package test;
import java.util.LinkedList;

import java.util.List;
import resolvers.*;
import modelo.*;
public class test_resolvers {
	public static void main(String[] args) {
    	Test1();

    }
	public static void Test1() {
		Grafo grafo=fabrica.generarGrafoRandomSI(10, 100, 1001, 543);
	RutaPeso r=VecinoMasCercano.VecinoCercanoVertice(1,grafo );
	System.out.println(r.toString());
	
	}
	
}
