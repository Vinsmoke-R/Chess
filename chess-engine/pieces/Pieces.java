package pieces;
import engine.Board;
import javax.swing.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.awt.Image;

public class Pieces{
    public int row,col;
    public int xPos,yPos;

    public boolean isWhite;
    public String name;
    public int value;
    public Image sprite;
    protected Board board;

    protected BufferedImage sheet;

    public Pieces(Board board){
        this.board = board;
        try{
            sheet = ImageIO.read(new File("C:\\Users\\rajy3\\OneDrive\\Desktop\\Projects\\Chess\\chess-engine\\pieces\\Chess_Pieces_Sprite.svg.png"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
