package resolvers;


import java.util.LinkedList;
import java.util.List;
import modelo.*;
import resolvers.*;
public class VecinoMasCercano {
	private VecinoMasCercano(){}
	public static RutaPeso VecinoCercanoVertice(Integer vertice,Grafo grafo) {
		int n = grafo.getNumNodos();
		boolean[] visitado= new boolean[n];
		int actual = vertice; 
		visitado[actual] = true;
		RutaPeso rutaPeso = new RutaPeso(new LinkedList<>(),0.0);
		rutaPeso.ruta().add(vertice);
		
		return VecinoCercanoVerticeAUX(rutaPeso,grafo,actual,visitado,n);
	}
	private static RutaPeso VecinoCercanoVerticeAUX(RutaPeso acu,
			Grafo grafo, int actual, boolean[] visitado2,int n) {
		Double mejor = null;
		Integer vertice = actual;
		for (int j=n-1;j>=0;j--) {
			Double mejor1 = grafo.getDistancia(actual, j);
			if(mejor==null||(!visitado2[j] && j != actual&& mejor1<mejor) ) {
				mejor=mejor1;
				vertice = j;
			}
		}
		acu.ruta().add(vertice);
		List<Integer> ruta_nueva = acu.ruta();
		Double peso = acu.peso()+mejor;
		RutaPeso rutaPeso_nueva = new RutaPeso(ruta_nueva,peso);
		actual=vertice;
		visitado2[actual] = true;
		
		if (grafo.getNumNodos()!=ruta_nueva.size()) {
			return VecinoCercanoVerticeAUX(rutaPeso_nueva,grafo,actual,visitado2,n);
		}
		return rutaPeso_nueva;
	}
}
