package modelo;

public class Grafo {
    private final int numNodos;
    private final double[][] matrizDistancias;

    public Grafo(int numNodos) {
        this.numNodos = numNodos;
        this.matrizDistancias = new double[numNodos][numNodos];
    }

    public void setDistancia(int origen, int destino, double peso) {
        this.matrizDistancias[origen][destino] = peso;
    }

    public double getDistancia(int origen, int destino) {
        return this.matrizDistancias[origen][destino];
    }

    public int getNumNodos() {
        return numNodos;
    }

    	
}
    
