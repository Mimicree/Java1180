// This class sets the stats and keeps track of the players information. 



public class Player { 
    private int x, y;
    private int health;
    private String name;
    private int gold;

    public Player(String name) {
        this.name = name;
        x = 0;
        y = 0;
        health = 100;
        gold = 0;
    }

    public void loseHealth(int amount) {
        health -= amount;
        if (health < 0) {
            health = 0;
        }
    }

   // private int randomPlayerHealth() {
    //    Random random = new Random();
    //    return 10 + random.nextInt(46); // Generate a random number between 10 and 35 (inclusive)
   // }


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

    // Methods to move, attack, and check health
    public void move(int newX, int newY) {
        this.x = newX;
        this.y = newY;
    }

    public int attack(Monster monster) {
        int damage = (int) (Math.random() * 10) + 1; // Random damage between 1 and 10
        monster.setHealth(monster.getHealth() - damage);
        return damage;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void useHealth(int amount) {
        this.health -= amount;
    }

    public void addGold(int amount) {
        this.gold += amount;
    }

    public Object getPosition() {
        return "(" + x + ", " + y + ")";
    }

    public int getGold() {
        return gold;
    }
}
