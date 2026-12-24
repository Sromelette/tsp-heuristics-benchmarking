package modelo;

import java.util.LinkedList;
import java.util.List;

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
    public String matrizDeAdyacencia(Grafo grafo) {
        int n = grafo.getNumNodos();
        StringBuilder sb = new StringBuilder();

        // Cabecera alineada
        sb.append("     ");
        for (int j = 0; j < n; j++) {
            sb.append(String.format("%7d ", j));
        }
        sb.append("\n");

        // Filas con pesos formateados a 2 decimales
        for (int i = 0; i < n; i++) {
            sb.append(String.format("%3d |", i));
            for (int j = 0; j < n; j++) {
                double peso = grafo.getDistancia(i, j);
                sb.append(String.format("%7.2f ", peso));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    	
}
    
