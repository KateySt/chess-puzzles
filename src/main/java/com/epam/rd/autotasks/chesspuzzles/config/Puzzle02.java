package com.epam.rd.autotasks.chesspuzzles.config;

import com.epam.rd.autotasks.chesspuzzles.Cell;
import com.epam.rd.autotasks.chesspuzzles.ChessPiece;
import com.epam.rd.autotasks.chesspuzzles.PieceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Puzzle02 {

    @Bean
    public ChessPiece blackQueenH8() {
        return PieceFactory.createPiece("queen", Cell.cell('H', 8), true);
    }

    @Bean
    public ChessPiece whiteQueenF4() {
        return PieceFactory.createPiece("queen", Cell.cell('F', 4), false);
    }

    @Bean
    public ChessPiece whiteKingD3() {
        return PieceFactory.createPiece("king", Cell.cell('D', 3), false);
    }

    @Bean
    public ChessPiece blackKingB2() {
        return PieceFactory.createPiece("king", Cell.cell('B', 2), true);
    }

    @Bean
    public ChessPiece whitePawnE2() {
        return PieceFactory.createPiece("pawn", Cell.cell('E', 2), false);
    }
}