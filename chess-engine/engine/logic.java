package engine;
public class logic {

    String fen = "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR";

    public void parse(){
        Board panel = new Board();
        int offsetX = panel.offsetX;
        int offsetY = panel.offsetY;
        int size = panel.size;

        int row = 0;
        int col = 0;

        for(char c:fen.toCharArray()){
            if(c=='/'){
                row++;
            }
            else if(Character.isDigit(c)){
                col+=c-'0';
                continue;
            }
            else{
                int x = offsetX + row*size;
                int y = offsetY + col*size;
            }
            col++;
        }
    }
}
