// Player.java
// Represents a player in the game, managing their territories and missions.

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Territory> territories; // Dynamic list for territories (ArrayList for scalability)
    private Mission mission;             // Assigned mission
    private boolean active;              // Whether the player is still in the game

    public Player(String name) {
        this.name = name;
        this.territories = new ArrayList<>(); // Dynamic allocation
        this.active = true;
    }

    public String getName() {
        return name;
    }

    public void addTerritory(Territory territory) {
        if (!territories.contains(territory)) {
            territories.add(territory);
            territory.setOwner(this);
        }
    }

    public void removeTerritory(Territory territory) {
        if (territories.contains(territory)) { // Validação extra
            territories.remove(territory);
            territory.setOwner(null);
            if (territories.isEmpty()) { // Check after removal
                active = false; // Player eliminated if no territories left
            }
        }
    }

    public List<Territory> getTerritories() {
        return new ArrayList<>(territories); // Return copy for encapsulation
    }

    public int getTotalTroops() {
        int total = 0;
        for (Territory t : territories) {
            total += t.getTroops();
        }
        return total;
    }

    public void assignMission(Mission mission) {
        this.mission = mission;
    }

    public boolean hasCompletedMission() {
        return mission != null && mission.isCompleted(this);
    }

    public boolean isActive() {
        return active;
    }
}