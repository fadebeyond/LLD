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
     * Generates random snakes (max 9) and ladders (max 11) on the board
     */
    private void generateRandomSnakesAndLadders() {
        Random random = new Random();
        Set<Integer> occupiedPositions = new HashSet<>();
        
        // Generate snakes (max 9)
        int numberOfSnakes = random.nextInt(6) + 4; // 4-9 snakes
        for (int i = 0; i < numberOfSnakes; i++) {
            int head = random.nextInt(80) + 20; // Snake head between 20-99
            int tail = random.nextInt(head - 10) + 1; // Snake tail below head
            
            // Ensure no overlap
            if (!occupiedPositions.contains(head) && !occupiedPositions.contains(tail) 
                && head != size && tail != 1) {
                snakeHashMap.put(head, new Snake(head, tail));
                occupiedPositions.add(head);
                occupiedPositions.add(tail);
            }
        }
        
        // Generate ladders (max 11)
        int numberOfLadders = random.nextInt(6) + 6; // 6-11 ladders
        for (int i = 0; i < numberOfLadders; i++) {
            int start = random.nextInt(70) + 2; // Ladder start between 2-71
            int end = random.nextInt(size - start - 10) + start + 10; // Ladder end above start
            
            // Ensure no overlap
            if (!occupiedPositions.contains(start) && !occupiedPositions.contains(end)
                && start != 1 && end != size && end <= size) {
                ladderHashMap.put(start, new Ladder(start, end));
                occupiedPositions.add(start);
                occupiedPositions.add(end);
            }
        }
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
