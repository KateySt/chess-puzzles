package com.epam.rd.autotasks.chesspuzzles;

public class Pawn extends AbstractChessPiece {
    public Pawn(Cell cell, boolean isWhite) {
        super(cell, isWhite);
    }

    @Override
    protected char getPieceChar() {
        return 'P';
    }
}