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
import aima.core.search.uninformed.DepthFirstSearch;

/**
 * @author Ravi Mohan
 * Enrique José Guarás
 */

public class EightPuzzleDemo {
	static EightPuzzleBoard boardWithThreeMoveSolution = new EightPuzzleBoard(
			new int[] { 1, 2, 5, 3, 4, 0, 6, 7, 8 });;

	static EightPuzzleBoard random1 = new EightPuzzleBoard(new int[] { 1, 4, 2,
			7, 5, 8, 3, 0, 6 });

	static EightPuzzleBoard extreme = new EightPuzzleBoard(new int[] { 0, 8, 7,
			6, 5, 4, 3, 2, 1 });

	public static void main(String[] args) {
		System.out.format("%15s|%11s|%11s|%11s|%11s|%11s|%11s|%11s\n","Problema", "Profundidad", "Expand", "Q.Size", "MaxQS", "tiempo", "Generados", "ritmo");
		
		//BFS - BreadthFirstSearch. Busqueda en anchura, exploración por niveles. Encontrará la solucion mas corta en numero de pasos
		//pero debe guardar todos los nodos frontera.
			//Evita repetidos pero aumenta el coste en memoria a precio de evitar visitar esos nodos ya vistos.
				eightPuzzleSearch(new BreadthFirstSearch(new GraphSearch()),boardWithThreeMoveSolution,"BFS-G-3",true,"");
			//No revisa repetidos, puede expandir nodos vistos y puede entrar en ciclos, pero ahorrara memoria.
				eightPuzzleSearch(new BreadthFirstSearch(new TreeSearch()), boardWithThreeMoveSolution, "BFS-T-3",true,"");
		
		//DFS - DepthFirstSearch. Explora cada camino hasta el final, si no encuentra la solucion vuelve atras para buscar en otra rama.
		//Usa poca memoria al saber solo la rama actual, pero tendra problemas si hay muchos estados. No encuentra la sol mas corta.
			//Evita estados repetidos...
				eightPuzzleSearch(new DepthFirstSearch(new GraphSearch()), boardWithThreeMoveSolution, "DFS-G-3",true,"");
			//No revisa repetidos, puede llegar a entrar en bucles infinitos.
				eightPuzzleSearch(new DepthFirstSearch(new TreeSearch()), boardWithThreeMoveSolution, "DFS-T-3",false,"(1)");
			
		//DLS - DepthLimitedSearch. La misma que la anterior pero con limite, intenta juntar los bueno de DFS y BFS. Buscara hasta
		//el limite marcado hasta el limite marcado.
			//Limite en profundidad de 9, si la solución esta en esa profundidad la encontrara, si no no.
				eightPuzzleSearch(new DepthLimitedSearch(9), boardWithThreeMoveSolution, "DLS-9-3",true,"");
			//Lo mismo pero para profundidad 3
				eightPuzzleSearch(new DepthLimitedSearch(3), boardWithThreeMoveSolution, "DLS-3-3",true,"");
		
		//IDS - IterativeDeepeningSearch. Lo mismo que el DLS pero su limite aumenta si no ha encontrado la solucion.
		eightPuzzleSearch(new IterativeDeepeningSearch(), boardWithThreeMoveSolution, "IDS-3",true,"");
		
		//UCS - UniformCostSearch. Busqueda de coste uniforme, busqueda en anchura pero expandiendo el nodo de menor coste.
			//Evita repetidos...
				eightPuzzleSearch(new UniformCostSearch(new GraphSearch()),boardWithThreeMoveSolution,"UCS-G-3",true,"(0)");
			//Puede pasar por un mismo nodo muchas veces por lo cual menos eficiente pero ahorrara en memoria.
				eightPuzzleSearch(new UniformCostSearch(new TreeSearch()), boardWithThreeMoveSolution, "UCS-T-3",true,"");
		
		
		eightPuzzleSearch(new BreadthFirstSearch(new GraphSearch()),random1,"BFS-G-9",true,"(0)");
		eightPuzzleSearch(new BreadthFirstSearch(new TreeSearch()), random1, "BFS-T-9",true,"");
		eightPuzzleSearch(new DepthFirstSearch(new GraphSearch()), random1, "DFS-G-9",true,"1");
		eightPuzzleSearch(new DepthFirstSearch(new TreeSearch()), random1, "DFS-T-9",false,"(1)");
		eightPuzzleSearch(new DepthLimitedSearch(9), random1, "DLS-9-9",true,"");
		eightPuzzleSearch(new DepthLimitedSearch(3), random1, "DLS-3-9",true,"");
		eightPuzzleSearch(new IterativeDeepeningSearch(), random1, "IDS-6",true,"");
		eightPuzzleSearch(new UniformCostSearch(new GraphSearch()),random1,"UCS-G-9",true,"(0)");
		eightPuzzleSearch(new UniformCostSearch(new TreeSearch()), random1, "UCS-T-9",true,"");
		
		
		eightPuzzleSearch(new BreadthFirstSearch(new GraphSearch()),extreme,"BFS-G-30",true,"(0)");
		eightPuzzleSearch(new BreadthFirstSearch(new TreeSearch()), extreme, "BFS-T-30",false,"");
		eightPuzzleSearch(new DepthFirstSearch(new GraphSearch()), extreme, "DFS-G-30",true,"1");
		eightPuzzleSearch(new DepthFirstSearch(new TreeSearch()), extreme, "DFS-T-30",false,"");
		eightPuzzleSearch(new DepthLimitedSearch(9), extreme, "DLS-9-30",true,"");
		eightPuzzleSearch(new DepthLimitedSearch(3), extreme, "DLS-3-30",true,"");
		eightPuzzleSearch(new IterativeDeepeningSearch(), extreme, "IDS-30",false,"");
		eightPuzzleSearch(new UniformCostSearch(new GraphSearch()),extreme,"UCS-G-30",true,"(0)");
		eightPuzzleSearch(new UniformCostSearch(new TreeSearch()), extreme, "UCS-T-30",false,"");

	}

	private static void eightPuzzleSearch(Search search, EightPuzzleBoard x, String message, boolean ejecucion, String error) {
		try {
			if (ejecucion) {
				//Definimos el problema a ejecutar, con las caracteristicas pasadas por referencia
				Problem problem = new Problem(x, EightPuzzleFunctionFactory
						.getActionsFunction(), EightPuzzleFunctionFactory
						.getResultFunction(), new EightPuzzleGoalTest());
				//Search search = new DepthLimitedSearch(9); ya lo tenemos def
				long time = System.currentTimeMillis();
				SearchAgent agent = new SearchAgent(problem, search);
				time = System.currentTimeMillis()-time;
				//printActions(agent.getActions());
				//printInstrumentation(agent.getInstrumentation());
				
				
				/////////////////////////////
				int depth;
				int expandedNodes;
				int queueSize;
				int maxQueueSize;
				int generatedNodes;
				String pathcostM =agent.getInstrumentation().getProperty("pathCost");
				if (pathcostM!=null) depth = (int)Float.parseFloat(pathcostM);
				else depth = 0;
				if (agent.getInstrumentation().getProperty("nodesExpanded")==null) expandedNodes= 0;
				else expandedNodes =
						(int)Float.parseFloat(agent.getInstrumentation().getProperty("nodesExpanded"));
				if (agent.getInstrumentation().getProperty("queueSize")==null) queueSize=0;
				else queueSize = (int)Float.parseFloat(agent.getInstrumentation().getProperty("queueSize"));
				if (agent.getInstrumentation().getProperty("maxQueueSize")==null) maxQueueSize= 0;
				else maxQueueSize =
						(int)Float.parseFloat(agent.getInstrumentation().getProperty("maxQueueSize"));
				
				if (agent.getInstrumentation().getProperty("nodesGenerated")==null) generatedNodes= 0;
				else generatedNodes =
						(int)Float.parseFloat(agent.getInstrumentation().getProperty("nodesGenerated"));
				
				double rate;
				if (time != 0) {
					rate = generatedNodes / (time / 1000.0); // nodos por segundo
				} else {
				    rate = Double.POSITIVE_INFINITY;//evitamos la division entre 0
				}
				System.out.format("%15s|%11s|%11s|%11s|%11s|%11s|%11s|%11.2f%n",
						message, depth, expandedNodes, queueSize, maxQueueSize, time, generatedNodes, rate);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	private static void printInstrumentation(Properties properties) {
		Iterator<Object> keys = properties.keySet().iterator();
		while (keys.hasNext()) {
			String key = (String) keys.next();
			String property = properties.getProperty(key);
			System.out.println(key + " : " + property);
		}

	}

	private static void printActions(List<Action> actions) {
		for (int i = 0; i < actions.size(); i++) {
			String action = actions.get(i).toString();
			System.out.println(action);
		}
	}

}
