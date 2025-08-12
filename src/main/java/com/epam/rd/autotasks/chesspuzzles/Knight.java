package com.epam.rd.autotasks.chesspuzzles;

public class Knight extends AbstractChessPiece {
    public Knight(Cell cell, boolean isWhite) {
        super(cell, isWhite);
    }

    @Override
    protected char getPieceChar() {
        return 'N';
    }
}