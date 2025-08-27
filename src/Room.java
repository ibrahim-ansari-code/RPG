import java.util.ArrayList;
import java.util.List;

/**
 * Represents a game room that contains entities and manages their positions
 */
public class Room {
    private char[][] pos;           
    private List<Entity> entities;  // not in UML
    private int rows;
    private int cols;

    
    /**
     * Creates a new room with specified dimensions
     * @param rows The number of rows in the room
     * @param cols The number of columns in the room
     */
    public Room(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        pos = new char[rows][cols];
        entities = new ArrayList<>();
        displayRoom();
    }
    
    /**
     * Gets the number of rows in the room
     * @return The number of rows
     */
    public int getRows() {
    	return rows;
    }
    
    /**
     * Gets the number of columns in the room
     * @return The number of columns
     */
    public int getCols() {
    	return cols;
    }

    
    /**
     * Gets all entities in the room
     * @return List of all entities
     */
    public List<Entity> getEntities() {
        return entities;
    }
    
    /**
     * Adds a new entity to the room
     * @param e The entity to add
     */
    //not in UML
    public void addEntity(Entity e) {
            entities.add(e);
    }
    
    /**
     * Removes an entity from the room
     * @param e The entity to remove
     */
    //not in UML
    public void removeEntity(Entity e) {
        entities.remove(e);
    }

    /**
     * Initializes the room layout with walls on the boundaries
     */
    private void displayRoom() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // Put walls on the boundary, otherwise ' ' (space) inside
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    pos[i][j] = '#';
                } else {
                    pos[i][j] = ' ';
                }
            }
        }
    }
    
    /**
     * Gets the entity at a specific position in the room
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return The entity at the specified position, or null if no entity exists
     */
    //not in UML
    public Entity getEntityAt(int x, int y) {
        for (Entity e : entities) {
            if (e.getX() == x && e.getY() == y) {
                return e;
            }
        }
        return null;
    }
    
    

    /**
     * Updates the room display by:
     */
    public void updateRoom() {
        // Clear the grid to default
        displayRoom();

        // for loop to place entities in their current positions
        for (Entity e : entities) {
            int ex = e.getX();
            int ey = e.getY();
            // Basic bounds check
            if (ex >= 0 && ex < cols && ey >= 0 && ey < rows) {
                pos[ey][ex] = e.getSymbol(); //places the entity in the correct position
            }
        }

        // Print out the room again
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(pos[i][j]);
            }
            System.out.println();
        }
    }



    /**
     * Gets all entities adjacent to a specific position
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return List of entities adjacent to the specified position (up, down, left, right)
     */
    public List<Entity> getAdjacentEntities(int x, int y) {
        List<Entity> adj = new ArrayList<>();
        //for loop for all entities in the room
        for (Entity e : entities) {
            int ex = e.getX();
            int ey = e.getY();
            //if the entity is adjacent to the entity at the specified position
            if ((ex == x && (ey == y - 1 || ey == y + 1)) || (ey == y && (ex == x - 1 || ex == x + 1))) {
                adj.add(e); //then it is added to the arraylist
            }
        }
        return adj;
    }

}
