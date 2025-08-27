/**
 * Represents a volleyball item in the game that can be collected by the player
 */
public class Volleyball extends Entity{
	private int reward;
	
	/**
	 * Creates a new volleyball with specified position, symbol, and reward value
	 * @param x The x-coordinate of the volleyball
	 * @param y The y-coordinate of the volleyball
	 * @param symbol The character symbol representing the volleyball
	 * @param reward The number of skill points this volleyball is worth
	 */
	public Volleyball(int x, int y, char symbol, int reward) {
		super(x, y, symbol);
		this.reward = reward;
	}

	/**
	 * Gets the reward value of the volleyball
	 * @return The number of skill points this volleyball is worth
	 */
	public int getReward() {
		return reward;
	}

	/**
	 * Sets the reward value of the volleyball
	 * @param reward The new number of skill points for this volleyball
	 */
	public void setReward(int reward) {
		this.reward = reward;
	}
	
	/**
	 * Makes the volleyball fall downward in the room
	 * @param room The room in which the volleyball is falling
	 */
	public void fall(Room room) {
		int newY = getY() + 1;  // Volleyball falls downward (increase row)
	    //if the volleyball reaches the bottom of the room, it is removed
		if (newY >= room.getRows() - 1) {  // Use rows instead of cols for vertical movement.
	        room.removeEntity(this);
	    } else {
	        setPos(getX(), newY);
	    }
	}
	
	/**
	 * Handles the interaction between a player and the volleyball
	 * @param player The player interacting with the volleyball
	 */
	public void interact(Player player) {
		//if the player is at the same position as the volleyball
		if (this.getX() == player.getX() && this.getY() == player.getY()) {
			player.addSkillPoints(reward); //the player gains skill points
			player.setVolleyballsReceived(player.getVolleyballsReceived() + 1); //the player's volleyball collection count increases
			System.out.println("You received a volleyball! + "+ reward +" skill points."); //the player is notified of the reward
		}
	}
}
