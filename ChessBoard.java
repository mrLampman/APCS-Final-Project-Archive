public class ChessBoard{
  public static final String RESET = "\u001B[0m";
  public static final String MINT_BG = "\u001b[48;5;224m";
public static final String WHITE_BG = "\u001b[48;5;151m";
  public static final String BLACK_TEXT = "\u001B[30m";
  public static final String WHITE_TEXT = "\u001B[37m";
  public static final String HIGHLIGHT = "\u001b[48;5;220m";

  private Pawn enPassant = null;

  private Pieces[][] squares = new Pieces[8][8];

  private boolean[][] highlighted = new boolean[8][8];

  public ChessBoard() {
    for (int i = 0; i < 8; i++) {
      squares[i][1] = new Pawn("black", i, 1);
      squares[i][6] = new Pawn("white", i, 6);
    }
    squares[0][0] = new Rook("black", 0, 0);
    squares[7][0] = new Rook("black", 7, 0);
    squares[1][0] = new Knight("black", 1, 0);
    squares[6][0] = new Knight("black", 6, 0);
    squares[2][0] = new Bishop("black", 2, 0);
    squares[5][0] = new Bishop("black", 5, 0);
    squares[3][0] = new Queen("black", 3, 0);
    squares[4][0] = new King("black");
    squares[0][7] = new Rook("white", 0, 7);
    squares[7][7] = new Rook("white", 7, 7);
    squares[1][7] = new Knight("white", 1, 7);
    squares[6][7] = new Knight("white", 6, 7);
    squares[2][7] = new Bishop("white", 2, 7);
    squares[5][7] = new Bishop("white", 5, 7);
    squares[3][7] = new Queen("white", 3, 7);
    squares[4][7] = new King("white");
  }

  public void movePiece(int[] ogLocation, int[] newLocation){
    int oldX = ogLocation[0];
    int oldY = ogLocation[1];
    int newX = newLocation[0];
    int newY = newLocation[1];
    if (squares[oldX][oldY] == null){
      return;
    }
    Pieces p = squares[oldX][oldY];
    if (Math.abs(newX - oldX) == 2) {
      if (p.getType().equals("king") && Math.abs(newX - oldX) == 2) {
        if (newX == 6) {
          squares[5][oldY] = squares[7][oldY];
          squares[7][oldY] = null;
          if (squares[5][oldY] != null) {
            squares[5][oldY].setX(5);
            squares[5][oldY].setHasMoved(true);
          }
        }
      }
      else if (newX == 2) {
        squares[3][oldY] = squares[0][oldY];
        squares[0][oldY] = null;
        if (squares[3][oldY] != null) {
          squares[3][oldY].setX(3);
          squares[3][oldY].setHasMoved(true);
        }
      }
    }
    if (p == null) return;
    if (squares[newX][newY] != null && squares[newX][newY].color.equals(p.color)) {
        return;
    }
    if (p.getType().equals("pawn") && oldX != newX  && !isSquareOccupied(newX, newY) && canEnPassant((Pawn) p, newX, newY)){
        squares[enPassant.getX()][enPassant.getY()] = null;
    }
    squares[newX][newY] = p;
    squares[oldX][oldY] = null;
    p.setX(newX);
    p.setY(newY);
    p.setHasMoved(true);
    if (p.getType().equals("pawn") && Math.abs(newY - oldY) == 2) {
      enPassant = (Pawn) p;
    } else {
      enPassant = null;
    }
    if (p.getType().equals("pawn")){
      Pawn pawn = (Pawn) p;
      if (pawn.shouldPromote()){
        squares[newX][newY] = new Queen(pawn.color, newX, newY);
      }
    }
  }

  public boolean canEnPassant(Pawn p, int newX, int newY){
    if (enPassant == null){
      return false;
    }
    int direction;
    if (p.color.equals("white")){
      direction = -1;
    } else {
      direction = 1;
    }
    return enPassant.getY() == p.getY() && Math.abs(enPassant.getX() - p.getX()) == 1 && newY == p.getY() + direction && newX == enPassant.getX();
  }


  public boolean isSquareOccupied(int x, int y){
    return squares[x][y] != null;
  }

  public void display() { //add this to UML diagram
    System.out.print("\033[H\033[2J");
    System.out.println("\n       a      b      c      d      e      f      g      h");
    for (int y = 0; y < 8; y++) {
      for (int z = 0; z < 3; z++) {
        if (z == 1) {
          System.out.print("  " + (8 - y) + "  ");
        }
        else {
          System.out.print("     ");
        }
        for (int x = 0; x < 8; x++) {
          String bgColor;
          if (highlighted[x][y]){
              bgColor = HIGHLIGHT;
          } else if ((x + y) % 2 == 0){
              bgColor = WHITE_BG;
          }
          else {
            bgColor = MINT_BG;
          }
          System.out.print(bgColor);
          if (squares[x][y] != null) {
            String fullArt = squares[x][y].getSymbol();
            String[] lines = fullArt.split("\n");
            if (z < lines.length) {
              System.out.print(lines[z]);
            }
            else {
              System.out.print("       ");
            }
          }
          else {
            System.out.print("       ");
          }
          System.out.print(RESET);
        }
        if (z == 1) {
          System.out.print("  " + (8 - y));
        }
        System.out.println();
    }
  }
  System.out.println("       a      b      c      d      e      f      g      h\n");
}
  public Pieces getPieceAt(int x, int y) {
    // add this too to UML
    return squares[x][y];
  }
  public boolean isPathClear(int startX, int startY, int endX, int endY) {
    int moveX = Integer.compare(endX, startX);
    int moveY = Integer.compare(endY, startY);
    int currX = startX + moveX;
    int currY = startY + moveY;
    while (currX != endX || currY != endY) {
      if (currX < 0 || currX > 7 || currY < 0 || currY > 7) {
        return false;
      }
      if (isSquareOccupied(currX, currY)) {
        return false;
      }
      currX += moveX;
      currY += moveY;
    }
    return true;
  }

  public void clearHighlights(){
      for (int x = 0; x < 8; x++){
          for (int y = 0; y < 8; y++){
              highlighted[x][y]= false;
          }
      }
  }

  public void highlightSquare(int x, int y){
      highlighted[x][y] = true;
  }

  public void highlightLegalMoves(Pieces p){
      clearHighlights();
      if (p == null){
        return;
      }
      for (int x = 0; x < 8; x++){
          for (int y = 0; y < 8; y++){
            if (squares[x][y] != null && squares[x][y].color.equals(p.color)) {
              continue;
            }
              int[] move = {x, y};
              if (!p.isValidMove(move, this)){
                  continue;
              }
              int oldX = p.getX();
              int oldY = p.getY();
              Pieces captured = squares[x][y];
              squares[x][y] = p;
              squares[oldX][oldY] = null;
              p.setX(x);
              p.setY(y);
              boolean illegal = isInCheck(p.color);
              squares[oldX][oldY] = p;
              squares[x][y] = captured;
              p.setX(oldX);
              p.setY(oldY);
              if (!illegal){
                highlightSquare(x,y);
              }
          }
      }
  }
  public int[] findKing(String color) {
    for (int x = 0; x < 8; x++) {
      for (int y = 0; y < 8; y++) {
        Pieces p = squares[x][y];
        if (p != null && p.getType().equals("king") && p.color.equals(color)) {
          return new int[]{x, y};
        }
      }
    }
    return null;
  }

public boolean isSquareUnderAttack(int x, int y, String attackerColor) { //note: use this later when needing to highlight squares that can be captured
  for (int i = 0; i < 8; i++) {
    for (int j = 0; j < 8; j++) {
      Pieces p = squares[i][j];
      if (p != null && p.color.equals(attackerColor)) {
        if (p.getType().equals("pawn")) {
          int dx = Math.abs(x - i);
          int dy = y - j;
          int attackDir;
          if (p.color.equals("white")) {
            attackDir = -1;
          }
          else {
            attackDir = 1;
          }
          if (dx == 1 && dy == attackDir) {
            return true;
          }
        }
        else if (p.getType().equals("knight")){
          int dx = Math.abs(x - i);
          int dy = Math.abs(y - j);
          if ((dx == 2 && dy == 1) || (dx == 1 && dy == 2)) {
            return true;
          }
        }
        else if (p.getType().equals("king")){
          int dx = Math.abs(x - i);
          int dy = Math.abs(y - j);
          if ((dx <= 1 && dy <= 1) || (dx + dy == 0)) {
            return true;
          }
        }
        else {
          int dx = Math.abs(x - i);
          int dy = Math.abs(y - j);
          boolean isDiagonal = (dx == dy);
          boolean isStraight = (i == x || j == y);
          if (p.getType().equals("bishop") && !isDiagonal) {
            continue;
          }
          if (p.getType().equals("rook") && !isStraight) {
            continue;
          }
          if (p.getType().equals("queen") && !(isDiagonal|| isStraight)) {
            continue;
          }
          if (dx == 0 && dy == 0) {
            continue;
          }
          if (isPathClear(i,j,x,y)) {
            return true;
          }
        }
      }
    }
  }
  return false;
}
  public boolean isInCheck(String color) {
    int[] kingPos = findKing(color);
    if (kingPos == null) {
      return false;
    }
    String enemyColor;
    if (color.equals("white")) {
      enemyColor = "black";
    } else {
      enemyColor = "white";
    }
    return isSquareUnderAttack(kingPos[0], kingPos[1], enemyColor);
  }
  public boolean isCheckmate(String color) {
    if (!isInCheck(color)) {
      return false;
    }
    for (int x = 0; x < 8; x++) {
      for (int y = 0; y < 8; y++) {
        Pieces p = squares[x][y];
        if (p != null && p.color.equals(color)) {
          for (int nextX = 0; nextX < 8; nextX++) {
            for (int nextY = 0; nextY < 8; nextY++) {
              int[] to = {nextX, nextY};
              if (p.isValidMove(to, this)) {
                Pieces originalTarget = squares[nextX][nextY];
                int oldX = p.getX();
                int oldY = p.getY();
                boolean ogHasMoved = p.getHasMoved();
                squares[nextX][nextY] = p;
                squares[oldX][oldY] = null;
                p.setX(nextX);
                p.setY(nextY);
                boolean stillInCheck = isInCheck(color);
                squares[oldX][oldY] = p;
                squares[nextX][nextY] = originalTarget;
                p.setX(oldX);
                p.setY(oldY);
                p.setHasMoved(ogHasMoved);
                if (!stillInCheck) {
                  return false;
                }
              }
            }
          }
        }
      }
    }
    return true;
  }
  public void setPieceAt(int x, int y, Pieces p) {
    squares[x][y] = p;
    if (p != null) {
      p.setX(x);
      p.setY(y);
    }
  }
}
