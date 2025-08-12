package com.epam.rd.autotasks.chesspuzzles;

public class PieceFactory {
    public static ChessPiece createPiece(String type, Cell cell, boolean isWhite) {
        switch (type.toLowerCase()) {
            case "king":
                return new King(cell, isWhite);
            case "queen":
                return new Queen(cell, isWhite);
            case "rook":
                return new Rook(cell, isWhite);
            case "bishop":
                return new Bishop(cell, isWhite);
            case "knight":
                return new Knight(cell, isWhite);
            case "pawn":
                return new Pawn(cell, isWhite);
            default:
                throw new IllegalArgumentException("Unknown piece type: " + type);
        }
    }
}
