package engine;
import java.util.ArrayList;
import javax.swing.*;
import javax.xml.crypto.dsig.keyinfo.KeyInfo;

import java.awt.*;

import pieces.Pieces;
import pieces.Knight;
import pieces.Pawn;
import pieces.Queen;
import pieces.King;
import pieces.Rook;
import pieces.Bishop;

public class Board extends JPanel {
    public int offsetX;
    public int offsetY;
    public int size = 80;

    private ArrayList<Pieces> pieceList = new ArrayList<>();

    public Board(){
        addPieces();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(34, 34, 34));
        g.fillRect(0,0,getWidth(),getHeight());

        int boardSize = size * 8;

        offsetX = (getWidth() - boardSize) / 2;
        offsetY = (getHeight() - boardSize) / 2;

        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                if((i+j)%2==0){
                    g.setColor(new Color(240,217,181));
                }else{
                    g.setColor(new Color(181,136,99));
                }
                int x = offsetX + j * size;  // column → x
                int y = offsetY + i * size;  // row → y
                g.fillRect(x,y, 80, 80); // draw square         
            }
        }
        for (Pieces p : pieceList) {
            // You must calculate the position for EACH piece 'p'
            int x = offsetX + p.col * size;
            int y = offsetY + p.row * size;

            // Draw the specific sprite for this piece
            if (p.sprite != null) {
                g.drawImage(p.sprite, x, y, null);
            }
        }
    }

    public void addPieces(){
        //Black knight
        pieceList.add(new Knight(this,1,0,false));
        pieceList.add(new Knight(this,6,0,false));

        //white knight
        pieceList.add(new Knight(this,1,7,true));
        pieceList.add(new Knight(this,6,7,true));

        //Black Rook
        pieceList.add(new Rook(this,0,0,false));
        pieceList.add(new Rook(this,7,0,false));

        //white Rook
        pieceList.add(new Rook(this,0,7,true));
        pieceList.add(new Rook(this,7,7,true));

        //Black Bishop
        pieceList.add(new Bishop(this,2,0,false));
        pieceList.add(new Bishop(this,5,0,false));

        //white Bishop
        pieceList.add(new Bishop(this,2,7,true));
        pieceList.add(new Bishop(this,5,7,true));

        //King
        pieceList.add(new King(this,4,0,false));
        pieceList.add(new King(this,4,7,true));

        //Queens
        pieceList.add(new Queen(this,3,0,false));
        pieceList.add(new Queen(this,3,7,true));

        //Black pawn
        pieceList.add(new Pawn(this,0,1,false));
        pieceList.add(new Pawn(this,1,1,false));
        pieceList.add(new Pawn(this,2,1,false));
        pieceList.add(new Pawn(this,3,1,false));
        pieceList.add(new Pawn(this,4,1,false));
        pieceList.add(new Pawn(this,5,1,false));
        pieceList.add(new Pawn(this,6,1,false));
        pieceList.add(new Pawn(this,7,1,false));
        
        //White pawn
        pieceList.add(new Pawn(this,0,6,true));
        pieceList.add(new Pawn(this,1,6,true));
        pieceList.add(new Pawn(this,2,6,true));
        pieceList.add(new Pawn(this,3,6,true));
        pieceList.add(new Pawn(this,4,6,true));
        pieceList.add(new Pawn(this,5,6,true));
        pieceList.add(new Pawn(this,6,6,true));
        pieceList.add(new Pawn(this,7,6,true));

    }
    public static void main(String[] args) {
                
        JFrame frame = new JFrame("Chess Board");
        frame.add(new Board());
        frame.setSize(1000, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}