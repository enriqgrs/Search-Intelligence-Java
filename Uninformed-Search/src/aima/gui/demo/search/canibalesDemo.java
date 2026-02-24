
package aima.gui.demo.search;

import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import aima.core.agent.Action;
import aima.core.environment.canibales.canibalesBoard;
import aima.core.environment.canibales.canibalesFunctionFactory;
import aima.core.environment.canibales.canibalesGoalTest;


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
 * Demo
 */
public class canibalesDemo {


    static canibalesBoard boardWithThreeMoveSolution = new canibalesBoard(
            new int[] { 3, 3, 0, 0, 0 });

    public static void main(String[] args) {
        System.out.println("Misioneros y canibales BFS -->");
        canibalesSearch(new BreadthFirstSearch(new GraphSearch()), boardWithThreeMoveSolution, "BFS-G-3", true, "");

        System.out.println("Misioneros y canibales DLS(11) -->");
        canibalesSearch(new DepthLimitedSearch(11), boardWithThreeMoveSolution, "DLS-11", true, "");

        System.out.println("Misioneros y canibales IDLS -->");
        canibalesSearch(new IterativeDeepeningSearch(), boardWithThreeMoveSolution, "IDS-3", true, "");
    }

    private static void canibalesSearch(Search search, canibalesBoard x, String message, boolean ejecucion, String error) {
        try {
            if (ejecucion) {
                Problem problem = new Problem(x, canibalesFunctionFactory.getActionsFunction(),
                        canibalesFunctionFactory.getResultFunction(), new canibalesGoalTest());

                long time = System.currentTimeMillis();
                SearchAgent agent = new SearchAgent(problem, search);
                time = System.currentTimeMillis() - time;

                printMetricsExact(agent, time);

                List<Action> accionesSol = agent.getActions();
                if (accionesSol != null && !accionesSol.isEmpty()) {
                    executeActionsExact(accionesSol, problem);
                } else {
                    System.out.println("No se han devuelto acciones de solución (posible fallo o no hay solución).");
                }

                int generatedNodes;
                if (agent.getInstrumentation().getProperty("nodesGenerated") == null)
                    generatedNodes = 0;
                else
                    generatedNodes = (int) Float.parseFloat(agent.getInstrumentation().getProperty("nodesGenerated"));

                double rate;
                if (time != 0) {
                    rate = generatedNodes / (time / 1000.0); // nodos por segundo
                } else {
                    rate = Double.POSITIVE_INFINITY; // evitamos división entre 0
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("\n");
    }

    private static final int RIB = 12; 
    private static final int MyC = 13;
    private static final int BOTE = 6;
    private static final int RIO = 8;

    
    private static void printMetricsExact(SearchAgent agent, long timeMs) {
        Properties p = agent.getInstrumentation();

        String pathCost = p.getProperty("pathCost");
        if (pathCost == null) {
            pathCost = "0.0";
        }
        System.out.println("pathCost : " + pathCost);

        String nodesExpanded = p.getProperty("nodesExpanded");
        if (nodesExpanded == null) {
            nodesExpanded = "0";
        }
        System.out.println("nodesExpanded : " + nodesExpanded);

        String queueSize = p.getProperty("queueSize");
        if (queueSize == null) {
            queueSize = "0";
        }
        System.out.println("queueSize : " + queueSize);

        String maxQueueSize = p.getProperty("maxQueueSize");
        if (maxQueueSize == null) {
            maxQueueSize = "0";
        }
        System.out.println("maxQueueSize : " + maxQueueSize);

        System.out.println("Tiempo: " + timeMs + " mls" + System.lineSeparator());
    }


    // Actualizado para la salida por pantalla
    public static void executeActionsExact(List<Action> actions, Problem problem) {
        Object initialState = problem.getInitialState();
        aima.core.search.framework.ResultFunction resultFunction = problem.getResultFunction();

        System.out.println("SOLUCIÓN:");
        System.out.println("GOAL STATE");
        // Estado meta {0,0,3,3,1} alineado
        System.out.println(formatStateAligned(new canibalesBoard(new int[] { 0, 0, 3, 3, 1 })));

        System.out.println("CAMINO ENCONTRADO");
        System.out.printf("%-20s %s%n", "ESTADO INICIAL", formatStateAligned((canibalesBoard) initialState));

        Object state = initialState;
        for (Action action : actions) {
            state = resultFunction.result(state, action);
            System.out.printf("%-20s %s%n", action.toString(), formatStateAligned((canibalesBoard) state));
        }
    }

    private static String formatStateAligned(canibalesBoard b) {
        int[] s = b.getState();
        int mI = s[0], cI = s[1], mD = s[2], cD = s[3], boat = s[4];

        String leftLabel   = "RIBERA-IZQ";
        String leftTokens  = sideTokens(mI, cI); // "M M M C C C"

        String boteIzq;
        if (boat == 0) {
            boteIzq = "BOTE";
        } else {
            boteIzq = "";
        }

        String rio = "--RIO--";

        String boteDer;
        if (boat == 1) {
            boteDer = "BOTE";
        } else {
            boteDer = "";
        }

        String rightTokens = sideTokens(mD, cD);
        String rightLabel  = "RIBERA-DCH";

        return String.format("%-" + RIB + "s%-" + MyC + "s%-" + BOTE + "s%-" + RIO + "s%-" +
                             BOTE + "s%-" + MyC + "s%-" + RIB + "s",
                leftLabel, leftTokens, boteIzq, rio, boteDer, rightTokens, rightLabel);
    }

    private static String sideTokens(int m, int c) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m; i++) sb.append("M ");
        for (int i = 0; i < c; i++) sb.append("C ");
        return sb.toString().trim();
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

    public static void executeActions(List<Action> actions, Problem problem) {
        Object initialState = problem.getInitialState();
        aima.core.search.framework.ResultFunction resultFunction = problem.getResultFunction();
        Object state = initialState;
        System.out.println("INITIAL STATE");
        System.out.println(state);
        for (Action action : actions) {
            System.out.println(action.toString());
            state = resultFunction.result(state, action);
            System.out.println(state);
            System.out.println("- - -");
        }
    }
}
