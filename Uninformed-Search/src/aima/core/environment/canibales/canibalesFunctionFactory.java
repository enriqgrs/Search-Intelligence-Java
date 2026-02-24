package aima.core.environment.canibales;

import java.util.LinkedHashSet;
import java.util.Set;

import aima.core.agent.Action;
import aima.core.search.framework.ActionsFunction;
import aima.core.search.framework.ResultFunction;

/**
 * @author Ravi Mohan
 * @author Ciaran O'Reilly
 * Enrique José Guarás
 */
public class canibalesFunctionFactory {
	private static ActionsFunction _actionsFunction = null;
	private static ResultFunction _resultFunction = null;

	public static ActionsFunction getActionsFunction() {
		if (null == _actionsFunction) {
			_actionsFunction = new EPActionsFunction();
		}
		return _actionsFunction;
	}

	public static ResultFunction getResultFunction() {
		if (null == _resultFunction) {
			_resultFunction = new EPResultFunction();
		}
		return _resultFunction;
	}

	private static class EPActionsFunction implements ActionsFunction {
		public Set<Action> actions(Object state) {
			canibalesBoard board = (canibalesBoard) state;

			Set<Action> actions = new LinkedHashSet<Action>();

			if (board.canMove(canibalesBoard.MOVER_2M))   {
                actions.add(canibalesBoard.MOVER_2M);
            }
            if (board.canMove(canibalesBoard.MOVER_2C))   {
                actions.add(canibalesBoard.MOVER_2C);
            }
            if (board.canMove(canibalesBoard.MOVER_1M1C)) {
                actions.add(canibalesBoard.MOVER_1M1C);
            }
            if (board.canMove(canibalesBoard.MOVER_1M))   {
                actions.add(canibalesBoard.MOVER_1M);
            }
            if (board.canMove(canibalesBoard.MOVER_1C))   {
                actions.add(canibalesBoard.MOVER_1C);
            }

			return actions;
		}
	}

	private static class EPResultFunction implements ResultFunction {
		public Object result(Object s, Action a) {
			canibalesBoard board = (canibalesBoard) s;

			if (canibalesBoard.MOVER_2M.equals(a)
					&& board.canMove(canibalesBoard.MOVER_2M)) {
				canibalesBoard newBoard = new canibalesBoard(board);
				newBoard.move(canibalesBoard.MOVER_2M);
				return newBoard;
			} else if (canibalesBoard.MOVER_2C.equals(a)
					&& board.canMove(canibalesBoard.MOVER_2C)) {
				canibalesBoard newBoard = new canibalesBoard(board);
				newBoard.move(canibalesBoard.MOVER_2C);
				return newBoard;
			} else if (canibalesBoard.MOVER_1M1C.equals(a)
					&& board.canMove(canibalesBoard.MOVER_1M1C)) {
				canibalesBoard newBoard = new canibalesBoard(board);
				newBoard.move(canibalesBoard.MOVER_1M1C);
				return newBoard;
			} else if (canibalesBoard.MOVER_1M.equals(a)
					&& board.canMove(canibalesBoard.MOVER_1M)) {
				canibalesBoard newBoard = new canibalesBoard(board);
				newBoard.move(canibalesBoard.MOVER_1M);
				return newBoard;
			} else if (canibalesBoard.MOVER_1C.equals(a)
					&& board.canMove(canibalesBoard.MOVER_1C)) {
				canibalesBoard newBoard = new canibalesBoard(board);
				newBoard.move(canibalesBoard.MOVER_1C);
				return newBoard;
			}

			// The Action is not understood or is a NoOp
			// the result will be the current state.
			return s;
		}
	}
}
