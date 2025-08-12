package com.epam.rd.autotasks.chesspuzzles.config;

import com.epam.rd.autotasks.chesspuzzles.Cell;
import com.epam.rd.autotasks.chesspuzzles.ChessPiece;
import com.epam.rd.autotasks.chesspuzzles.PieceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Puzzle01 {

    @Bean
    public ChessPiece blackRookE8() {
        return PieceFactory.createPiece("rook", Cell.cell('E', 8), false);
    }

    @Bean
    public ChessPiece whiteKingB7() {
        return PieceFactory.createPiece("king", Cell.cell('B', 7), true);
    }

    @Bean
    public ChessPiece whiteKnightC6() {
        return PieceFactory.createPiece("knight", Cell.cell('C', 6), true);
    }

    @Bean
    public ChessPiece blackBishopD6() {
        return PieceFactory.createPiece("bishop", Cell.cell('D', 6), false);
    }

    @Bean
    public ChessPiece blackPawnF6() {
        return PieceFactory.createPiece("pawn", Cell.cell('F', 6), false);
    }

    @Bean
    public ChessPiece whiteKingC5() {
        return PieceFactory.createPiece("king", Cell.cell('C', 5), false);
    }

    @Bean
    public ChessPiece blackBishopD5() {
        return PieceFactory.createPiece("bishop", Cell.cell('D', 5), false);
    }

    @Bean
    public ChessPiece blackPawnC3() {
        return PieceFactory.createPiece("pawn", Cell.cell('C', 3), false);
    }

    @Bean
    public ChessPiece whitePawnD2() {
        return PieceFactory.createPiece("pawn", Cell.cell('D', 2), true);
    }

    @Bean
    public ChessPiece whiteBishopE2() {
        return PieceFactory.createPiece("bishop", Cell.cell('E', 2), true);
    }
}