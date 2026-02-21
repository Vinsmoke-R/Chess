package pieces;
import engine.logic;
import engine.Board;
import java.awt.Image;
import java.awt.image.BufferedImage;

public class Knight extends Pieces{
    public Knight(Board board, int col, int row, boolean isWhite) {
        super(board); // This calls the Pieces(board) constructor
        
        this.col = col;
        this.row = row;
        this.isWhite = isWhite;
        this.name = "Knight";

        int sheetScale = sheet.getWidth() / 6;
        this.sprite = sheet.getSubimage(3 * sheetScale, isWhite ? 0 : sheetScale, sheetScale, sheetScale)
                           .getScaledInstance(board.size, board.size, Image.SCALE_SMOOTH);
    }
}