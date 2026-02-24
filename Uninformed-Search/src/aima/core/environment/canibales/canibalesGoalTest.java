package aima.core.environment.canibales;

import aima.core.search.framework.GoalTest;

/**
 * @author Ravi Mohan
 * Enrique José Guarás
 */
public class canibalesGoalTest implements GoalTest {
	canibalesBoard goal = new canibalesBoard(new int[] { 0, 0, 3, 3, 1 });

	public boolean isGoalState(Object state) {
		canibalesBoard board = (canibalesBoard) state;
		return board.equals(goal);
	}
}
