package aima.core.environment.eightpuzzle;

import aima.core.search.framework.HeuristicFunction;
import aima.core.util.datastructure.XYLocation;

/**
 * @author Enrique José Guarás
 * 
 */
public class ManhattanHeuristicFunction implements HeuristicFunction {

	private EightPuzzleBoard goalState;
	
	public ManhattanHeuristicFunction(EightPuzzleBoard _goalstate) {
        this.goalState = _goalstate;
    }

	
	public double h(Object state) {
		EightPuzzleBoard board = (EightPuzzleBoard) state;
		int retVal = 0;
		for (int i = 1; i < 9; i++) {
			XYLocation loc = board.getLocationOf(i);
			XYLocation goalLoc = goalState.getLocationOf(i);
			retVal += evaluateManhattanDistanceOf(loc, goalLoc);
		}
		return retVal;

	}

	public int evaluateManhattanDistanceOf(XYLocation loc, XYLocation goalLoc) {
		return Math.abs(loc.getXCoOrdinate() - goalLoc.getXCoOrdinate()) +
	               Math.abs(loc.getYCoOrdinate() - goalLoc.getYCoOrdinate());
	}
}