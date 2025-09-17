public class King extends Piece{
    private boolean OO = false; // Castling

    public King(boolean white){
        super(white);
    }

    public boolean isOO(){
        return this.OO;
    }

    public void setOO(boolean OO){
        this.OO=OO;
    }

    public boolean canMove(Board board, Spot start, Spot end){
        if(end.getPiece().iswhite()==this.iswhite()){
            return false;
        } 

        int x = Math.abs(start.getX() - end.getX());
        int y = Math.abs(start.getY() - end.getY());
        if(x+y==1 && this.kingsafe()){
            return true;
        }
        return this.OOable(board, start, end);
    }

    private boolean OOable(Board board, Spot start, Spot end){
        /* neither king nor rook has previously moved
        squares between king and rook are vacant
        king doesnt leave/finish on a square attacked by an enemy piece */
        
        if(this.isOOed() || this.hasmoved()){
            return false;
        }

    }

    private boolean kingsafe(Board board, Spot start, Spot end){

    }
}

