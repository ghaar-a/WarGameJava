// ConquerTerritoriesMission.java
// Represents a mission to conquer a specific number of territories.

public class ConquerTerritoriesMission implements Mission {
    private int targetTerritories; // Number of territories to conquer

    /**
     * Constructor for the mission.
     * @param target The number of territories the player must conquer
     */
    public ConquerTerritoriesMission(int target) {
        this.targetTerritories = target;
    }

    /**
     * Checks if the player has completed the mission.
     * @param player The player to check
     * @return true if the player controls at least the target number of territories
     */
    @Override
    public boolean isCompleted(Player player) {
        return player.getTerritories().size() >= targetTerritories;
    }
}