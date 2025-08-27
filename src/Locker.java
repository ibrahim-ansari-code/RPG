import java.util.*;
/**
 * Represents a locker in the game that can contain rewards or traps
 */
public class Locker extends Entity {
    private boolean isOpened;
    private int reward;

    /**
     * Creates a new locker with specified position, symbol, and reward value
     * @param x The x-coordinate of the locker
     * @param y The y-coordinate of the locker
     * @param symbol The character symbol representing the locker
     * @param reward The number of skill points this locker contains
     */
    public Locker(int x, int y, char symbol, int reward) {
        super(x, y, symbol);
        this.reward = reward;
        this.isOpened = false;
    }
    
    /**
     * Gets the reward value of the locker
     * @return The number of skill points this locker contains
     */
    public int getReward() {
        return reward;
    }

    /**
     * Sets the reward value of the locker
     * @param reward The new number of skill points for this locker
     */
    public void setReward(int reward) {
        this.reward = reward;
    }
    
    /**
     * Checks if the locker has been opened
     * @return true if the locker is opened, false otherwise
     */
    public boolean isOpened() {
        return isOpened;
    }

    /**
     * Sets the opened state of the locker
     * @param isOpened The new opened state of the locker
     */
    public void setOpened(boolean isOpened) {
        this.isOpened = isOpened;
    }

    /**
     * Handles the interaction between a player and the locker
     * If the locker is already opened, displays a message
     * @param player The player interacting with the locker
     */
    @Override
    public void interact(Player player) {
        // Check if locker hasn't been opened yet
        if (!isOpened) {
            this.isOpened = true;
            Random rand = new Random();
            int luck = rand.nextInt(4);
            
            // 75% chance of getting reward (luck >= 1)
            if (luck >= 1) {
                this.setSymbol('X');
                System.out.print("\u001B[32m"); // Set text color to green
                player.addSkillPoints(reward);
                System.out.println("You opened a locker and gained " + reward + " points!\u001B[0m"); // Reset color at end
            }
            // 25% chance of getting glitter bomb (luck == 0)
            else {
                this.setSymbol('*');
                player.addSkillPoints(-2); //you lose a point when there is a bomb inside the locker
                System.out.print("\u001B[31m"); // Set text color to red
                System.out.println("You've met your fate, someone planted a Glitter Bomb in this locker. It explodes infront of you, hurting you in the process.");
                System.out.println("- 2 Skill points. \u001B[0m");
                
                // Check if player's skill points went negative
                if (player.getSkillPoints() < 0) {
                    System.out.print("\u001B[31m"); // Set text color to red
                    System.out.println("Your volleyball skills have fallen too low. Mr K has deem you to be unworthy to continue. Game Over.\u001B[0m");
                    player.setDead(true);
                }
            }
        } else {
            System.out.println("This locker is already opened.");
        }
    }
}