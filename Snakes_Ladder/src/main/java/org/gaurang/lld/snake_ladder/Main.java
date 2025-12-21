package org.gaurang.lld.snake_ladder;

import org.gaurang.lld.snake_ladder.Entity.Board;
import org.gaurang.lld.snake_ladder.service.GameService;
import org.gaurang.lld.snake_ladder.service.GameServiceImpl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    static void main(String[] args) {
        GameService gameService = new GameServiceImpl();
        Board board = new Board(100);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            gameService.createBoard(board, br);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        gameService.startGame(board);
    }
}
