package org.gaurang.lld.snake_ladder.Entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Board {

    private final int size;
    private HashMap<Integer, Snake> snakeHashMap = new HashMap<>();
    private HashMap<Integer, Ladder> ladderHashMap = new HashMap<>();
    private List<Player> players = new ArrayList<>();

    public Board(int size) {
        this.size = size;
        generateRandomSnakesAndLadders();
    }

    /**
     * Generates random snakes (3-5) and ladders (3-5) on the board
     * SIMPLIFIED for clarity
     */
    private void generateRandomSnakesAndLadders() {
        Random random = new Random();
        Set<Integer> occupiedPositions = new HashSet<>();
        
        // Generate FEWER snakes (3-5 only)
        int numberOfSnakes = random.nextInt(3) + 3; // 3-5 snakes
        int generatedSnakes = 0;
        int attempts = 0;
        
        while (generatedSnakes < numberOfSnakes && attempts < 100) {
            attempts++;
            
            // Snake head between 50-85
            int head = random.nextInt(36) + 50; // 50-85
            
            // Snake drops 15-30 positions
            int drop = random.nextInt(16) + 15;
            int tail = head - drop;
            
            if (tail < 1 || head <= tail) {
                continue;
            }
            
            // Check if positions are free
            if (!occupiedPositions.contains(head) && !occupiedPositions.contains(tail)) {
                snakeHashMap.put(head, new Snake(head, tail));
                occupiedPositions.add(head);
                occupiedPositions.add(tail);
                generatedSnakes++;
                System.out.println("Snake: " + head + "→" + tail);
            }
        }
        
        System.out.println("\nTotal snakes: " + generatedSnakes);
        
        // Generate FEWER ladders (3-5 only)
        int numberOfLadders = random.nextInt(3) + 3; // 3-5 ladders
        int generatedLadders = 0;
        attempts = 0;
        
        while (generatedLadders < numberOfLadders && attempts < 100) {
            attempts++;
            
            // Ladder starts between 25-60
            int start = random.nextInt(36) + 25; // 25-60
            
            // Ladder climbs 15-30 positions
            int climb = random.nextInt(16) + 15;
            int end = start + climb;
            
            if (end > 90 || end <= start) {
                continue;
            }
            
            // Check if positions are free
            if (!occupiedPositions.contains(start) && !occupiedPositions.contains(end)) {
                ladderHashMap.put(start, new Ladder(start, end));
                occupiedPositions.add(start);
                occupiedPositions.add(end);
                generatedLadders++;
                System.out.println("Ladder: " + start + "→" + end);
            }
        }
        
        System.out.println("Total ladders: " + generatedLadders);
    }

    public int getSize() {
        return size;
    }

    public HashMap<Integer, Snake> getSnakeHashMap() {
        return snakeHashMap;
    }

    public void setSnakeHashMap(HashMap<Integer, Snake> snakeHashMap) {
        this.snakeHashMap = snakeHashMap;
    }

    public HashMap<Integer, Ladder> getLadderHashMap() {
        return ladderHashMap;
    }

    public void setLadderHashMap(HashMap<Integer, Ladder> ladderHashMap) {
        this.ladderHashMap = ladderHashMap;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public int getFinalPosition(int tentativePosition) {
        HashMap<Integer, Snake> snakeMap = this.getSnakeHashMap();
        HashMap<Integer, Ladder> ladderMap = this.getLadderHashMap();
        
        if (snakeMap.containsKey(tentativePosition)) {
            tentativePosition = snakeMap.get(tentativePosition).getTail();
            tentativePosition = getFinalPosition(tentativePosition);
            return tentativePosition;
        } else if (ladderMap.containsKey(tentativePosition)) {
            tentativePosition = ladderMap.get(tentativePosition).getEnd();
            tentativePosition = getFinalPosition(tentativePosition);
            return tentativePosition;
        }
        return tentativePosition;
    }

    public boolean hasSnakeAt(int position) {
        return snakeHashMap.containsKey(position);
    }

    public boolean hasLadderAt(int position) {
        return ladderHashMap.containsKey(position);
    }
}
