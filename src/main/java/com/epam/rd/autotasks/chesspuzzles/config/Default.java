package com.epam.rd.autotasks.chesspuzzles.config;

import com.epam.rd.autotasks.chesspuzzles.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Default {

    @Bean
    public ChessPiece blackRookA8() {
        return PieceFactory.createPiece("rook", Cell.cell('A', 8), false);
    }

    @Bean
    public ChessPiece blackKnightB8() {
        return PieceFactory.createPiece("knight", Cell.cell('B', 8), false);
    }

    @Bean
    public ChessPiece blackBishopC8() {
        return PieceFactory.createPiece("bishop", Cell.cell('C', 8), false);
    }

    @Bean
    public ChessPiece blackQueenD8() {
        return PieceFactory.createPiece("queen", Cell.cell('D', 8), false);
    }

    @Bean
    public ChessPiece blackKingE8() {
        return PieceFactory.createPiece("king", Cell.cell('E', 8), false);
    }

    @Bean
    public ChessPiece blackBishopF8() {
        return PieceFactory.createPiece("bishop", Cell.cell('F', 8), false);
    }

    @Bean
    public ChessPiece blackKnightG8() {
        return PieceFactory.createPiece("knight", Cell.cell('G', 8), false);
    }

    @Bean
    public ChessPiece blackRookH8() {
        return PieceFactory.createPiece("rook", Cell.cell('H', 8), false);
    }

    // Black pawns
    @Bean
    public ChessPiece blackPawnA7() {
        return PieceFactory.createPiece("pawn", Cell.cell('A', 7), false);
    }

    @Bean
    public ChessPiece blackPawnB7() {
        return PieceFactory.createPiece("pawn", Cell.cell('B', 7), false);
    }

    @Bean
    public ChessPiece blackPawnC7() {
        return PieceFactory.createPiece("pawn", Cell.cell('C', 7), false);
    }

    @Bean
    public ChessPiece blackPawnD7() {
        return PieceFactory.createPiece("pawn", Cell.cell('D', 7), false);
    }

    @Bean
    public ChessPiece blackPawnE7() {
        return PieceFactory.createPiece("pawn", Cell.cell('E', 7), false);
    }

    @Bean
    public ChessPiece blackPawnF7() {
        return PieceFactory.createPiece("pawn", Cell.cell('F', 7), false);
    }

    @Bean
    public ChessPiece blackPawnG7() {
        return PieceFactory.createPiece("pawn", Cell.cell('G', 7), false);
    }

    @Bean
    public ChessPiece blackPawnH7() {
        return PieceFactory.createPiece("pawn", Cell.cell('H', 7), false);
    }

    // White pieces (back rank)
    @Bean
    public ChessPiece whiteRookA1() {
        return PieceFactory.createPiece("rook", Cell.cell('A', 1), true);
    }

    @Bean
    public ChessPiece whiteKnightB1() {
        return PieceFactory.createPiece("knight", Cell.cell('B', 1), true);
    }

    @Bean
    public ChessPiece whiteBishopC1() {
        return PieceFactory.createPiece("bishop", Cell.cell('C', 1), true);
    }

    @Bean
    public ChessPiece whiteQueenD1() {
        return PieceFactory.createPiece("queen", Cell.cell('D', 1), true);
    }

    @Bean
    public ChessPiece whiteKingE1() {
        return PieceFactory.createPiece("king", Cell.cell('E', 1), true);
    }

    @Bean
    public ChessPiece whiteBishopF1() {
        return PieceFactory.createPiece("bishop", Cell.cell('F', 1), true);
    }

    @Bean
    public ChessPiece whiteKnightG1() {
        return PieceFactory.createPiece("knight", Cell.cell('G', 1), true);
    }

    @Bean
    public ChessPiece whiteRookH1() {
        return PieceFactory.createPiece("rook", Cell.cell('H', 1), true);
    }

    @Bean
    public ChessPiece whitePawnA2() {
        return PieceFactory.createPiece("pawn", Cell.cell('A', 2), true);
    }

    @Bean
    public ChessPiece whitePawnB2() {
        return PieceFactory.createPiece("pawn", Cell.cell('B', 2), true);
    }

    @Bean
    public ChessPiece whitePawnC2() {
        return PieceFactory.createPiece("pawn", Cell.cell('C', 2), true);
    }

    @Bean
    public ChessPiece whitePawnD2() {
        return PieceFactory.createPiece("pawn", Cell.cell('D', 2), true);
    }

    @Bean
    public ChessPiece whitePawnE2() {
        return PieceFactory.createPiece("pawn", Cell.cell('E', 2), true);
    }

    @Bean
    public ChessPiece whitePawnF2() {
        return PieceFactory.createPiece("pawn", Cell.cell('F', 2), true);
    }

    @Bean
    public ChessPiece whitePawnG2() {
        return PieceFactory.createPiece("pawn", Cell.cell('G', 2), true);
    }

    @Bean
    public ChessPiece whitePawnH2() {
        return PieceFactory.createPiece("pawn", Cell.cell('H', 2), true);
    }
}