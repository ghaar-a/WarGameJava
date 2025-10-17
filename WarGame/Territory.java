// Territory.java
// Represents a territory in the game, encapsulating its properties.
// This class acts as a "struct" equivalent in Java using encapsulation.

public class Territory {
    private String name;          // Name of the territory
    private Player owner;         // Owner of the territory (reference to Player)
    private int troops;           // Number of troops stationed
    private Territory[] adjacent; // Array of adjacent territories (dynamic allocation via 'new')

    // Constructor for dynamic initialization (similar to malloc/calloc)
    public Territory(String name, int initialTroops) {
        this.name = name;
        this.troops = initialTroops;
        this.adjacent = new Territory[0]; // Initially no adjacents, can be expanded
        this.owner = null; // No owner initially
    }

    // Getter and setter methods for encapsulation
    public String getName() {
        return name;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public int getTroops() {
        return troops;
    }

    public void addTroops(int amount) {
        if (amount > 0) {
            this.troops += amount;
        }
    }

    public void removeTroops(int amount) {
        if (amount > 0 && this.troops >= amount) {
            this.troops -= amount;
        }
    }

    // Method to add adjacent territories (modular, reusable)
    public void addAdjacent(Territory... territories) {
        Territory[] newAdjacent = new Territory[adjacent.length + territories.length];
        System.arraycopy(adjacent, 0, newAdjacent, 0, adjacent.length);
        System.arraycopy(territories, 0, newAdjacent, adjacent.length, territories.length);
        this.adjacent = newAdjacent; // Reallocation and copy (simulating dynamic memory)
    }

    public Territory[] getAdjacent() {
        return adjacent;
    }

    // Checks if this territory is adjacent to another
    public boolean isAdjacent(Territory other) {
        for (Territory adj : adjacent) {
            if (adj == other) {
                return true;
            }
        }
        return false;
    }
}