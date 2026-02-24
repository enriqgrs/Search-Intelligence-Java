package aima.core.search.adversarial;

public class AlfaBetaArbolJuego {
    
    private int contadorNodos; 

    public double getValorAlfaBeta(ArboldeJuego<Double> arbol) {
        contadorNodos = 0; // Reiniciamos
        // Empezamos la búsqueda recursiva
        return buscarMax(arbol, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY); 
    }

    public void printStats(ArboldeJuego<Double> arbol) {
        arbol.printArbolExplorado();
        System.out.println("Nodos visitados:" + contadorNodos); 
    }

    private double buscarMax(ArboldeJuego<Double> nodo, double alfa, double beta) {
        nodo.setVisitado(); // Marcamos como visitado
        if (nodo.esTerminal()) {
            nodo.setValor(nodo.getValor());
            return nodo.getValor();
        }
        double valor = Double.NEGATIVE_INFINITY;
        for (ArboldeJuego<Double> sucesor : nodo.getHijos()) {
            contadorNodos++;
            valor = Math.max(valor, buscarMin(sucesor, alfa, beta));
            //Podamos
            if (valor >= beta) {
                nodo.setValor(valor);
                return valor; //Poda Beta
            }
            // y actualizamos alfa
            alfa = Math.max(alfa, valor);
        }
        nodo.setValor(valor);
        return valor;
    }

    private double buscarMin(ArboldeJuego<Double> nodo, double alfa, double beta) {
        nodo.setVisitado(); 
        if (nodo.esTerminal()) {
            nodo.setValor(nodo.getValor());
            return nodo.getValor();
        }
        double valor = Double.POSITIVE_INFINITY;
        for (ArboldeJuego<Double> sucesor : nodo.getHijos()) {
            contadorNodos++;
            valor = Math.min(valor, buscarMax(sucesor, alfa, beta));
            //Podamos
            if (valor <= alfa) {
                nodo.setValor(valor);
                return valor; // Poda de Alfa
            }
            beta = Math.min(beta, valor);
        }
        nodo.setValor(valor);
        return valor;
    }
}