import java.util.Random;
/**
 * Represents Mr. K, the boss character who throws volleyballs at the player
 */
public class MRK extends Entity{
	private int direction;
	private int numThrown;
	private int totalBall;
	
	/**
	 * Creates a new Mr. K with specified position, symbol, and total volleyballs
	 * @param x The x-coordinate of Mr. K
	 * @param y The y-coordinate of Mr. K
	 * @param symbol The character symbol representing Mr. K
	 * @param totalBall The total number of volleyballs Mr. K will throw
	 */
	public MRK(int x, int y, char symbol, int totalBall) {
		super(x, y, symbol);
		this.direction = 2;
		this.numThrown = 0;
		this.totalBall = totalBall;
	}

	/**
	 * Gets the number of volleyballs thrown so far
	 * @return The number of volleyballs thrown
	 */
	public int getNumThrown() {
		return numThrown;
	}

	/**
	 * Gets the total number of volleyballs to be thrown
	 * @return The total number of volleyballs
	 */
	public int getTotalBall() {
		return totalBall;
	}

	/**
	 * Sets the total number of volleyballs to be thrown
	 * @param totalBall The new total number of volleyballs
	 */
	public void setTotalBall(int totalBall) {
		this.totalBall = totalBall;
	}
	
	/**
	 * Moves Mr. K randomly left or right within the room boundaries
	 * @param room The room in which Mr. K is moving
	 */
	public void move(Room room) {
		Random rand = new Random();
	    // Randomly choose left (–1) or right (+1)
	    int direction = rand.nextBoolean() ? this.direction : this.direction * -1;
	    int newX = getX() + direction;
	    
	    // If newX is out of bounds, keep the current position.
	    if (newX <= 0 || newX >= room.getCols() - 1) {
	        newX = getX();
	    }
	    setPos(newX, getY());
	}
	
	/**
	 * Throws a volleyball if Mr. K hasn't thrown all volleyballs yet
	 * @param room The room in which the volleyball will be thrown
	 */
	public void throwVolleyball(Room room) {
		if (numThrown < totalBall) //if the number of volleyballs thrown is less than the total number of volleyballs, else don't throw a volleyball
		 {
            // Volleyball is thrown from one row below MRK.
            Volleyball vb = new Volleyball(getX(), getY() + 1, 'O', 1);
            room.addEntity(vb);
            numThrown++;
        }
	}
	
	/**
	 * Handles the interaction between a player and Mr. K
	 * @param player The player interacting with Mr. K
	 */
	public void interact(Player player) {
		System.out.println("Mr.K glares silently at you in a distance. The Challenge should start any seconds now.");
        System.out.println("Welcome, don't dissapoint me and catch 60% of the volleyballs that I will throw at you. that means " + 0.6 * this.getTotalBall() + "Good luck.");
	}
}
