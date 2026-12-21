public abstract class Pieces {
  public String color;
  private int x;
  private int y;
  public static final String WHITE_TEXT = "\u001b[37m";
  public static final String BLACK_TEXT = "\u001b[30m";
  public static final String RESET = "\u001b[0m";
  public boolean hasMoved = false;
//add abstract getListofLegalMoves
  public abstract boolean isValidMove(int[] newLocation, ChessBoard board);
  public abstract String getSymbol(); //update this in UML
  public abstract String getType();
  public int getX() {
    return x;
  }
  public int getY() {
    return y;
  }
  public void setX(int newX) {
    this.x = newX;
  }
  public void setY(int newY) {
    this.y = newY;
  }
  public boolean getHasMoved() {
    return this.hasMoved;
  }
  public void setHasMoved(boolean moved) {
    this.hasMoved = moved;
  }

}
