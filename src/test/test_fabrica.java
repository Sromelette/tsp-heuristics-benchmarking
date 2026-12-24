package test;
import java.util.LinkedList;
import java.util.List;

import modelo.*;
import modelo.fabrica;
public class test_fabrica {
	public static void main(String[] args) {
    	Test1();

    }
	public static void Test1() {
	Grafo grafo=fabrica.generarGrafoRandomSI(10, 100, 1001, 543);
	System.out.println(grafo.matrizDeAdyacencia(grafo));
	
	}
	
}
