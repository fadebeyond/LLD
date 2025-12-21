package org.lld.gaurang.twopower11.service;

import org.lld.gaurang.twopower11.Entity.Board;

public interface MoveService {

    void leftMove(Board board);

    void rightMove(Board board);

    void upMove(Board board);

    void downMove(Board board);
}
