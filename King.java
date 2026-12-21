public class King extends Pieces {
  private boolean hasCastled;
  //note to self: implement castling logic!!!!
  public King (String whichSide) {
    this.hasCastled = false;
    setX(4);
    this.color = whichSide;
    if (color.equals("white")) {
      setY(7);
    }
    else {
      setY(0);
    }
  }
  public String getType() {
    return "king";
  }
  public boolean isValidMove(int[] newLocation, ChessBoard board) {
    int newX = newLocation[0];
    int newY = newLocation[1];
    int deltaX = Math.abs(newX - getX());
    int deltaY = Math.abs(newY - getY());
    if ((deltaX <= 1 && deltaY <= 1) && (deltaX + deltaY > 0)) {
      String enemyColor;
      if (this.color.equals("white")) {
        enemyColor = "black";
      }
      else {
        enemyColor = "white";
      }
      Pieces targetPiece = board.getPieceAt(newX, newY);
      if (targetPiece != null && targetPiece.color.equals(this.color)) {
        return false;
      }
      int oldX = getX();
      int oldY = getY();
      board.setPieceAt(oldX, oldY, null);
      boolean underAttack = board.isSquareUnderAttack(newX, newY, enemyColor);
      board.setPieceAt(oldX, oldY, this);
      if (underAttack) {
        return false;
      }
      return true;
    }
    if (!hasMoved && deltaY == 0 && deltaX == 2) {
      return checkCastlingPath(newX);
    }
    return false;
  }
  private boolean checkCastlingPath(int target) {
    return true; //will implement once rook logic is complete
  }
  public String getSymbol() {
    String colorCode;
    if (this.color.equals("white")) {
      colorCode = WHITE_TEXT;
    }
    else {
      colorCode = BLACK_TEXT;
    }
    return colorCode + "   █   " + "\n" +
           colorCode + " ▀███▀ " + "\n" +
           colorCode + " ▄███▄ ";
  }
}
