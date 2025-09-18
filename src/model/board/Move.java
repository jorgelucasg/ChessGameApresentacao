// ===== Arquivo: Move.java =====
// Este arquivo faz parte do jogo de xadrez em Java.
// Comentários adicionados para explicar trechos principais do código.

package model.board;

import model.pieces.Piece;
import java.io.Serializable;

// Declaração da classe principal deste arquivo
// Construtor da classe - inicializa atributos importantes
public class Move implements Serializable {
    private static final long serialVersionUID = 1L;

    private Position from;
    private Position to;
    private Piece piece;
    private Piece capturedPiece;
    private boolean isPromotion;
    private boolean isCastling;
    private boolean isEnPassant;

// Construtor da classe - inicializa atributos importantes
    public Move(Position from, Position to, Piece piece, Piece capturedPiece) {
        this.from = from;
        this.to = to;
        this.piece = piece;
        this.capturedPiece = capturedPiece;
        this.isPromotion = false;
        this.isCastling = false;
        this.isEnPassant = false;
    }

    // Getters
    public Position getFrom() {
        return from;
    }

    public Position getTo() {
        return to;
    }

    public Piece getPiece() {
        return piece;
    }

    public Piece getCapturedPiece() {
        return capturedPiece;
    }

    public boolean isPromotion() {
        return isPromotion;
    }

    public boolean isCastling() {
        return isCastling;
    }

    public boolean isEnPassant() {
        return isEnPassant;
    }

    // Setters
    public void setPromotion(boolean promotion) {
        this.isPromotion = promotion;
    }

    public void setCastling(boolean castling) {
        this.isCastling = castling;
    }

    public void setEnPassant(boolean enPassant) {
        this.isEnPassant = enPassant;
    }

    @Override
// Sobrescrita do método toString para representar a peça/objeto como texto
    public String toString() {
        String symbol = (piece != null) ? piece.getSymbol() : "?";
// Sobrescrita do método toString para representar a peça/objeto como texto
        return symbol + from.toString() + "-" + to.toString();
    }
}
