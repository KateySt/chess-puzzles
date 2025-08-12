package com.epam.rd.autotasks.chesspuzzles;

public class Queen extends AbstractChessPiece {
    public Queen(Cell cell, boolean isWhite) {
        super(cell, isWhite);
    }

    @Override
    protected char getPieceChar() {
        return 'Q';
    }
}
