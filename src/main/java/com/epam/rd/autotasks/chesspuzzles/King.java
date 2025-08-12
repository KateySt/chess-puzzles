package com.epam.rd.autotasks.chesspuzzles;

public class King extends AbstractChessPiece {
    public King(Cell cell, boolean isWhite) {
        super(cell, isWhite);
    }

    @Override
    protected char getPieceChar() {
        return 'K';
    }
}
