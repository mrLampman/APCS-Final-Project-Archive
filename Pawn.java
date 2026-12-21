public class Pawn extends Pieces{

    public Pawn(String color, int x, int y){
      this.color = color;
      setX(x);
      setY(y);
    }

    public boolean isFirstMove(){
      if (color.equals("white")){
        return getY() == 6;
      }
      return getY() == 1;
    }

    @Override
    public String getType(){
      return "pawn";
    }

    public boolean shouldPromote(){
      if (color.equals("white")){
        return getY() == 0;
      }
      return getY() == 7;
    }

    @Override
    public boolean isValidMove(int[] newLocation, ChessBoard board){
      int newX = newLocation[0];
      int newY = newLocation[1];
      int dx = newX - getX();
      int dy = newY - getY();
      int direction;
      if (color.equals("white")){
        direction = -1;
      } else {
        direction = 1;
      }
      if (dx == 0 && dy == direction){
        return !board.isSquareOccupied(newX, newY);
      }
      if (dx == 0 && dy == 2 * direction && isFirstMove()){
        return !board.isSquareOccupied(newX, newY) && !board.isSquareOccupied(newX, getY() + direction);
      }
      if (Math.abs(dx) == 1 && dy == direction){
          return (board.isSquareOccupied(newX, newY) || (board.canEnPassant(this, newX, newY)));
      }
      return false;
    }
    public String getSymbol() {
      String colorCode;
      if (this.color.equals("white")) {
        colorCode = WHITE_TEXT;
      }
      else {
        colorCode = BLACK_TEXT;
      }
      return colorCode + "   ▄▄  " + "\n" +
             colorCode + "   ██  " + "\n" +
             colorCode + "  ▀▀▀▀ ";
    }
}
