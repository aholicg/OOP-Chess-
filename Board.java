public class Board{
    Spot[][] boxes;

    public Board(){
        this.resetboard();
    }

    public Spot getbox(int x, int y){
        if(x<0 || x>7 || y<0 || y>7){
            throw new exception("Position out of bound");
        }        
        return boxes[x][y];
    }

    public void resetBoard(){
        boxes[0][0] = new Spot(0, 0, new Rook(true));
        boxes[0][1] = new Spot(0, 1, new Knight(true));
        boxes[0][2] = new Spot(0, 2, new Bishop(true));
        boxes[0][3] = new Spot(0, 3, new Queen(true));
        boxes[0][4] = new Spot(0, 4, new King(true));
        boxes[0][5] = new Spot(0, 5, new Bishop(true));
        boxes[0][6] = new Spot(0, 6, new Knight(true));
        boxes[0][7] = new Spot(0, 7, new Rook(true));

        for(int y=0;y<8;y++){
            boxes[1][y] = new Spot(1, y, new Pawn(true));
            boxes[6][y] = new Spot(6, y, new Pawn(false)); 
        }

        boxes[7][0] = new Spot(7, 0, new Rook(false));
        boxes[7][1] = new Spot(7, 1, new Knight(false));
        boxes[7][2] = new Spot(7, 2, new Bishop(false));
        boxes[7][3] = new Spot(7, 3, new Queen(false));
        boxes[7][4] = new Spot(7, 4, new King(false));
        boxes[7][5] = new Spot(7, 5, new Bishop(false));
        boxes[7][6] = new Spot(7, 6, new Knight(false));
        boxes[7][7] = new Spot(7, 7, new Rook(false));

        for(int x=2;x<6;x++){
            for(int y=0;y<8;y++){
                boxes[x][y] = new Spot(x, y, null);
            }
        }
    }
}
