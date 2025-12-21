package org.lld.gaurang.twopower11.service;

import org.lld.gaurang.twopower11.Entity.Board;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class GameServiceImpl implements GameService {

    MoveService moveService = new MoveServiceImpl();

    public void initialiseGame(Board board) {
        board.generateRandomValueInBoard(true);  // Initial tiles are always 2
        board.generateRandomValueInBoard(true);  // Initial tiles are always 2
    }

    @Override
    public void startGame(Board board) throws IOException {
        // This method is not used in Android version
        // Game loop is handled by the Android Activity
    }

    public void updateBoardState(Board board, String move) {
        int[][] before = new int[board.getSize()][board.getSize()];
        for (int i = 0; i < board.getSize(); i++) {
            before[i] = board.getBoard()[i].clone();
        }
        switch (move) {
            case "0":
                moveService.leftMove(board);
                break;
            case "1":
                moveService.rightMove(board);
                break;
            case "2":
                moveService.upMove(board);
                break;
            case "3":
                moveService.downMove(board);
                break;
        }
        boolean changed = false;
        for (int i = 0; i < board.getSize(); i++) {
            if (!Arrays.equals(before[i], board.getBoard()[i])) {
                changed = true;
                break;
            }
        }
        if(changed) {
            board.generateRandomValueInBoard();
        }
        // Game end conditions are handled by MainActivity's updateUI() method
        // which shows appropriate banners and restart button


    }

}
