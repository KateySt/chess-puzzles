package com.epam.rd.autotasks.chesspuzzles;

public class Bishop extends AbstractChessPiece {
    public Bishop(Cell cell, boolean isWhite) {
        super(cell, isWhite);
    }

    @Override
    protected char getPieceChar() {
        return 'B';
    }
}