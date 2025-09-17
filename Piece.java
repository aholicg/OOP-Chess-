public abstract class Piece{
    private boolean killed = false;
    private boolean white = false;
    
    public Piece(boolean white){ 
        this.setwhite(white); 
    }

    public boolean iswhite(){
        return this.white;
    }

    public void setwhite(boolean white){
        this.white=white;
    }

    public boolean iskilled(){
        return this.killed;
    }

    public void kill(boolean killed){
        this.killed=killed;
    }
    
    public abstract boolean move(Board board, Spot start, Spot end);
}
