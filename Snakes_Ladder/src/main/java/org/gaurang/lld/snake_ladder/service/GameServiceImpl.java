package org.gaurang.lld.snake_ladder.service;

import org.gaurang.lld.snake_ladder.Entity.*;
import org.lld.gaurang.Entity.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GameServiceImpl implements GameService {

    @Override
    public void createBoard(Board board, BufferedReader br) throws IOException {
        int numberOfSnakes = Integer.parseInt(br.readLine());
        HashMap<Integer, Snake> snakeMap = new HashMap<>();

        for (int i = 0; i < numberOfSnakes; i++) {
            String[] snakeInfo = br.readLine().split(" ");
            int head = Integer.parseInt(snakeInfo[0]);
            int tail = Integer.parseInt(snakeInfo[1]);
            Snake snake = new Snake(head, tail);
            snakeMap.put(head, snake);
        }
        board.setSnakeHashMap(snakeMap);

        int numberOfLadders = Integer.parseInt(br.readLine());
        HashMap<Integer, Ladder> ladderMap = new HashMap<>();

        for (int i = 0; i < numberOfLadders; i++) {
            String[] snakeInfo = br.readLine().split(" ");
            int start = Integer.parseInt(snakeInfo[0]);
            int end = Integer.parseInt(snakeInfo[1]);
            Ladder ladder = new Ladder(start, end);
            ladderMap.put(start, ladder);
        }
        board.setLadderHashMap(ladderMap);

        int numberOfPlayers = Integer.parseInt(br.readLine());
        List<Player> players = new ArrayList<>();
        for (int i = 0; i < numberOfPlayers; i++) {
            String[] playerInfo = br.readLine().split(" ");
            String playerName = playerInfo[0];
            players.add(new Player(playerName));
        }
        board.setPlayers(players);
    }

    @Override
    public void startGame(Board board) {
        List<Player> players = board.getPlayers();
        Dice dice = new Dice(6);
        int currentPlayerIndex = 0;
        while (true) {
            Player player = players.get(currentPlayerIndex);

            int currPosition = player.getPosition();
            int diceRoll = dice.getValue();
            int tentativePosition = currPosition + diceRoll;

            if (tentativePosition > board.getSize()) {
                System.out.println(player.getName() + " rolled a " + diceRoll + " and moved from " + currPosition + " to " +
                                   currPosition);
                currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            }
            else {
                int newPosition = board.getFinalPosition(tentativePosition);
                player.setPosition(newPosition);
                System.out.println(player.getName() + " rolled a " + diceRoll + " and moved from " + currPosition + " to " +
                                   newPosition);
                if (newPosition == board.getSize()) {
                    System.out.println(player.getName() + " wins the game");
                    break;
                }
                currentPlayerIndex = (currentPlayerIndex + 1) % players.size();

            }
        }

    }
}
