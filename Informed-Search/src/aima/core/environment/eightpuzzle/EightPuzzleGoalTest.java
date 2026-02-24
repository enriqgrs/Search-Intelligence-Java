package aima.core.environment.eightpuzzle;

import aima.core.search.framework.GoalTest;

/**
 * Test de objetivo para el 8-Puzzle.
 * Siempre genera un estado meta aleatorio automáticamente.
 * 
 * @author Enrique José Guarás
 */
public class EightPuzzleGoalTest implements GoalTest {
	
	private final EightPuzzleBoard goal;

	// Siempre inicializa con un tablero aleatorio
	public EightPuzzleGoalTest(EightPuzzleBoard goal) {
		this.goal = goal;
	}

	@Override
	public boolean isGoalState(Object state) {
		EightPuzzleBoard board = (EightPuzzleBoard) state;
		return board.equals(goal);
	}

	/*public EightPuzzleBoard getGoalState() {
		return goal;
	}*/
}
