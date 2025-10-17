// Game.java
// Main class of the game, managing overall logic, attacks, and victory conditions.
// Strongly commented for understanding and maintenance.

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Representa o jogo principal, responsável por:
 * - Gerenciar jogadores e territórios
 * - Coordenar ataques
 * - Verificar condições de vitória
 */
public class Game {

    // ===============================
    // ATTRIBUTES
    // ===============================

    private List<Player> players;           // List of active players
    private List<Territory> allTerritories; // List of all game territories
    private Random random;                  // Random number generator for dice rolls

    // ===============================
    // CONSTRUCTOR
    // ===============================

    /**
     * Default constructor: initializes lists and random number generator.
     */
    public Game() {
        players = new ArrayList<>();
        allTerritories = new ArrayList<>();
        random = new Random();
    }

    // ===============================
    // SETUP METHODS
    // ===============================

    /**
     * Adds a player to the game’s player list.
     * @param player Player instance
     */
    public void addPlayer(Player player) {
        players.add(player);
    }

    /**
     * Adds a territory to the game’s map.
     * @param territory Territory instance
     */
    public void addTerritory(Territory territory) {
        allTerritories.add(territory);
    }

    /**
     * Initializes the game by distributing territories among players and
     * assigning initial troops.
     * @param initialTroopsPerTerritory Number of troops initially assigned to each territory
     */
    public void initialize(int initialTroopsPerTerritory) {
        int territoriesPerPlayer = allTerritories.size() / players.size();
        int index = 0;

        // Distribute territories and troops
        for (Player p : players) {
            for (int i = 0; i < territoriesPerPlayer && index < allTerritories.size(); i++) {
                Territory t = allTerritories.get(index++);
                p.addTerritory(t);
                t.addTroops(initialTroopsPerTerritory);
            }
            // Assign sample mission (can be randomized futuramente)
            p.assignMission(new ConquerTerritoriesMission(territoriesPerPlayer + 2));
        }
    }
}

    // ===============================
    // COMBAT LOGIC
    // ===============================

