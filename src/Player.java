public class Player extends Entity {
    private int skillPoints;
    private boolean gameOver;
    private boolean inLockerRoom;
    private boolean dead; 
    private int volleyballsReceived; 

    /**
     * Constructor for creating a new Player
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param symbol character representation of the player
     */
    public Player(int x, int y, char symbol) {
        super(x, y, symbol);
        this.skillPoints = 0;
        this.gameOver = false;
        this.inLockerRoom = true; // starts in locker room
        this.dead = false;
        this.volleyballsReceived = 0;
    }

    /**
     * Sets the number of volleyballs the player has received
     * @param volleyballsReceived the new count of volleyballs
     * @return void
     */
    public void setVolleyballsReceived(int volleyballsReceived) {
		this.volleyballsReceived = volleyballsReceived;
	}

    /**
     * Gets the current skill points of the player
     * @return the player's skill points
     */
	public int getSkillPoints() {
        return skillPoints;
    }

    public void addSkillPoints(int points) {
        this.skillPoints += points;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public boolean isInLockerRoom() {
        return inLockerRoom;
    }

    public void setInLockerRoom(boolean inLockerRoom) {
        this.inLockerRoom = inLockerRoom;
    }

    public boolean isDead() {
        return dead;
    }

    public void setDead(boolean dead) {
        this.dead = dead;
    }

    public int getVolleyballsReceived() {
        return volleyballsReceived;
    }

    public void incrementVolleyballsReceived() {
        this.volleyballsReceived++;
    }

    /**
     * Moves the player in the specified direction within the given room
     * @param direction the direction to move (W/A/S/D)
     * @param room the current room the player is in
     * @return void
     */
    public void move(String direction, Room room) {
        int newX = getX();
        int newY = getY();

        // Switch statement to handle different movement directions
        switch(direction.toUpperCase()) {
        case "W": 
        	// Check if player can move up (only in locker room)
        	if (this.isInLockerRoom()) {
        		newY = getY() - 1; 
        	} else {
        		System.out.println("You can only move horizontally in this room");
        	}
        break;
        case "S": 
        	if (this.isInLockerRoom()) {
        		newY = getY() + 1; 
        	} else {
        		System.out.println("You can only move horizontally in this room");
        	}
        break;
        
        case "A": 
        	newX = getX() - 1; 
        break;
        
        case "D": 
        	newX = getX() + 1; 
        break;
        
        default: 
        	System.out.println("You've entered a wrong command. Please try again: ");
    }

        // Ensure player stays within room boundaries using if statements
        if(newX <= 0) {
            newX = 1;
        }
        if(newX >= room.getCols() - 1) {
            newX = room.getCols() - 2;
        }
        if(newY <= 0) {
            newY = 1;
        }
        if(newY >= room.getRows() - 1) {
            newY = room.getRows() - 2;
        }

        // Check for obstacles in the path
        Entity obstacle = room.getEntityAt(newX, newY);
        if (obstacle != null && !(obstacle instanceof Volleyball)) {
        	System.out.println("You cannot move there.\n ");
            return;  // Cancel movement if blocked by non-volleyball obstacle
        }

        setPos(newX, newY);
    }

    /**
     * Handles interaction with another player 
     * @param p the player to interact with
     * @return void
     */
    @Override
    public void interact(Player p) {

    }
}
