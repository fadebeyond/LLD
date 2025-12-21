package org.lld.gaurang.twopower11.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {

    public int[][] getBoard() {
        return this.board;
    }

    int[][] board;
    int size;
    int winNumber;
    int playingPower;
    boolean randomPowerEnabled;
    Random random;

    public Board(Integer size, Integer winNumber, Integer playingPower) {
        this(size, winNumber, playingPower, false);
    }

    public Board(Integer size, Integer winNumber, Integer playingPower, boolean randomPowerEnabled) {
        this.size = size;
        this.board = new int[size][size];
        this.winNumber = winNumber;
        this.playingPower = playingPower;
        this.randomPowerEnabled = randomPowerEnabled;
        this.random = new Random();
    }

    public int getPlayingPower() {
        return playingPower;
    }

    public int getSize() {
        return size;
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int value= board[i][j];
                System.out.printf("%5d", value);
            }
            System.out.println();
        }
    }
    public boolean checkWin() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == winNumber) {

                    return true;
                }
            }
        }
        return false;
    }
    public boolean isGameOver() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - 1; j++) {
                if (board[i][j] == board[i][j + 1]) {
                    return false;
                }
            }
        }
        for (int j = 0; j < size; j++) {
            for (int i = 0; i < size - 1; i++) {
                if (board[i][j] == board[i + 1][j]) {
                    return false;
                }
            }
        }
        return true;
    }


    public void generateRandomValueInBoard(){
        generateRandomValueInBoard(false);
    }
    
    public void generateRandomValueInBoard(boolean isInitial){
        List<int[]> empty = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 0) {
                    empty.add(new int[]{i, j});
                }
            }
        }

        if (empty.isEmpty()) return;

        int[] cell = empty.get((int)(Math.random() * empty.size()));
        
        // Determine the value based on random power setting
        // Initial tiles (game start) are always 2, only new tiles during gameplay can be random
        int value;
        if (randomPowerEnabled && !isInitial) {
            value = getRandomPowerValue();
        } else {
            value = playingPower; // Always 2 for initial tiles
        }
        
        board[cell[0]][cell[1]] = value;
    }
    
    /**
     * Generate a random power value based on probability distribution:
     * 90.00% -> 2
     * 5.00% -> 4
     * 2.50% -> 8
     * 1.25% -> 16
     * 0.625% -> 32
     * And so on (each subsequent power has half the probability)
     */
    private int getRandomPowerValue() {
        double rand = random.nextDouble() * 100.0; // 0-100
        
        double probability = 90.0; // Start with 90%
        int power = 1; // Start with 2^1 = 2
        double cumulative = 0.0;
        
        while (cumulative + probability < 100.0) {
            cumulative += probability;
            if (rand < cumulative) {
                return (int) Math.pow(2, power);
            }
            power++;
            probability /= 2.0; // Half the probability for next power
        }
        
        // Return the last possible power if we haven't returned yet
        return (int) Math.pow(2, power);
    }



}