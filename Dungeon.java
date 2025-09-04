//This is the class that initializes most of the actions in the dungeon. 



import java.util.Scanner;

public class Dungeon {
    private int size;
    private int[][] gold;
    private boolean[][] hasMonster;

    public Dungeon(int size) {
        this.size = size;
        gold = new int[size][size];
        hasMonster = new boolean[size][size];
        initializeGold();
        initializeMonsters();
    }

    private void initializeGold() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if ((i != 0 || j != 0) && (i != size - 1 || j != size - 1)) {
                    gold[i][j] = Math.random() < 0.4 ? (int) (Math.random() * 5) + 1 : 0; // 40% chance of gold in a room, random amount between 1 and 5
                } else {
                    gold[i][j] = 0;
                }
            }
        }
    }

    private void initializeMonsters() {
        int monsterCount = (size * size) / 6;
        int monstersPlaced = 0;

        while (monstersPlaced < monsterCount) {
            int i = (int) (Math.random() * size);
            int j = (int) (Math.random() * size);

            if ((i != 0 || j != 0) && !hasMonster[i][j]) {
                hasMonster[i][j] = true;
                monstersPlaced++;
            }
        }
    }


    
        public int getGold(int x, int y) {
            return gold[x][y];
        }
    
        public void setGold(int x, int y, int amount) {
            gold[x][y] = amount;
        }
    
        public boolean hasMonster(int x, int y) {
            return hasMonster[x][y];
        }
    
        public void setMonster(int x, int y, boolean present) {
            hasMonster[x][y] = present;
        }
    
      
    
    
        public void movePlayer(Player player, String direction, Scanner scanner) {
            int x = player.getX();
            int y = player.getY();
            int newX = x;
            int newY = y;
        
            switch (direction.toLowerCase()) {
                case "north":
                    newX = x - 1;
                    break;
                case "south":
                    newX = x + 1;
                    break;
                case "east":
                    newY = y + 1;
                    break;
                case "west":
                    newY = y - 1;
                    break;
            }
        
            boolean validMove = isValidPosition(newX, newY);
            if (validMove) {
                player.setX(newX);
                player.setY(newY);
                player.loseHealth(2);
        System.out.println("You lost 2 health for moving. Current health: " + player.getHealth());
                if (hasMonster(newX, newY)) {
                    boolean defeatedMonster = combat(player, newX, newY, scanner);
                    if (defeatedMonster) {
                        // Looting the room after defeating the monster
                        int goldInRoom = getGold(newX, newY) + (int) (Math.random() * 10) + 1; // Add a random amount between 1 and 10 after defeating a monster
        
                        if (goldInRoom > 0) {
                            System.out.println("You found " + goldInRoom + " gold in the room!");
                            player.addGold(goldInRoom);
                            setGold(newX, newY, 0);
                        }
                    }
                }
            } else {
                System.out.println("You cannot move in that direction. Try another one.");
            }
        }
        


    public boolean combat(Player player, int monsterX, int monsterY, Scanner scanner) {
        Monster monster = new Monster("Monster", monsterX, monsterY); // 
        System.out.println("You encountered a " + monster.getName() + "!");

        while (player.isAlive() && monster.isAlive()) {
            System.out.print("Do you Attack? (y/n) ");
            String attackChoice = scanner.nextLine();
            
            if (attackChoice.equalsIgnoreCase("y")) {
                int playerDamage = player.attack(monster);
                System.out.println("You attacked the monster and dealt " + playerDamage + " damage!");
            
           
            
            if (monster.isAlive()) {
                
                int monsterDamage = monster.attack(player);
                System.out.println("The monster attacked you and dealt " + monsterDamage + " damage!");
                }
                System.out.println("Your current health: " + player.getHealth());
            System.out.println("Monster's current health: " + monster.getHealth());
            }
            
            if (attackChoice.equalsIgnoreCase("n")) {
                System.out.println("You chose to run away from the monster.");
                break; // Break the loop and end combat
            }

        }
        if (player.isAlive()) {
            if (monster.isAlive()) {
                setMonster(monsterX, monsterY, false);
                return false;
            } else {
                System.out.println("You defeated the monster!");
                setMonster(monsterX, monsterY, false);
                return true;
            }
        } else {
            System.out.println("The creature dealt you a mighty blow.");
            return false;
        }
    }
    

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size;
    }

    public int countMonstersNearby(Player player) {
        int count = 0;
        int x = player.getX();
        int y = player.getY();
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for (int[] direction : directions) {
            int newX = x + direction[0];
            int newY = y + direction[1];
            if (isValidPosition(newX, newY) && hasMonster(newX, newY)) {
                count++;
            }
        }

        return count;
    }

    public boolean hasReachedExit(Player player) {
        int x = player.getX();
        int y = player.getY();
        return x == size - 1 && y == size - 1;
    }

   
}
