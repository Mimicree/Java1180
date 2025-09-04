import java.util.Random;

//This class sets and keeps track of the monster incounters information.



public class Monster {
    private int x, y;
    private int health;
    private String name;

    public Monster(String name, int x, int y) {
        this.name = randomMonsterName();
        this.x = x;
        this.y = y;
        this.health = randomMonsterHealth();
    }

    private String randomMonsterName() {
        String[] monsterNames = {"Mimic", "Goblin", "Kobold", "Hobgoblin", "Spider", "Rat"};
        int randomIndex = new Random().nextInt(monsterNames.length);
        return monsterNames[randomIndex];
    }

    private int randomMonsterHealth() {
        Random random = new Random();
        return 10 + random.nextInt(26); // Generate a random number between 10 and 35 (inclusive)
    }


    // Getters and setters for x, y, health, and name
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Methods to attack and check health
    public int attack(Player player) {
        int damage = (int) (Math.random() * 5) + 1; // Random damage between 1 and 5
        player.setHealth(player.getHealth() - damage);
        return damage;
    }

    public boolean isAlive() {
        return health > 0;
    }
}
