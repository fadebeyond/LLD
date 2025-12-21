package org.lld.gaurang.twopower11.service;

import org.lld.gaurang.twopower11.Entity.Board;

public class MoveServiceImpl implements MoveService {

    public void leftMove(Board board) {
        for (int i = 0; i < board.getSize(); i++) {
            board.getBoard()[i] = returnMergedRow(board.getBoard()[i]);
        }
    }

    public void rightMove(Board board) {
        //move the numbers to right in each row
        for (int i = 0; i < board.getSize(); i++) {
            int[] row = board.getBoard()[i];
            reverse(row);
            row = returnMergedRow(row);
            reverse(row);
        }
    }

    public void upMove(Board board) {
        //move the numbers to up in each row
        for (int colInd = 0; colInd < board.getSize(); colInd++) {
            int[] col = new int[board.getSize()];
            for (int rowInd = 0; rowInd < board.getSize(); rowInd++) {
                col[rowInd] = board.getBoard()[rowInd][colInd];
            }
            col = returnMergedRow(col);
            for (int rowInd = 0; rowInd < board.getSize(); rowInd++) {
                board.getBoard()[rowInd][colInd] = col[rowInd];
            }
        }
    }

    public void downMove(Board board) {
        //move the numbers to left in each row
        for (int colInd = 0; colInd < board.getSize(); colInd++) {
            int[] col = new int[board.getSize()];
            for (int rowInd = 0; rowInd < board.getSize(); rowInd++) {
                col[rowInd] = board.getBoard()[rowInd][colInd];
            }
            reverse(col);
            col = returnMergedRow(col);
            reverse(col);
            for (int rowInd = 0; rowInd < board.getSize(); rowInd++) {
                board.getBoard()[rowInd][colInd] = col[rowInd];
            }
        }
    }

    public int[] returnMergedRow(int[] row) {
        compress(row);
        merge(row);
        compress(row);
        return row;
    }

    private void compress(int[] row) {
        int write = 0;
        for (int read = 0; read < row.length; read++) {
            if (row[read] != 0) {
                row[write++] = row[read];
            }
        }
        while (write < row.length) {
            row[write++] = 0;
        }
    }

    private void merge(int[] row) {
        int i = 0, j = 1;
        while (j < row.length) {
            if (row[i] == 0) {
                i++;
                j++;
            }
            else if (row[j] != 0 && row[i] == row[j]) {
                row[i] = row[i] * 2;
                row[j] = 0;
                i++;
                j++;
            }
            else {
                i++;
                j++;
            }
        }
    }

    private void reverse(int[] row) {
        int l = 0, r = row.length - 1;
        while (l < r) {
            int temp = row[l];
            row[l] = row[r];
            row[r] = temp;
            l++;
            r--;
        }
    }
}
