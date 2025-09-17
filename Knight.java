public class Knight extends Piece{
    public Knight(boolean white){
        super(white);
    }

    @Override
    public boolean canMove(Board board, Spot start, Spot end){
        if(end.getPiece().iswhite() == this.iswhite()){
            return false;
        }
        
        int x = Math.abs(start.getX() - end.getX());
        int y = Math.abs(start.getY() - end.getY());
        if (kingsafe() && x*y==2){
            return true;
        } 
    }
}
