import java.util.Scanner;
/**
 * Represents a door in the game that requires a certain number of skill points to unlock
 */
public class Door extends Entity {
	private int requiredPoints;
	
	/**
	 * Creates a new door with specified position, symbol, and required skill points
	 * @param x The x-coordinate of the door
	 * @param y The y-coordinate of the door
	 * @param symbol The character symbol representing the door
	 * @param requiredPoints The minimum number of skill points needed to unlock the door
	 */
	public Door(int x, int y, char symbol, int requiredPoints) {
		super(x, y, symbol);
		this.requiredPoints = requiredPoints;
	}
	
	/**
	 * Gets the required number of skill points to unlock the door
	 * @return The minimum number of skill points needed
	 */
	public int getRequiredPoints() {
		return requiredPoints;
	}

	/**
	 * Sets the required number of skill points to unlock the door
	 * @param requiredPoints The new minimum number of skill points needed
	 */
	public void setRequiredPoints(int requiredPoints) {
		this.requiredPoints = requiredPoints;
	}
	
	/**
	 * Handles the interaction between a player and the door
	 * @param player The player interacting with the door
	 */
	public void interact(Player player) {
		// Check if player has enough skill points to unlock the door
		if (player.getSkillPoints() >= requiredPoints) {
			System.out.print("Door unlocked! Would you like to proceed to the Boss Room(1) or try get more skillpoint?(2) ");
			Scanner s = new Scanner(System.in);
			int choice = s.nextInt();
			
			//if the player chooses to proceed to the boss room
			if (choice == 1) {
				player.setInLockerRoom(false);  // Player chooses to proceed to boss room
			} else if (choice == 2) {
				return;  // Player chooses to continue collecting points
			}
		} else {
			// Player doesn't have enough points
			System.out.println("You need at least " + requiredPoints + " points to unlock this door. Currently: " + player.getSkillPoints());
		}
	}
}
