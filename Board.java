package searchAndBoard;

import java.util.Arrays;

// all indices will be represented as (y,x)

public class Board {
	public int[][] board_state = { {9, 9, 9}, {9, 9, 9}, {9, 9, 9} }; 
	public int[][] goal_state = { {9, 9, 9}, {9, 9, 9}, {9, 9, 9} }; 
	public LinkedList<int[][]> path = new LinkedList<int[][]>(); // path taken to get to current state
	private int h = 0; // heuristic
	private int g = 0; // cost to reach
	public int f = 0;
	
	// Constructor for specific states with no predecessor
		public Board (int[][] new_board_state, int[][] new_goal_state) {
			this.goal_state = new_goal_state;
			this.set_board_state(new_board_state);
			this.path.add(this.board_state); }
	// Constructor for specific states with predecessor
	public Board(Board parent, int[][] new_board_state, int[][] new_goal_state) { 
		this.goal_state = new_goal_state;
		this.set_board_state(new_board_state);
		this.path = parent.path.clone(); 
		this.path.add(new_board_state); }
	
	// changes the board state and recalculates h
	private void set_board_state(int[][] state) {
		this.board_state = state;
		this.f = Board.get_f(this.board_state, this.goal_state); }
	
	// calculates h
	private static int get_h(int[][] current_state, int[][] goal_state) {
	// gets the heuristic of the board
		int sum = 0;
		int current_piece = -1, piece_cost = 0;
		for (int y = 0; y < 3; y++) {
			for (int x = 0; x < 3; x++) {
				current_piece = current_state[y][x];
				if (current_state[y][x] != 0) {
					piece_cost = Board.get_distance(goal_state, current_piece, y, x);
					sum += piece_cost; } } } 
		return sum; }

	// get the manhattan distance for the piece from its corresponding goal piece
	private static int get_distance(int[][] goal_state, int piece, int y_piece, int x_piece) { 
		for (int y_goal = 0; y_goal < 3; y_goal++) {
			for (int x_goal = 0; x_goal < 3; x_goal++) {
				if (goal_state[y_goal][x_goal] == piece) {
					return (Board.abs(y_goal-y_piece) + Board.abs(x_goal-x_piece)); } } } 
		System.out.println("ERROR: get_distance"); return -1; }
	
	// calculates absolute values
	private static int abs(int value) {
		if (value >= 0) { return value; } 
		else { return 0-value; }}
	
	// returns f which is h + g
	public static int get_f (int[][] current_state, int[][] goal_state) {
		int h = Board.get_h(current_state, goal_state);
		int g = 1;
		return h + g;
	}
	
	// prints the board out in a sensible manner
	public void print() {
		for (int y = 0; y < 3; y++) {
			System.out.printf(" %d | %d | %d\n", 
					this.board_state[y][0], this.board_state[y][1], this.board_state[y][2]);
			if (y != 2) { System.out.println(" - + - + -"); } } 
		System.out.println(); }
	
	// checks if the board2 equals board
	public boolean equals_state(Board board2) {
		return Arrays.deepEquals(board2.copy_state(), this.board_state); }

	// checks if the board2 equals goal
	public boolean equals_goal() {
		return Arrays.deepEquals(goal_state, this.board_state); }
	
	// finds the zero, outputting the [y,x] coordinates
	private int[] find_zero() {
		int[] index = {-1, -1};
		for (int y = 0; y < 3; y++) {
			for (int x = 0; x < 3; x++) {
				if (this.board_state[y][x] == 0) {
					index[0] = y;
					index[1] = x;
					break; } } }
		return index; }
	
	// copies the state (disconnecting it from the reference)
	private int[][] copy_state() {
		int[][] return_state = new int[3][3];
		for (int i = 0; i < 3; i++) {
			return_state[i] = Arrays.copyOf( this.board_state[i], 3); }
		return return_state; }
	
	
	private Board move(String move, int[] zero_pos) {
		int[][] new_state = this.copy_state();
		
		if (move.equals("down")) { 
			// swaps the item beneath the zero with the zero effectively moving it down
			new_state[zero_pos[0]][zero_pos[1]] = new_state[zero_pos[0]-1][zero_pos[1]];
			new_state[zero_pos[0]-1][zero_pos[1]] = 0; }
		else if (move.equals("up")) {
			// swaps the item above the zero with the zero effectively moving it up
			new_state[zero_pos[0]][zero_pos[1]] = new_state[zero_pos[0]+1][zero_pos[1]];
			new_state[zero_pos[0]+1][zero_pos[1]] = 0; }
		else if (move.equals("left")) {
			// swaps the item to the left the zero with the zero effectively moving it left 
			new_state[zero_pos[0]][zero_pos[1]] = new_state[zero_pos[0]][zero_pos[1]-1];
			new_state[zero_pos[0]][zero_pos[1]-1] = 0; }
		else if (move.equals("right")) {
			// swaps the item to the right the zero with the zero effectively moving it right
			new_state[zero_pos[0]][zero_pos[1]] = new_state[zero_pos[0]][zero_pos[1]+1];
			new_state[zero_pos[0]][zero_pos[1]+1] = 0; }
		
		Board hold = new Board(this, new_state, this.goal_state);
		return hold; }
	

	// returns an state that shows the possible moves
	private LinkedList<Board> list_moves(int[] zero_pos) {
		LinkedList<Board> possible_moves = new LinkedList<Board>();
		int y_zero = zero_pos[0];
		int x_zero = zero_pos[1];
		/* for each:
		 * 		if the move can happen, 
		 * 			then its position in state will have an object with the move already made output
		 * 		if the move can't happen,
		 * 			then its position in state will have an object with an impossible state
		 */	
	 	if (y_zero > 0) {
	 		possible_moves.add(this.move("down", zero_pos)); }
		if (y_zero < 2) {
			possible_moves.add(this.move("up", zero_pos)); }
		if (x_zero < 2) { 
			possible_moves.add(this.move("right", zero_pos)); }
		if (x_zero > 0) { 
			possible_moves.add(this.move("left", zero_pos)); }
		return possible_moves; }
	
	// finds the zero position and then uses it to list all of the possible moves from the given board
	public LinkedList<Board> expand() {
		return list_moves(this.find_zero()); }
	
	// converts all the necessary information in the class into a string
	public String toString() {
		String s = "{ ";
		s += path.toString() + " " + Arrays.deepToString(board_state) + " " + this.f + " }";
		return s; }
}