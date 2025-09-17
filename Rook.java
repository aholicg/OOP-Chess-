public class Rook extends Piece{
    public Rook(boolean white){
        super(white);
    }

    @Override
    public boolean canMove(Board board, Spot start, Spot end){
        if(end.getPiece().iswhite() == this.iswhite()){
            return false;
        }
        
        int x = Math.abs(start.getX() - end.getX());
        int y = Math.abs(start.getY() - end.getY());
        if (kingsafe() && (x==0 || y==0)){
            return true;
        }
}
