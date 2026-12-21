public class Knight extends Pieces{
    public Knight(String color, int x, int y){
        this.color = color;
        setX(x);
        setY(y);
    }
    
    @Override
    public String getType(){
        return "knight";
    }

    @Override
    public boolean isValidMove(int[] newLocation, ChessBoard board){
        int newX = newLocation[0];
        int newY = newLocation[1];
        int dx = Math.abs(newX - getX());
        int dy = Math.abs(newY - getY());
        boolean isLShape = (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
        if (!isLShape) {
            return false;
        }
        if (board.isSquareOccupied(newX, newY)) {
            Pieces target = board.getPieceAt(newX, newY);
            return !target.color.equals(this.color);
        }
        return true;
    }
    public String getSymbol() {
      String colorCode;
      if (this.color.equals("white")) {
        colorCode = WHITE_TEXT;
      }
      else {
        colorCode = BLACK_TEXT;
      }
      return colorCode + "  ▄██▀ " + "\n" +
             colorCode + "   ██  " + "\n" +
             colorCode + "  ▄██▄ ";
    }
}
