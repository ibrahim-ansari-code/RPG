public abstract class Entity {
	private int x;
	private int y;
	private char symbol;
	
	/**
	 * Creates a new Entity with specified position and symbol
	 * @param x the x-coordinate
	 * @param y the y-coordinate
	 * @param symbol the character representation
	 */
	public Entity(int x, int y, char symbol) {
		this.x = x;
		this.y = y;
		this.symbol = symbol;
	}

	/**
	 * Gets the character symbol that represents this entity
	 * @return the character symbol representing this entity
	 */
	public char getSymbol() {
		return symbol;
	}

	/**
	 * Sets the character symbol that represents this entity
	 * @param symbol the new character symbol
	 * @return void
	 */
	public void setSymbol(char symbol) {
		this.symbol = symbol;
	}

	/**
	 * Gets the current x-coordinate of this entity
	 * @return the x-coordinate of this entity
	 */
	public int getX() {
		return x;
	}

	/**
	 * Gets the current y-coordinate of this entity
	 * @return the y-coordinate of this entity
	 */
	public int getY() {
		return y;
	}
	
	/**
	 * Sets the position of this entity to the specified coordinates
	 * @param x the new x-coordinate
	 * @param y the new y-coordinate
	 * @return void
	 */
	public void setPos(int x, int y){
		this.x = x;
		this.y = y;
	}
	
	/**
	 * Displays this entity on the screen
	 * @return void
	 */
	public void display() {
		
		
	}
	
	/**
	 * Handles interaction between this entity and a player
	 * @param p the player that is interacting with this entity
	 * @return void
	 */
	public abstract void interact(Player p);
	
}
