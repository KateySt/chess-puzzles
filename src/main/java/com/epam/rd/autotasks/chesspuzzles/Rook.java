package com.epam.rd.autotasks.chesspuzzles;

public class Rook extends AbstractChessPiece {
    public Rook(Cell cell, boolean isWhite) {
        super(cell, isWhite);
    }

    @Override
    protected char getPieceChar() {
        return 'R';
    }
}