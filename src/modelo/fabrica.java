package modelo;
import modelo.Grafo;
import java.util.Random;
public class fabrica {
	private fabrica(){}
	
	
	public static Grafo generarGrafoRandomASI(Integer n,double min, double max, long seed ) {
		Grafo grafo = new Grafo(n);
		Random rand = new Random(seed);
		for (int i = 0; i < n; i++) {
			for (int j=0; j<n;j++) {
				if (i==j) {
					grafo.setDistancia(i, j, 0);
					grafo.setDistancia(j, i, 0);
				}
				else {
					double peso=rand.nextDouble(min, max);
					grafo.setDistancia(i, j, peso);
				}
			}
			
		}
		return grafo;
	}
	public static Grafo generarGrafoRandomSI(Integer n,double min, double max, long seed ) {
		Grafo grafo = new Grafo(n);
		Random rand = new Random(seed);
		for (int i = 0; i < n; i++) {
			for (int j=i+1; j<n;j++) {
					double peso=rand.nextDouble(min, max);
					grafo.setDistancia(i, j, peso);	
					grafo.setDistancia(j,i, peso);
			}
			
		}
		return grafo;
	}
	// public static Grafo generarGrafo2D()
}

