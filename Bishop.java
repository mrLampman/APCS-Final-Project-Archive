public class Bishop extends Pieces{

  public Bishop (String color, int x, int y){
    this.color = color;
    setX(x);
    setY(y);
  }

  @Override
  public String getType(){
    return "bishop";
  }

  @Override
  public boolean isValidMove(int[] newLocation, ChessBoard board){
    int newX = newLocation[0];
    int newY = newLocation[1];
    int dx = Math.abs(newX - getX());
    int dy = Math.abs(newY - getY());
    if (dx != dy || dx == 0) {
        return false;
    }
    if (board.isPathClear(getX(), getY(), newX, newY)) {
      Pieces target = board.getPieceAt(newX, newY);
    if (target == null) {
      return true;
    }
    else {
      if (!target.color.equals(this.color)) {
        return true;
      }
    }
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
    return colorCode + "  ▄█▄  " + "\n" +
           colorCode + "  ███  " + "\n" +
           colorCode + " ▀███▀ ";
  }
}
