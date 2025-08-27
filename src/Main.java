import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;
        
        // --- Tutorial ---
        
        System.out.println("Welcome to the game!");
        System.out.println("You are a volleyball player trying be become Mr.K's diciple!");
        System.out.println("You will be moving around a locker room and a boss room to win!");
        System.out.println("You will be able to move around using the WASD keys and interact with entities using the I key.");
        
        
        System.out.print("Press (1) to start: ");
        String response = scanner.nextLine();
        while (!response.equals("1")) {
        	System.out.print("Please enter (1) to begin: ");
        	response = scanner.nextLine();
        }
        //handle later
        
        while (playAgain) {
            // --- Set up the Locker Room ---
            Player player = new Player(5, 5, 'P'); // starting position inside the room
            player.setInLockerRoom(true);
            
            // Create a room with borders. (Width x Height)
            Room lockerRoom = new Room(10, 10);
            lockerRoom.addEntity(player);
            
            // Add Lockers on left and right sides.
            for (int i = 2; i < lockerRoom.getRows() - 2; i++) {
                Locker lockerLeft = new Locker(1, i, '?', 2);
                Locker lockerRight = new Locker(lockerRoom.getCols() - 2, i, '?', 3);
                lockerRoom.addEntity(lockerLeft);
                lockerRoom.addEntity(lockerRight);
            }
            
            // Add a Door near the top center (inside border).
            int doorX = lockerRoom.getCols() / 2;
            Door door = new Door(doorX, 1, 'D', 10);
            lockerRoom.addEntity(door);
            
            // --- Locker Room Loop ---
            System.out.println("- - - - - - - - - - -");
            System.out.println("Welcome to the locker room");
            System.out.println("Hint Beware of the Glitter bombs hidden in some of the lockers.");
            System.out.println("To enter to the final room, you must reach the requirement of the door. That's all I can say. Good luck.");
            System.out.println("- - - - - - - - - - -");
            while (player.isInLockerRoom() && !(player.isDead())) {
                lockerRoom.updateRoom();
                System.out.println("Skill Points: " + player.getSkillPoints());
                System.out.print("Enter command (W/A/S/D to move, I to interact): ");
                String input = scanner.nextLine().toUpperCase();
                
                while ( !(input.equals("W") || input.equals("A") || input.equals("S") || input.equals("D") || input.equals("I") )) {
                	System.out.print("Wrong command. Please Enter command (W/A/S/D to move, I to interact): "); 
                	input = scanner.nextLine().toUpperCase();
                }
                	
                System.out.println();
              
                
                if (input.equals("W") || input.equals("A") || input.equals("S") || input.equals("D")) {
                    player.move(input, lockerRoom);
                } else if (input.equals("I")) {
                    // Interact with adjacent entities.
                    ArrayList<Entity> adj = new ArrayList<>(lockerRoom.getAdjacentEntities(player.getX(), player.getY()));
                    for (Entity e : adj) {
                        e.interact(player);
                    }
                }
            }
            
            if (player.isDead()) {
            	lockerRoom.updateRoom();
                System.out.println("Game Over. Thanks for playing!");
                System.out.print("Play again? (Y/N): ");
                String again = scanner.nextLine();
                if (again.equalsIgnoreCase("Y")) {
                    return;
                } else {
                	playAgain = false;
                }
                break;
            }
            
            
            // add choice to play again
            
            // --- Transition to Boss Room ---
            Room bossRoom = new Room(10, 10);
            
            // Create Mr.K and add him to the Boss Room.
            MRK mrk = new MRK(bossRoom.getCols() / 2, 1, 'K', 20);
            
            bossRoom.addEntity(mrk);
            
            // Reposition player near the bottom center.
            player.setPos(bossRoom.getCols() / 2, bossRoom.getRows() - 2);
            System.out.println(bossRoom.getRows() - 2);
            bossRoom.addEntity(player);
            
            
            // --- Boss Room Loop ---
            System.out.println("\n- - - - - - - - - - -");
            System.out.println("Entering Boss Room...");
            mrk.interact(player);
            System.out.println("- - - - - - - - - - -\n");
            
            while (!(player.isDead())) {
            	System.out.println("\n------------------------------------------");
                bossRoom.updateRoom();
                System.out.println("Skill Points: " + player.getSkillPoints());
                System.out.println("Volleyballs Received: " + player.getVolleyballsReceived());
                
                // Check victory condition first
                ArrayList<Entity> currentEntities = new ArrayList<>(bossRoom.getEntities());
                boolean volleyballFound = false;
                
                for (Entity e : currentEntities) {
                	if (e instanceof Volleyball) {
                		volleyballFound = true;
                        break;
                    }
                }
                if (!volleyballFound && mrk.getNumThrown() == mrk.getTotalBall()) {
                	if (player.getVolleyballsReceived() >= 0.6 * mrk.getTotalBall()) {
                		System.out.print("\u001B[32m"); // Set text color to green
                		System.out.println("<<Boss Mr.K Challenge COMPLETED! >>");
                        System.out.println("You caught enough volleyballs! Mr. K looks at you with amazement and makes you his diciple.\u001B[0m");
                    } else {
                    	System.out.print("\u001B[31m"); // Set text color to red
                    	System.out.println("You did not reach the goal. You've failed MrK's Challenge. Better luck next time. \u001B[0m");
                    } 
                	System.out.println("\n------------------------------------------");
                	player.setDead(true);
                	break;
                }
                

                //Gameplay
                System.out.print("Enter command (W/A/S/D to move): ");
                String input = scanner.nextLine().toUpperCase();
                if (input.equals("W") || input.equals("A") || input.equals("S") || input.equals("D")) {
                    player.move(input, bossRoom);
                    // Mr.K moves and throws a volleyball.
                    mrk.move(bossRoom);
                    mrk.throwVolleyball(bossRoom);
                    // Process all volleyballs in the room.
                    for (Entity e : currentEntities) {
                    	if (e instanceof Volleyball) {
                    	    Volleyball vb = (Volleyball) e;
                    	    vb.fall(bossRoom);
                    	    if (vb.getX() == player.getX() && vb.getY() == player.getY()) {
                    	        vb.interact(player);
                    	        bossRoom.removeEntity(vb);
                    	    }
                    	}
                    }
                }
                
                
                System.out.println("\n------------------------------------------");
            }
            
            System.out.println("\n- - - - - - - - - - -");
            System.out.println("Final Skill Points: " + player.getSkillPoints());
            System.out.println("Total Volleyballs Received: " + player.getVolleyballsReceived());
            System.out.println("- - - - - - - - - - -\n");
            
            
            System.out.print("Play again? (Y/N): ");
            String again = scanner.nextLine().toUpperCase();
            while (!(again.equals("Y") || again.equals("N"))) {
            	System.out.print("Wrong command Play again? (Y/N): ");
            	again = scanner.nextLine().toUpperCase();
            }
            if (!again.equals("Y")) {
                playAgain = false;
            }
        }
        
        System.out.println("Thank you for playing!");
    }
}
