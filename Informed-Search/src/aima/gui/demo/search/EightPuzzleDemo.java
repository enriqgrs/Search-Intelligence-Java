package aima.gui.demo.search;

import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import aima.core.agent.Action;
import aima.core.environment.eightpuzzle.EightPuzzleBoard;
import aima.core.environment.eightpuzzle.EightPuzzleFunctionFactory;
import aima.core.environment.eightpuzzle.EightPuzzleGoalTest;
import aima.core.environment.eightpuzzle.ManhattanHeuristicFunction;
import aima.core.environment.eightpuzzle.MisplacedTilleHeuristicFunction;
import aima.core.search.framework.GraphSearch;
import aima.core.search.framework.TreeSearch;
import aima.core.search.framework.Problem;
import aima.core.search.framework.Search;
import aima.core.search.framework.SearchAgent;
import aima.core.search.informed.AStarSearch;
import aima.core.search.informed.GreedyBestFirstSearch;
import aima.core.search.local.SimulatedAnnealingSearch;
import aima.core.search.uninformed.BreadthFirstSearch;
import aima.core.search.uninformed.DepthLimitedSearch;
import aima.core.search.uninformed.IterativeDeepeningSearch;
import aima.core.search.uninformed.UniformCostSearch;
import aima.core.util.math.Biseccion;
import aima.test.core.unit.environment.eightpuzzle.EightPuzzleBoardTest;
import aima.core.search.uninformed.DepthFirstSearch;

/**
 * @author Ravi Mohan
 * Enrique José Guarás
 */

public class EightPuzzleDemo {

	public static void main(String[] args) {
        String tab = 			"---------------------------------------------------------------------------------";
        System.out.println(tab);
        System.out.println(		"||   ||              Nodos Generados          ||                 b*            ||");
        System.out.println(tab);
        System.out.println(		"|| d ||     BFS |     IDS |  A*h(1) |  A*h(2) ||   BFS |   IDS | A*h(1)| A*h(2)||");
        System.out.println(tab);
        System.out.println(tab);

        Biseccion biseccionCalculator = new Biseccion();
        String sinRes = "---";

        //Realizaremos hasta las d pedidas de 2 a 24
        for (int profundidad = 2; profundidad <= 24; profundidad++) {
            //Donde su resultado se ira actualizando para cada profundidad
            long medBFS = 0;
            long medIDS = 0;
            long medA1 = 0;
            long medA2 = 0;

            //Donde realizaremos los 100 experimentos
            for (int i=0; i<100; i++) {
                EightPuzzleBoard Tinicial = GenerateInitialEightPuzzleBoard.randomIni();
                EightPuzzleBoard Tfin = GenerateInitialEightPuzzleBoard.random(profundidad, Tinicial);

                ManhattanHeuristicFunction h2 = new ManhattanHeuristicFunction(Tfin);
                int[] validationResult = eightPuzzleSearch(new AStarSearch(new GraphSearch(), h2), Tinicial, Tfin);
                if (profundidad == validationResult[0]) {
                    
                	//A*h2
                    medA2 += validationResult[1];
                    //BFS
                    int[] bfsResult = eightPuzzleSearch(new BreadthFirstSearch(new GraphSearch()), Tinicial, Tfin);
                    medBFS += bfsResult[1];
                    //A*h1
                    MisplacedTilleHeuristicFunction h1 = new MisplacedTilleHeuristicFunction(Tfin);
                    int[] a1Result = eightPuzzleSearch(new AStarSearch(new GraphSearch(), h1), Tinicial, Tfin);
                    medA1 += a1Result[1];
                    //IDS hasta lo marcado por el enunciado
                    if (profundidad <=10) {
                        int[] idsResult = eightPuzzleSearch(new IterativeDeepeningSearch(), Tinicial, Tfin);
                        medIDS += idsResult[1];
                    }
                } else {
                    // Si el experimento no es válido, decrementamos el contador para repetirlo
                    i--;
                }
            }
            //Sacamos la media
            long avgBFS = medBFS/100;
            long avgA1 = medA1/100;
            long avgA2 = medA2/100;

            biseccionCalculator.setDepth(profundidad);
            // desde 1.001, sin poder generar mas de 4 sucesores con una precision de 2 decimales
            biseccionCalculator.setGeneratedNodes((int) avgBFS);
            double bBFS = biseccionCalculator.metodoDeBiseccion(1.001, 4.0, 0.001);

            biseccionCalculator.setGeneratedNodes((int) avgA1);
            double bA1 = biseccionCalculator.metodoDeBiseccion(1.001, 4.0, 0.001);

            biseccionCalculator.setGeneratedNodes((int) avgA2);
            double bA2 = biseccionCalculator.metodoDeBiseccion(1.001, 4.0, 0.001);

            //imprimir
            if (profundidad <= 10) {
                long avgIDS = medIDS / 100;
                biseccionCalculator.setGeneratedNodes((int) avgIDS);
                double bIDS = biseccionCalculator.metodoDeBiseccion(1.001, 4.0, 0.001);
                
                String s_bBFS = String.format("%5.2f", bBFS).replace(',', '.');
                String s_bIDS = String.format("%5.2f", bIDS).replace(',', '.');
                String s_bA1 = String.format("%5.2f", bA1).replace(',', '.');
                String s_bA2 = String.format("%5.2f", bA2).replace(',', '.');
                
                System.out.format("|| %2d|| %7d | %7d | %7d | %7d || %s | %s | %s | %s ||\n",
                        profundidad, avgBFS, avgIDS, avgA1, avgA2,
                        s_bBFS, s_bIDS, s_bA1, s_bA2);
            } else {
                String s_bBFS = String.format("%5.2f", bBFS).replace(',', '.');
                String s_bA1 = String.format("%5.2f", bA1).replace(',', '.');
                String s_bA2 = String.format("%5.2f", bA2).replace(',', '.');
                
                System.out.format("|| %2d|| %7d | %7s | %7d | %7d || %s | %s | %s | %s ||\n",
                        profundidad, avgBFS, sinRes, avgA1, avgA2,
                        s_bBFS, "  ---", s_bA1, s_bA2);
            }
        }
        System.out.println(tab);
    
	}

	private static int [] eightPuzzleSearch(Search search, EightPuzzleBoard x,EightPuzzleBoard goalState) {
		int[] result= new int[2];
		try {
				//Definimos el problema a ejecutar, con las caracteristicas pasadas por referencia
				Problem problem = new Problem(x, EightPuzzleFunctionFactory
						.getActionsFunction(), EightPuzzleFunctionFactory
						.getResultFunction(), new EightPuzzleGoalTest(goalState));
				//Search search = new DepthLimitedSearch(9); ya lo tenemos def

				SearchAgent agent = new SearchAgent(problem, search);

				//printActions(agent.getActions());
				//printInstrumentation(agent.getInstrumentation());

				String pathcostM =agent.getInstrumentation().getProperty("pathCost");
				if (pathcostM!=null) result[0] = (int)Float.parseFloat(pathcostM);
				else result[0] = 0;
				
				if (agent.getInstrumentation().getProperty("nodesGenerated")==null) result[1]= 0;
				else result[1] =
						(int)Float.parseFloat(agent.getInstrumentation().getProperty("nodesGenerated"));
	
		} catch (Exception e) {
			e.printStackTrace();
		}return result;
	}

}
