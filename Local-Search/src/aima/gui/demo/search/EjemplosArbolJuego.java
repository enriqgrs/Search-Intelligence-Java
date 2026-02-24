package aima.gui.demo.search;

import aima.core.search.adversarial.AlfaBetaArbolJuego;
import aima.core.search.adversarial.ArboldeJuego;
import aima.core.search.adversarial.MinimaxArbolJuego;
import java.util.ArrayList;

public class EjemplosArbolJuego {
    public static void main(String[] args) {
        ArboldeJuego<Double> arbolMinimax = crearArbolDelGuion();
        MinimaxArbolJuego buscadorMinimax = new MinimaxArbolJuego();
        //Calculamos el valor
        double valor = buscadorMinimax.getValorMinimax(arbolMinimax);
        //Imprimimos el valor (como pide el guion, va primero)
        System.out.println("Valor con MINIMAX:" + valor);
        //Imprimimos el árbol y los nodos visitados
        buscadorMinimax.printStats(arbolMinimax);
        System.out.println("-------------------------------"); 

        ArboldeJuego<Double> arbolAlfaBeta = crearArbolDelGuion(); 
        AlfaBetaArbolJuego buscadorAlfaBeta = new AlfaBetaArbolJuego();
        double valorPoda = buscadorAlfaBeta.getValorAlfaBeta(arbolAlfaBeta);
        System.out.println("Valor con poda Alfa Beta:" + valorPoda);
        buscadorAlfaBeta.printStats(arbolAlfaBeta);
        System.out.println("-------------------------------");

        //Prueba 2
        ArboldeJuego<Double> arbol2 = crearArbolDePodaExtra();
        AlfaBetaArbolJuego buscadorPoda2 = new AlfaBetaArbolJuego();
        double valorPoda2 = buscadorPoda2.getValorAlfaBeta(arbol2);
        System.out.println("Valor con poda Alfa Beta:" + valorPoda2);
        buscadorPoda2.printStats(arbol2);
    }

    private static ArboldeJuego<Double> crearArbolDelGuion() {

        ArrayList<ArboldeJuego<Double>> hojasA = new ArrayList<>();
        hojasA.add(new ArboldeJuego<>(3.0, true));
        hojasA.add(new ArboldeJuego<>(12.0, true));
        hojasA.add(new ArboldeJuego<>(8.0, true));
        
        ArrayList<ArboldeJuego<Double>> hojasB = new ArrayList<>();
        hojasB.add(new ArboldeJuego<>(2.0, true));
        hojasB.add(new ArboldeJuego<>(4.0, true));
        hojasB.add(new ArboldeJuego<>(6.0, true));
        
        ArrayList<ArboldeJuego<Double>> hojasC = new ArrayList<>();
        hojasC.add(new ArboldeJuego<>(14.0, true));
        hojasC.add(new ArboldeJuego<>(5.0, true));
        hojasC.add(new ArboldeJuego<>(2.0, true));

        ArboldeJuego<Double> nodoMin1 = new ArboldeJuego<>(Double.POSITIVE_INFINITY, false, hojasA);
        ArboldeJuego<Double> nodoMin2 = new ArboldeJuego<>(Double.POSITIVE_INFINITY, false, hojasB);
        ArboldeJuego<Double> nodoMin3 = new ArboldeJuego<>(Double.POSITIVE_INFINITY, false, hojasC);

        ArrayList<ArboldeJuego<Double>> nodosIntermedios = new ArrayList<>();
        nodosIntermedios.add(nodoMin1);
        nodosIntermedios.add(nodoMin2);
        nodosIntermedios.add(nodoMin3);
        
        ArboldeJuego<Double> arbolRaiz = new ArboldeJuego<>(Double.NEGATIVE_INFINITY, true, nodosIntermedios);
        return arbolRaiz;
    }
    
    private static ArboldeJuego<Double> crearArbolDePodaExtra() {

        ArrayList<ArboldeJuego<Double>> hojas1 = new ArrayList<>();
        hojas1.add(new ArboldeJuego<>(10.0, true));
        hojas1.add(new ArboldeJuego<>(4.0, true));
        hojas1.add(new ArboldeJuego<>(8.0, true));
        
        ArrayList<ArboldeJuego<Double>> hojas2 = new ArrayList<>();
        hojas2.add(new ArboldeJuego<>(3.0, true));
        hojas2.add(new ArboldeJuego<>(5.0, true));// podado
        hojas2.add(new ArboldeJuego<>(9.0, true));// podado
        
        ArrayList<ArboldeJuego<Double>> hojas3 = new ArrayList<>();
        hojas3.add(new ArboldeJuego<>(2.0, true));
        hojas3.add(new ArboldeJuego<>(6.0, true));// podado
        hojas3.add(new ArboldeJuego<>(7.0, true));// podado

        ArboldeJuego<Double> subArbol1 = new ArboldeJuego<>(Double.POSITIVE_INFINITY, false, hojas1);
        ArboldeJuego<Double> subArbol2 = new ArboldeJuego<>(Double.POSITIVE_INFINITY, false, hojas2);
        ArboldeJuego<Double> subArbol3 = new ArboldeJuego<>(Double.POSITIVE_INFINITY, false, hojas3);

        ArrayList<ArboldeJuego<Double>> hijosRaiz = new ArrayList<>();
        hijosRaiz.add(subArbol1);
        hijosRaiz.add(subArbol2);
        hijosRaiz.add(subArbol3);
        
        ArboldeJuego<Double> arbolRaiz = new ArboldeJuego<>(Double.NEGATIVE_INFINITY, true, hijosRaiz);
        return arbolRaiz;
    }
}