import java.util.Scanner;
public class GameLogic {
  private ChessBoard board;
  private boolean isWhiteTurn;
  private Scanner userInput;
  public GameLogic() {
    this.board = new ChessBoard();
    this.isWhiteTurn = true;
    this.userInput = new Scanner(System.in);
  }
  public int[] parseInput() {
    String input = userInput.next().toLowerCase();
    if (input.length() != 2) {
      return null;
    }
    int x = input.charAt(0) - 'a';
    int y = 8 - Character.getNumericValue(input.charAt(1));
    if (x < 0 || x > 7 || y < 0 || y > 7) {
      return null;
    }
    return new int[]{x, y};
  }
  private void executeMove(int[] og, int[] dest) {
    Pieces p = board.getPieceAt(og[0],og[1]);
    Pieces target = board.getPieceAt(dest[0],dest[1]);
    if (target != null && target.color.equals(p.color)) {
      System.out.println("You cannot capture your own piece!");
      return;
    }
    if (p == null) {
      System.out.println("No piece at that location, try again.");
      return;
    }
    if (target != null) {
      if (target.getType().equals("king")) {
        System.out.println("ILLLEGAL: You cannot capture the King!");
        return;
      }
    }
    String colorNeeded;
    if (isWhiteTurn) {
      colorNeeded = "white";
    }
    else {
      colorNeeded = "black";
    }
    if (!p.color.equals(colorNeeded)) {
      System.out.println("That is not your piece!");
      return;
    }
    if (p.isValidMove(dest, board)) {
      Pieces capturedPiece = board.getPieceAt(dest[0], dest[1]);
      boolean originalHasMoved = p.getHasMoved();
      board.movePiece(og, dest);
      if (board.isInCheck(colorNeeded)) {
        System.out.println("ILLEGAL: You cannot leave your King in check!");
        board.setPieceAt(og[0], og[1], p);
        p.setX(og[0]);
        p.setY(og[1]);
        board.setPieceAt(dest[0], dest[1], capturedPiece);
        p.setHasMoved(originalHasMoved);
        return;
      }
      board.clearHighlights();
      isWhiteTurn = !isWhiteTurn;
      }
    else {
      System.out.println("Error: The " + p.getSymbol() + " cannot move there.");
    }
  }
  public void start() {
    while (true) {
      board.display();
      if (isWhiteTurn) {
        System.out.println("\nWHITE'S TURN");
        System.out.print("Select piece (e.g., e4): ");
      }
      else {
        System.out.println("\nBLACK'S TURN");
        System.out.print("Select piece (e.g., e4): ");
      }
      int[] og = parseInput();
      if (og == null) {
        System.out.println("Invalid input! Use a-h and 1-8.");
        continue;
      }
      Pieces p = board.getPieceAt(og[0], og[1]);
      if (p ==null){
          System.out.println("No piece there!");
          continue;
      }
      String currentColor;
      if (isWhiteTurn) {
        currentColor = "white";
      } else {
        currentColor = "black";
      }
      if (!p.color.equals(currentColor)) {
        System.out.println("That is not your piece!");
        continue;
      }
      board.clearHighlights();
      board.highlightLegalMoves(p);
      board.display();
      System.out.print("Move to (e.g., e4): ");
      int[] dest = parseInput();
      if (dest == null) {
        System.out.println("Invalid destination!");
        continue;
      }
      executeMove(og, dest);
      String nextColor;
      if (isWhiteTurn) {
       nextColor = "white";
       } else {
        nextColor = "black";
       }
       if (board.isInCheck(nextColor)) {
         board.display();
        if (board.isCheckmate(nextColor)) {
          if (nextColor.equals("white"))
            System.out.println("CHECKMATE! WHITE WINS!");
          } else {
            System.out.println("CHECKMATE! BLACK WINS!");
          }
          break; // End the game
        }
        System.out.println("WARNING: YOUR KING IS IN CHECK!");
      }
    //notes to self: setup a chessboard with appropiate pieces for both black and white
    //later on get a display on the terminal
  }
}
