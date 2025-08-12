package com.epam.rd.autotasks.chesspuzzles;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ChessBoardImpl implements ChessBoard {
    private final Map<Cell, ChessPiece> pieces;

    private ChessBoardImpl(Collection<ChessPiece> pieces) {
        this.pieces = new HashMap<>();
        for (ChessPiece piece : pieces) {
            this.pieces.put(piece.getCell(), piece);
        }
    }

    public static ChessBoard of(Collection<ChessPiece> pieces) {
        return new ChessBoardImpl(pieces);
    }

    @Override
    public String state() {
        StringBuilder sb = new StringBuilder();

        for (int rank = 8; rank >= 1; rank--) {
            for (char file = 'A'; file <= 'H'; file++) {
                Cell cell = Cell.cell(file, rank);
                ChessPiece piece = pieces.get(cell);

                if (piece != null) {
                    sb.append(piece.toChar());
                } else {
                    sb.append('.');
                }
            }

            if (rank > 1) {
                sb.append('\n');
            }
        }

        return sb.toString();
    }
}