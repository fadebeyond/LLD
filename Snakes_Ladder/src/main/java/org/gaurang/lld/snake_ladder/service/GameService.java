package org.gaurang.lld.snake_ladder.service;

import org.gaurang.lld.snake_ladder.Entity.Board;
import java.io.BufferedReader;
import java.io.IOException;

public interface GameService {
    void createBoard(Board board, BufferedReader br) throws IOException;
    void startGame(Board board);
}
