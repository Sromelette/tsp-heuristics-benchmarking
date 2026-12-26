package modelo;


public class GrafoEcluideo {
    private final int numNodos;
    private final double[] x;
    private final double[] y;

    public GrafoEcluideo(int numNodos) {
        this.numNodos=numNodos;
        this.x=new double[numNodos];
        this.y=new double[numNodos];
    }

    public void changePunto(int nodo, double x, double y) {
    	this.x[nodo]=x;
    	this.y[nodo]=y;
    }
    public double getDistancia(int origen, int destino) {
    	if(origen==destino) {
    		return 0.0;
    	}
        double x1 = x[origen];
        double y1 = y[origen];
        double x2 = x[destino];
        double y2 = y[destino];
        
        return Math.hypot(x1-x2, y1-y2);
        
    }

    public int getNumNodos() {
        return numNodos;
    }
    
    	
}
    
