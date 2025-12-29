package searchAndBoard;
import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws CloneNotSupportedException {
		// int[][] board_array = { {5, 7, 1}, {6, 8, 4}, {0, 3, 2} };
		int[][] board_array = {{1, 2, 5}, {3, 4, 0}, {6, 7, 8}}; // few solutions
		// int[][] goal_array = {{1, 0, 2}, {3, 4, 5}, {6, 7, 8}}; // one move away from goal
		int[][] goal_array = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8}};
		
//System.out.println(search.Astar(board_array, goal_array).toString());
//System.out.println(search.IterativeDeepeningAstar(board_array, goal_array).toString());
//System.out.println(search.UnlimitedBeam(board_array, goal_array).toString());
System.out.println(search.BiBF.run(board_array, goal_array).toString());
	}
}
