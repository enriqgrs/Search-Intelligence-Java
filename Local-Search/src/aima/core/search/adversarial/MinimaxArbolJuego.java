package aima.core.search.adversarial;

public class MinimaxArbolJuego {
    
    private int contadorNodos;

    public double getValorMinimax(ArboldeJuego<Double> arbol) {
        contadorNodos = 0; //Reiniciamos el contador cada vez
        return valorMax(arbol); //Empezamos por MAX
    }

    public void printStats(ArboldeJuego<Double> arbol) {
        arbol.printArbolExplorado();
        System.out.println("Nodos visitados:" + contadorNodos); 
    }

    private double valorMax(ArboldeJuego<Double> arbol) {
        arbol.setVisitado(); // Lo marcamos como visitado
        //Si es una hoja, devolvemos su valor
        if (arbol.esTerminal()) {
            arbol.setValor(arbol.getValor());
            return arbol.getValor();
        }
        double mejorValor = Double.NEGATIVE_INFINITY; 
        //recorremos los hijos
        for (ArboldeJuego<Double> hijo : arbol.getHijos()) {
            contadorNodos++; //Contamos el nodo que vamos a visitar
            mejorValor = Math.max(mejorValor, valorMin(hijo));
        }
        arbol.setValor(mejorValor); // Guardamos el valor calculado
        return mejorValor;
    }


    private double valorMin(ArboldeJuego<Double> arbol) {
        arbol.setVisitado(); //marcamos
        if (arbol.esTerminal()) {
            arbol.setValor(arbol.getValor());
            return arbol.getValor();
        }
        double mejorValor = Double.POSITIVE_INFINITY; 
        for (ArboldeJuego<Double> hijo : arbol.getHijos()) {
            contadorNodos++;
            mejorValor = Math.min(mejorValor, valorMax(hijo));
        }
        arbol.setValor(mejorValor);
        return mejorValor;
    }
}