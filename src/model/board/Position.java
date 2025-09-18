// ===== Arquivo: Position.java =====
// Este arquivo faz parte do jogo de xadrez em Java.
// Comentários adicionados para explicar trechos principais do código.

package model.board;

import java.util.Objects;

// Declaração da classe principal deste arquivo
// Construtor da classe - inicializa atributos importantes
public class Position {
    private int row;
    private int column;

// Construtor da classe - inicializa atributos importantes
    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    // Getters e setters
    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    // Métodos auxiliares
    public boolean isValid() {
        return row >= 0 && row < 8 && column >= 0 && column < 8;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position position = (Position) obj;
        return row == position.row && column == position.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }

    @Override
// Sobrescrita do método toString para representar a peça/objeto como texto
    public String toString() {
        // converte para notação de xadrez, ex: (0,0) -> a8, (7,7) -> h1
        return (char) ('a' + column) + "" + (8 - row);
    }
}
