package com.epam.rd.autotasks.chesspuzzles.config;

import com.epam.rd.autotasks.chesspuzzles.Cell;
import com.epam.rd.autotasks.chesspuzzles.ChessPiece;
import com.epam.rd.autotasks.chesspuzzles.PieceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Puzzle03 {

    @Bean
    public ChessPiece blackRookH8() {
        return PieceFactory.createPiece("rook", Cell.cell('H', 8), true);
    }

    @Bean
    public ChessPiece whitePawnB7() {
        return PieceFactory.createPiece("pawn", Cell.cell('B', 7), false);
    }

    @Bean
    public ChessPiece whiteQueenD7() {
        return PieceFactory.createPiece("queen", Cell.cell('D', 7), false);
    }

    @Bean
    public ChessPiece blackPawnE7() {
        return PieceFactory.createPiece("pawn", Cell.cell('E', 7), false);
    }

    @Bean
    public ChessPiece blackRookF7() {
        return PieceFactory.createPiece("rook", Cell.cell('F', 7), true);
    }

    @Bean
    public ChessPiece whitePawnA6() {
        return PieceFactory.createPiece("pawn", Cell.cell('A', 6), false);
    }

    @Bean
    public ChessPiece whitePawnD6() {
        return PieceFactory.createPiece("pawn", Cell.cell('D', 6), false);
    }

    @Bean
    public ChessPiece whitePawnG6() {
        return PieceFactory.createPiece("pawn", Cell.cell('G', 6), false);
    }

    @Bean
    public ChessPiece blackPawnD5() {
        return PieceFactory.createPiece("pawn", Cell.cell('D', 5), true);
    }

    @Bean
    public ChessPiece whiteKingG5() {
        return PieceFactory.createPiece("king", Cell.cell('G', 5), false);
    }

    @Bean
    public ChessPiece whiteBishopB4() {
        return PieceFactory.createPiece("bishop", Cell.cell('B', 4), false);
    }

    @Bean
    public ChessPiece whiteRookC3() {
        return PieceFactory.createPiece("rook", Cell.cell('C', 3), false);
    }

    @Bean
    public ChessPiece blackPawnG2() {
        return PieceFactory.createPiece("pawn", Cell.cell('G', 2), true);
    }

    @Bean
    public ChessPiece blackPawnH2() {
        return PieceFactory.createPiece("pawn", Cell.cell('H', 2), true);
    }

    @Bean
    public ChessPiece whiteRookC1() {
        return PieceFactory.createPiece("rook", Cell.cell('C', 1), false);
    }

    @Bean
    public ChessPiece blackBishopD1() {
        return PieceFactory.createPiece("bishop", Cell.cell('D', 1), true);
    }

    @Bean
    public ChessPiece blackKingH1() {
        return PieceFactory.createPiece("king", Cell.cell('H', 1), true);
    }
}
