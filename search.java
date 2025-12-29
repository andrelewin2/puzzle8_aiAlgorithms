package searchAndBoard;

import java.util.Iterator;

public class search {
	// A* Search
	// Problem 6
	public static LinkedList<int[][]> Astar (int[][] initial_state, int[][] goal_state) {
		Board current_board = null; // holds the boards currently being explored
		LinkedList<Board> frontier = new LinkedList<Board>(); // holds the boards to be further explored
		LinkedList<Board> pre_frontier = new LinkedList<Board>(); // holds board objects that may qualify for the frontier
		Iterator<Board> pre_frontier_iterator = pre_frontier.iterator(); // iterates through the pre_frontier object
		LinkedList<int[][]> reached = new LinkedList<int[][]>(); // keeps track of all the nodes that have been found
		LinkedList<Board> children = new LinkedList<Board>(); // holds the children of the current node
		Iterator<Board> children_iterator = children.iterator(); // iterates through the children object
		Board current_child_board = null; // holds the current child board being analyzed
		Board current_best_child_board = null; // holds the best current child board to be added to the pre_frontier
		int current_best_path_cost; // holds the best cost 
		
		current_board = new Board (initial_state, goal_state);
		if (current_board.equals_goal()) {
			return current_board.path; } // checks if the current board is already the goal board
		
		frontier.add(current_board); 
		reached.add(current_board.board_state);  
		
		do {
			current_board = frontier.pop();
			children = current_board.expand();
			
			children_iterator = children.iterator();
			while (children_iterator.hasNext()) { // iterates through the children 
				current_child_board = children_iterator.next();
				if (current_child_board.equals_goal()) { // checks if the children have the goal state
					return current_child_board.path; }
				if (!reached.contains(current_child_board.board_state)) { // checks if the children have already been reached and if not then adds them to the pre_frontier
					pre_frontier.add(current_child_board); } }
			
			current_child_board = null;
			current_best_child_board = null;
			current_best_path_cost = Integer.MAX_VALUE;
			pre_frontier_iterator = pre_frontier.iterator();
			while (pre_frontier_iterator.hasNext()) { // checks if the children have the lowest f
				current_child_board = pre_frontier_iterator.next();
				if (current_best_path_cost > current_child_board.f) { 
					current_best_child_board = current_child_board; 
					current_best_path_cost = current_best_child_board.f; } } 
			if (current_best_child_board != null) { // if there exists a child that has a better f and all its siblings and its parent then it gets added to the frontier
				frontier.add(current_best_child_board); 
				reached.add(current_best_child_board.board_state); } }
		
		while (frontier.size > 0);
		return null; }
	
	
	
	// Iterative Deepening A* Search
	// Problem 7
	public static LinkedList<int[][]> DepthLimitedAstar (int L, int[][] initial_state, int[][] goal_state) {
		Board current_board = null; // holds the boards currently being explored
		LinkedList<Board> frontier = new LinkedList<Board>(); // holds the boards to be further explored
		LinkedList<Board> pre_frontier = new LinkedList<Board>(); // holds board objects that may qualify for the frontier
		Iterator<Board> pre_frontier_iterator = pre_frontier.iterator(); // iterates through the pre_frontier object
		LinkedList<int[][]> reached = new LinkedList<int[][]>(); // keeps track of all the nodes that have been found
		LinkedList<Board> children = new LinkedList<Board>(); // holds the children of the current node
		Iterator<Board> children_iterator = children.iterator(); // iterates through the children object
		Board current_child_board = null; // holds the current child board being analyzed
		Board current_best_child_board = null; // holds the best current child board to be added to the pre_frontier
		int current_best_path_cost; // holds the best cost 
		
		current_board = new Board (initial_state, goal_state);
		if (current_board.equals_goal()) {
			return current_board.path; } // checks if the current board is already the goal board
		
		frontier.add(current_board); 
		reached.add(current_board.board_state);  
		
		do {
			current_board = frontier.pop();
			children = current_board.expand();
			if (children.head.element.path.size > L) {
				// checks the depth of the search
				// empty list represents "cutoff"
				return new LinkedList<int[][]>(); }
			
			children_iterator = children.iterator();
			while (children_iterator.hasNext()) { // iterates through the children 
				current_child_board = children_iterator.next();
				if (current_child_board.equals_goal()) { // checks if the children have the goal state
					return current_child_board.path; }
				if (!reached.contains(current_child_board.board_state)) { // checks if the children have already been reached and if not then adds them to the pre_frontier
					pre_frontier.add(current_child_board); } }
			
			current_child_board = null;
			current_best_child_board = null;
			current_best_path_cost = Integer.MAX_VALUE;
			pre_frontier_iterator = pre_frontier.iterator();
			while (pre_frontier_iterator.hasNext()) { // checks if the children have the lowest f
				current_child_board = pre_frontier_iterator.next();
				if (current_best_path_cost > current_child_board.f) { 
					current_best_child_board = current_child_board; 
					current_best_path_cost = current_best_child_board.f; } } 
			if (current_best_child_board != null) { // if there exists a child that has a better f and all its siblings and its parent then it gets added to the frontier
				frontier.add(current_best_child_board); 
				reached.add(current_best_child_board.board_state); } }
		while (frontier.size > 0);
		return null; }
	
	public static LinkedList<int[][]> IterativeDeepeningAstar (int[][] initial_state, int[][] goal_state) {
		for (int depth = 0; depth < Integer.MAX_VALUE; depth++) {
			LinkedList<int[][]> depth_attempt = DepthLimitedAstar(depth, initial_state, goal_state);
			if (depth_attempt.size > 0) {
				return depth_attempt; } }
		return null; }
	
	
	
	// Beam Search
	// Problem 8
	public static LinkedList<int[][]> Beam (int L, int[][] initial_state, int[][] goal_state) {
		Board current_board = null; // holds the boards currently being explored
		LinkedList<Board> frontier = new LinkedList<Board>(); // holds the boards to be further explored
		LinkedList<Board> pre_frontier = new LinkedList<Board>(); // holds board objects that may qualify for the frontier
		Iterator<Board> pre_frontier_iterator = pre_frontier.iterator(); // iterates through the pre_frontier object
		LinkedList<int[][]> reached = new LinkedList<int[][]>(); // keeps track of all the nodes that have been found
		LinkedList<Board> children = new LinkedList<Board>(); // holds the children of the current node
		Iterator<Board> children_iterator = children.iterator(); // iterates through the children object
		Board current_child_board = null; // holds the current child board being analyzed
		Board current_best_child_board = null; // holds the best current child board to be added to the pre_frontier
		int current_best_path_cost; // holds the best cost 
		
		current_board = new Board (initial_state, goal_state);
		if (current_board.equals_goal()) {
			return current_board.path; } // checks if the current board is already the goal board
		
		frontier.add(current_board); 
		reached.add(current_board.board_state);  
		
		do {
			current_board = frontier.pop();
			children = current_board.expand();
			if (frontier.size > L) {
				// checks the length of the frontier
				// empty list represents "cutoff"
				return new LinkedList<int[][]>(); }
			
			children_iterator = children.iterator();
			while (children_iterator.hasNext()) { // iterates through the children 
				current_child_board = children_iterator.next();
				if (current_child_board.equals_goal()) { // checks if the children have the goal state
					return current_child_board.path; }
				if (!reached.contains(current_child_board.board_state)) { // checks if the children have already been reached and if not then adds them to the pre_frontier
					pre_frontier.add(current_child_board); } }
			
			current_child_board = null;
			current_best_child_board = null;
			current_best_path_cost = Integer.MAX_VALUE;
			pre_frontier_iterator = pre_frontier.iterator();
			while (pre_frontier_iterator.hasNext()) { // checks if the children have the lowest f
				current_child_board = pre_frontier_iterator.next();
				if (current_best_path_cost > current_child_board.f) { 
					current_best_child_board = current_child_board; 
					current_best_path_cost = current_best_child_board.f; } } 
			if (current_best_child_board != null) { // if there exists a child that has a better f and all its siblings and its parent then it gets added to the frontier
				frontier.add(current_best_child_board); 
				reached.add(current_best_child_board.board_state); } }
		while (frontier.size > 0);
		return null; }
	
	// Beam Search without having to choose a specific length of frontier 
	public static LinkedList<int[][]> UnlimitedBeam (int[][] initial_state, int[][] goal_state) {
		for (int frontier_limit = 1; frontier_limit < Integer.MAX_VALUE; frontier_limit++) {
			LinkedList<int[][]> frontier_limit_attempt = DepthLimitedAstar(frontier_limit, initial_state, goal_state);
			if (frontier_limit_attempt.size > 0) {
				return frontier_limit_attempt; } }
		return null; }
	
	
	// Bidirectional Uniform Cost Search
	// Problem 9
	public class BiBF {
		/**	the search runs from this function
		 * 
		 * @param initial_state
		 * @param goal_state
		 * @return
		 */
		public static LinkedList<int[][]> run (int[][] initial_state, int[][] goal_state) {
			BiBF bi_search = new search().new BiBF(initial_state, goal_state);
			while (bi_search.not_terminated()) { // if the forward frontier's best node has a priority greater than that of the backwards node then move forward
				bi_search.proceed(bi_search.frontierF.peek().priority < bi_search.frontierB.peek().priority);
			} return bi_search.solution; }
		
		/**
		 * 	all the fields for the class 
		 */
		private int[][] initial_state = { {9, 9, 9}, {9, 9, 9}, {9, 9, 9} };
		private int[][] goal_state = { {9, 9, 9}, {9, 9, 9}, {9, 9, 9} }; 
		private PriorityQueue frontierF = new PriorityQueue(); // holds the boards to be further explored forward
		private PriorityQueue frontierB = new PriorityQueue(); // holds the boards to be further explored backward
		private LinkedList<Board> reachedF = new LinkedList<Board>(); // keeps track of all the nodes that have been found forward
		private LinkedList<Board> reachedB = new LinkedList<Board>(); // keeps track of all the nodes that have been found backward
		private LinkedList<int[][]> solution = new LinkedList<int[][]>(); // if null then the search isn't done
		
		/** Constructor to initialize the environment
		 * 
		 * @param initial_state
		 * @param goal_state
		 */
		private BiBF (int[][] initial_state, int[][] goal_state) {
			this.initial_state = initial_state;
			this.goal_state = goal_state;
			Board node_F = new Board(initial_state, goal_state);
			Board node_B = new Board(goal_state, initial_state);
			this.frontierF.enqueue(node_F);
			this.frontierB.enqueue(node_B);
			this.reachedF.add(node_B);
			this.reachedB.add(node_B); }
		
		private boolean not_terminated () {
			return this.solution == null; }
		
		/** Expand node on frontier 
		 * 		check against the other frontier in reached

		 * @param forward
		 */
		private void proceed(boolean forward) {
			Board current_node = null; // holds the boards currently being explored
			LinkedList<Board> children = new LinkedList<Board>(); // holds the children of the current node
			Iterator<Board> children_iterator = children.iterator(); // iterates through the children object
			Board current_child_board = null; // holds the current child board being analyzed
			LinkedList<int[][]> opposite_direction_solution = new LinkedList<int[][]>(); // the current child node found in the reached of the opposite direction which will be used for the solution
			PriorityQueue frontier = new PriorityQueue(); // the frontier to be used for the specific direction
			LinkedList<Board> reached = new LinkedList<Board>(); // the reached to be used for the specific direction
			PriorityQueue frontier_opposite = new PriorityQueue(); // the frontier to be used for the opposite direction
			LinkedList<Board> reached_oppsite = new LinkedList<Board>(); // the reached to be used for the opposite direction
			
			if (forward) { // checks if we proceed forward of backwards
				frontier = this.frontierF;
				reached = this.reachedF;
				frontier_opposite = this.frontierB;
				reached_oppsite = this.reachedB; }
			else {
				frontier = this.frontierB;
				reached = this.reachedB;
				frontier_opposite = this.frontierF;
				reached_oppsite = this.reachedF; }
			
			current_node = frontier.dequeue();
			children = current_node.expand();
			children_iterator = children.iterator();
			while (children_iterator.hasNext()) { // iterates through children
				current_child_board = children_iterator.next();
				if (reached.contains(current_child_board) || 
						(current_child_board.path.get_path_cost() < 
						 reached.get(current_child_board).path.get_path_cost())) { // checks if the reached contains the current child node
					reached.add(current_child_board);
					frontier.enqueue(current_child_board);
					if (reached.contains(current_child_board)) { // if the reached for the opposite direction has found the same state
						opposite_direction_solution = BiBF.join_paths
								(reached.get(current_child_board).path, 
								 reached.get(current_child_board).path); // joins two paths
						if (opposite_direction_solution.get_path_cost() 
								< solution.get_path_cost()) {
							solution = opposite_direction_solution; } } } } }
		
		/** flips the backwards list and appends it to the forward list to 
		 * 	make one complete list 
		 * 
		 * @param forward_list
		 * @param backward_list
		 * @return
		 */
		private static LinkedList<int[][]> join_paths
		(LinkedList<int[][]> forward_list, LinkedList<int[][]> backward_list) {
			return forward_list.append(backward_list.flipminus1()); } 
	}
}