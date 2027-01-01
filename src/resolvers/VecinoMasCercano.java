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
		double mejor = Double.POSITIVE_INFINITY; //no tienes pq meter null q dara errores asi siempre es mejor
		int mejorVertice = -1;
		for (int j=n-1;j>=0;j--) {
			Double mejor1 = grafo.getDistancia(actual, j);
			if((!visitado2[j] && j != actual&& mejor1<mejor) ) {
				mejor=mejor1;
				mejorVertice = j;
			}
		}
		acu.ruta().add(mejorVertice);
		List<Integer> ruta_nueva = acu.ruta();
		Double peso = acu.peso()+mejor;
		RutaPeso rutaPeso_nueva = new RutaPeso(ruta_nueva,peso);
		actual=mejorVertice;
		visitado2[actual] = true;
		
		if (grafo.getNumNodos()!=ruta_nueva.size()) {
			return VecinoCercanoVerticeAUX(rutaPeso_nueva,grafo,actual,visitado2,n);
		}
		return rutaPeso_nueva;
	}
	
	
	public static RutaPeso VecinoCercanoVertice(Grafo grafo) {
		RutaPeso mejor=new RutaPeso(new LinkedList<>(),Double.POSITIVE_INFINITY);
		for (int i=0;i<grafo.getNumNodos();i++) {
			RutaPeso ruta = VecinoCercanoVertice(i,grafo);
			if (ruta.peso()<mejor.peso()) {
				mejor=ruta;
			}
		}
		return mejor;
	}
	public static int[] VecinoCercanoVerticeIMP(int vertice, Grafo grafo) {
		int n = grafo.getNumNodos();
		int[] ruta =new int[n];
		boolean[] visitado = new boolean[n];
		visitado[vertice]=true;
		ruta[0]=vertice;
		int actual=vertice;
		for(int i=0;i<n-1;i++) {
			double mejor = -1;
			int mejorVertice = -1;
			for (int j=0;j<n;j++) {
				double valorActual = grafo.getDistancia(actual, j);
				if((!visitado[j] && j != actual&& (valorActual<mejor||mejor==-1)) ) {
					mejor=valorActual;
					mejorVertice = j;
				}
			}
			actual=mejorVertice;
			visitado[mejorVertice]=true;
			ruta[i+1]=actual;
		}
		
		return ruta;
	}
}
