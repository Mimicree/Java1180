// Main.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class InventoryMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Character> characters = new ArrayList<>();


        

        while (true) {
            try{
            // Display menu and get user choice
            System.out.println("1. Create a character");
            System.out.println("2. Character adds an item");
            System.out.println("3. Character drops an item");
            System.out.println("4. Character sells an item to a vendor");
            System.out.println("5. Character sells an item to another character");
            System.out.println("6. List characters");
            System.out.println("7. List a character's inventory by value");
            System.out.println("8. List all characters' inventories by value");
            System.out.println("9. Quit");
            System.out.print("What would you like to do? ");
            int userChoice = scanner.nextInt();
            scanner.nextLine(); // move on to end nextInt()
            System.out.println(); //added new lines throughout to make the input/output more readable.

            switch (userChoice) {
               
                case 1:
                    // Add a character
                    System.out.print("What is the character's name? ");
                    String characterName = scanner.nextLine();

                    if (characters.stream().anyMatch(c -> c.getName().equalsIgnoreCase(characterName))) {
                        System.out.println("Error: a character with that name already exists.");
                        System.out.println();
                    } else {
                        System.out.print("How many credits does the character have? ");
                        int characterCredits = scanner.nextInt();
                        scanner.nextLine(); // move on to end nextInt()

                        characters.add(new Character(characterName, characterCredits));
                        System.out.println(characterName + " added");
                        System.out.println();
                    }
                    System.out.println();
                    break;

               
                case 2:
                    // Character adds an item
                    System.out.print("Which character is adding the item? ");
                    String charName = scanner.nextLine();
                    Character character = findCharacter(characters, charName);

                    if (character != null) {
                        System.out.print("What is the name of the item? ");
                        String itemName = scanner.nextLine();
                        System.out.print("What is the item's value? ");
                        int itemValue = scanner.nextInt();

                        character.addItem(itemName, itemValue);
                        System.out.println(charName + " has acquired " + itemName);
                        System.out.println();
                    } else {
                        System.out.println("Error: no character with that name exists.");
                        System.out.println();
                    }
                    System.out.println();
                    break;
               
                case 3:
                    // Character drops an item
                    System.out.print("Enter character name: ");
                    String droppingCharName = scanner.nextLine();
                    Character droppingCharacter = findCharacter(characters, droppingCharName);

                    if (droppingCharacter != null) {
                        System.out.print("Enter item name: ");
                        String itemToDrop = scanner.nextLine();

                        if (droppingCharacter.dropItem(itemToDrop)) {
                            System.out.println(droppingCharName + " has dropped " + itemToDrop);
                            System.out.println();
                        } else {
                            System.out.println(droppingCharName + " could not drop " + itemToDrop);
                            System.out.println();
                        }
                    } else {
                        System.out.println("Error: no character with that name exists.");
                    }
                    System.out.println();
                    break;
               
                case 4:
                    // Character sells an item to a vendor
                    System.out.print("Which character is selling the item? ");
                    String sellingCharName = scanner.nextLine();
                    Character sellingCharacter = findCharacter(characters, sellingCharName);

                    if (sellingCharacter != null) {
                        System.out.print("Enter item name: ");
                        String itemToSell = scanner.nextLine();

                        if (sellingCharacter.sellItemToVendor(itemToSell)) {
                            System.out.println(sellingCharName);
                            System.out.println();




                            System.out.println(sellingCharName + " has sold " + itemToSell + " to a vendor");
                            System.out.println();
                        } else {
                            System.out.println(sellingCharName + " could not sell " + itemToSell + " to a vendor");
                            System.out.println();
                        }
                    } else {
                        System.out.println("Error: no character with that name exists.");
                    }
                    System.out.println();
                    break;
                
                case 5:
                    // Character sells an item to another character
                    System.out.print("Which character is selling the item? ");
                    String sellerName = scanner.nextLine();
                    Character seller = findCharacter(characters, sellerName);

                    if (seller != null) {
                        System.out.print("Which character is buying the item? ");
                        String buyerName = scanner.nextLine();
                        Character buyer = findCharacter(characters, buyerName);

                        if (buyer != null) {
                            System.out.print("What is the name of the item? ");
                            String itemToTransfer = scanner.nextLine();

                            if (seller.sellItemToCharacter(itemToTransfer, buyer)) {
                                System.out.println(sellerName + " has sold " + itemToTransfer + " to " + buyerName);
                                System.out.println();
                            } else {
                                System.out.println(sellerName + " could not sell " + itemToTransfer + " to " + buyerName);
                                System.out.println();
                            }
                        } else {
                            System.out.println("Error: Buyer character not found.");
                            System.out.println();
                        }
                    } else {
                        System.out.println("Error: Seller character not found.");
                    }
                    System.out.println();
                    break;
                
                case 6:
                    // List all characters and their credits
                    characters.forEach(System.out::println);
                    System.out.println();
                    break;
                
                case 7:
                    // List a character's inventory by value
                    System.out.print("Which character's inventory would you like to list? ");
                    String characterName2 = scanner.nextLine();

                    boolean foundCharacter2 = false;
                        for (Character c : characters) {
                            if (c.getName().equals(characterName2)) {
                            foundCharacter2 = true;
                            List<ItemOptions> cInventory2 = c.getItems();
                                if (cInventory2.isEmpty()) {
                                System.out.println(characterName2 + " has no items.");
                                System.out.println();
                            } else {
                                Collections.sort(cInventory2, (item1, item2) -> item2.getValue() - item1.getValue()); // Updated
                                System.out.println(characterName2 + "'s items:");
                                cInventory2.forEach(System.out::println);
                            }
                            System.out.println();
                            break;
                            }
                        }
                            if (!foundCharacter2) {
                            System.out.println("Error: no character with that name exists.");
                            System.out.println();
                            }
                            break;
                
                case 8:
                    // List all characters' item inventories
                    for (Character c : characters) {
                        System.out.println(c);
                        
                        List<ItemOptions> cInventory = c.getItems();
                        if(cInventory.isEmpty()) {
                            System.out.println("has no items.");
                        }
                        else {
                        Collections.sort(cInventory, (item1, item2) -> item2.getValue() - item1.getValue());
                        cInventory.forEach(System.out::println);
                        }
                        System.out.println();
                    }
                    break;
               
                case 9:
                    // Exit program
                    scanner.close();
                    System.out.println("Goodbye.");
                    System.exit(0);
                    break;
                }
            }
            catch (InputMismatchException e) {
                System.out.println("Invalid input. Please choose a valid option.");
                scanner.nextLine(); // Consume invalid input and move on
            }
        }
    }

    

    // Helper function to find a character by name
    private static Character findCharacter(List<Character> characters, String name) {
        return characters.stream()
                .filter(character -> character.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}