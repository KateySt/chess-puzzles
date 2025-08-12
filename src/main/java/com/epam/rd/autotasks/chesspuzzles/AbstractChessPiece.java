package com.epam.rd.autotasks.chesspuzzles;

public abstract class AbstractChessPiece implements ChessPiece {
    protected final Cell cell;
    protected final boolean isWhite;

    protected AbstractChessPiece(Cell cell, boolean isWhite) {
        this.cell = cell;
        this.isWhite = isWhite;
    }

    @Override
    public Cell getCell() {
        return cell;
    }

    @Override
    public char toChar() {
        char pieceChar = getPieceChar();
        return isWhite ? Character.toLowerCase(pieceChar) : pieceChar;
    }

    protected abstract char getPieceChar();
}
