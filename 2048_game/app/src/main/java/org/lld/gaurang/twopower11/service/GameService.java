package org.lld.gaurang.twopower11.service;

import org.lld.gaurang.twopower11.Entity.Board;

import java.io.IOException;

public interface GameService {

    void initialiseGame(Board board);
    void updateBoardState(Board board, String move);
    void startGame(Board board)throws IOException;
}
