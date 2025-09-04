//I added an aspect for the extrad credit of looting gold in the rooms and after killing random monsters.
//I gave the monster random names and health. 

// This is the main method that starts the dungeon and prompts the user. I did not have a group I did this all myself. 

import java.util.Scanner;

public class DungeonGameTP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("What is your name, heroic adventurer? ");
        String playerName = scanner.nextLine();

        System.out.print("How wide of a dungeon do you want to face (5-10)? ");
        int dungeonSize = scanner.nextInt();
        scanner.nextLine();

        while (dungeonSize < 5 || dungeonSize > 10) {
            System.out.print("That is not a valid dungeon size!\nHow wide of a dungeon do you want to face (5-10)? ");
            dungeonSize = scanner.nextInt();
            scanner.nextLine();
        }

        Player player = new Player(playerName);
        Dungeon dungeon = new Dungeon(dungeonSize);

        while (player.getHealth() > 0 && !dungeon.hasReachedExit(player)) {
            System.out.println(player.getName() + ", you are currently at position: " + player.getPosition());
            System.out.println("You smell " + dungeon.countMonstersNearby(player) + " monsters nearby.");
            System.out.print("Which way do you want to go (North, South, East, West, Check)? ");
            String direction = scanner.nextLine();
            if (direction.equalsIgnoreCase("Check")) {
                System.out.println("Health: " + player.getHealth());
                System.out.println("Gold: " + player.getGold());
            } else {
                dungeon.movePlayer(player, direction, scanner);
            }
        }

        if (player.getHealth() > 0) {
            System.out.println("You have survived the dungeon!!");
            System.out.println("Gold collected: " + player.getGold());
        } else {
            System.out.println("You have died in the dungeon. RIP " + playerName);
        }
        scanner.close(); 
    }
}
