package searchAndBoard;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Vector;
import java.lang.Cloneable;

/**
 * A doubly linked list
 * 
 * @param <E> component type
 */

class LinkedList <E> implements Iterable<E> {
	
	public Node<E> head;	// Reference to first node in the list
	private Node<E> tail;	// Reference to last node in the list
	public int size;	// Number of elements stored in the list
	
	
	@SuppressWarnings("hiding")
	class Node<E> implements Cloneable {    
        public E element;
        public Node<E> next = null;
        
        public Node(E element) {
        	this.element = element; }

		public Node() { } 
		
		// Overriding clone() method
		@SuppressWarnings("unchecked")
		@Override  
		protected Node<E> clone() throws CloneNotSupportedException {
	        return (Node<E>) super.clone(); }}

	/**
	 * Default constructor - creates an empty list
	 */
	public LinkedList() {
		head = tail = null;
		size = 0; }
	
	/**
	 * Default constructor - creates an empty list
	 */
	public LinkedList(E element) {
		this.head = new Node<E>(element); 
		this.tail = null;
		this.head.next = this.tail;;
		size = 1; }
	
	public LinkedList(LinkedList<E> new_list) {
		this.append(new_list); }
	
	/**
	 * Adds the given element to the end of the list.
	 * @param element element to add
	 */
	public void add(E element) {
		if(this.size==0) {
			this.head = new Node<E>(element);
			this.tail = null;
			this.head.next = this.tail; }
		else if(this.size==1) {
			this.tail = new Node<E>(element);
			this.head.next = this.tail; }
		else {
			Node<E> new_node = new Node<E>(element);
			Iterator<E> iter = this.iterator();
			Node<E> current_node = new Node<E>();
			while (iter.hasNext()) {
				current_node = ((LinkedList<E>.LinkedListIterator) iter).next_node();
				if (current_node.next == null) {
					current_node.next = new_node; } }
			this.tail = current_node.next; }
		this.size++; }
	
	
	/**
	 * Adds the given list to the end of the list
	 * @param element element to add
	 * @return 
	 */
	public LinkedList<E> append(LinkedList<E> new_list) {
		if(this.size==0) {
			this.head = new_list.head;
			this.tail = new_list.tail; ; } 
		else {
			this.tail.next = new_list.head;
			this.tail = new_list.tail; }
		this.size += new_list.size; 
		return this; }
	
	/** turns a Board list into a int[][] list
	 * 
	 */
	public static LinkedList<int[][]> Board2IntArray (LinkedList<Board> input) {
		LinkedList<int[][]> output = new LinkedList<int[][]>();
		Iterator<Board> input_iter = input.iterator();
		while (input_iter.hasNext()) {
			output.add(input_iter.next().board_state); }
		return output; }
	
	/**
	 * returns g of the path (in the occasion that this is used for a path)
	 */
	public int get_path_cost() {
		return this.size;
	}
	
	/**
	 * removes the given element at the end of the list.
	 */
	public E pop() {
		E hold = null;
		if (this.size == 0) {
			return null; }
		else if (this.size == 1) {
			hold = (E) this.head.element;
			this.head = this.tail = null; }
		else {
			hold = (E) this.tail.element;
			Iterator<E> iter = this.iterator();
			Node<E> current_node = new Node<E>();
			while (iter.hasNext()) {
				current_node = ((LinkedList<E>.LinkedListIterator) iter).next_node();
				if (current_node.next.next == null) {
					current_node.next = null; } }
			this.tail = current_node.next; }
		this.size--;
		return hold; }
	
	/**
	 * removes the given element at the start of the list.
	 */
	public E dequeue() {
		E hold = null;
		if (this.size == 0) {
			return null; } 
		else if (this.size == 1) {
			hold = (E) this.head.element;
			this.head = this.tail = null; } 
		else {
			hold = (E) this.head.element;
			this.head = this.head.next; }
		this.size--;
		return hold; }
	
	
	/**
	 * Returns the index in the list of the given element
	 * or -1 if element not present.
	 * @param element element to find
	 * @return index of given element
	 */
	public int indexOf(E element) {
		Node<E> walker = head;
		for(int i=0; walker != null; i++) {
			if(walker.element.equals(element))
				return i;
			walker = walker.next; }
		return -1; }
	
	/**
	 * Returns the the given element in the list 
	 * or -1 if element not present.
	 * @param element element to find
	 * @return element element found
	 */
	public Board get(E element) {
		Board element_board = (Board) element; 
		Node<Board> walker = (LinkedList<E>.Node<Board>) head;
		for(int i=0; walker != null; i++) {
			if(walker.element.equals_state(element_board))
				return walker.element;
			walker = walker.next; }
		return null; }
	
	/**
	 * Returns true if given element is in the list.
	 * @param element element to find
	 * @return true if element is in the list
	 */
	public boolean contains(E element) {
		return indexOf(element) != -1; }
	
	/** turns the list into a string 
	 *  operates only when E is int[][] data or any classes with toString methods 
	 */
	@Override
	public String toString() {
		String s = "{ ";
		if (this.size > 1) { 
			Iterator<E> iter = this.iterator();
			if (this.head.element.getClass().getSimpleName().equals("int[][]")) {
				while(iter.hasNext()) {
					s += Arrays.deepToString((int[][]) iter.next()) + " "; } } 
			else {
				s += "\n";
				while(iter.hasNext()) {
					s += "\t" + iter.next().toString() + " \n"; } }}
		else if (this.size == 1) {
			if (this.head.element.getClass().getSimpleName().equals("int[][]")) {
				s += Arrays.deepToString((int[][]) this.head.element) + " "; } 
			else {
				s += "\n";
				s += "\t" + this.head.element.toString() + " \n"; } }
		return s + " " + Integer.toString(this.size) + "}"; }
	
	/** turns the list into a string of hashcodes
	 */
	public String toHash() {
		String s = "{ ";
		if (this.size > 1) { 
			Iterator<E> iter = this.iterator();
			while(iter.hasNext()) {
				s += Integer.toString(iter.next().hashCode()) + " "; } }
		else if (this.size == 1) {
				s += this.head.element.hashCode() + " \n"; }
		return s + "}"; }
	
	// clone() method
	protected LinkedList<E> clone() {
		LinkedList<E> clone_list = new LinkedList<E>();
		Iterator<E> iter = iterator();
		while (iter.hasNext()) {
			clone_list.add(iter.next()); }
        return clone_list; }
	
	public LinkedList<E> flipminus1() {
		Vector<E> list_array = new Vector<E>();
		Iterator<E> list_iterator = this.iterator();
		LinkedList<E> flipped_list = new LinkedList<E>();		
System.out.println(this.toString());
		while (list_iterator.hasNext()) {
			list_array.add(list_iterator.next()); }
		if (size > 1) {
			for (int i = list_array.size()-2; i >= 0; i--) {
				flipped_list.add(list_array.remove(i)); } }
		else {
			return null;
		}
		return flipped_list; }
	
	/**
	 * Returns an iterator object for this list.
	 * @return iterator object
	 */
	public Iterator<E> iterator() {
		return new LinkedListIterator(); }
	
	// This inner class defines the iterator object
	// for this list.
	private class LinkedListIterator implements Iterator<E> {

		private Node<E> walker; // Link to "next" node
		
		// Constructor - creates an iterator object that
		// starts at the head of the list.
		public LinkedListIterator() {
			walker = head; }
		
		@Override
		// Returns true if the iterator has not reached the
		// end of the list.
		public boolean hasNext() {
			return walker != null; }

		@Override
		// Returns the "next" element in the list and advances
		// the walker.
		public E next() {
			if (hasNext()) {
				E elem = (E) walker.element;
				walker = walker.next;
				return elem; } 
			else {
				throw new NoSuchElementException(); }
		}
		
		// Returns the "next" node in the list and advances
		// the walker.
		public Node<E> next_node() {
			if (hasNext()) {
				Node<E> n = (Node<E>) walker;
				walker = walker.next;
				return n; } 
			else {
				System.out.println("ERROR: ITER");
				throw new NoSuchElementException(); }
		}
	}
}
