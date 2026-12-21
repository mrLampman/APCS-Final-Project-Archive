# APCS2 Final Project
### Directions for compiling/running
To compile, type `javac *.java` into the command line, then to run the program, type `java Chess.java`.

### Directions for using: (orgive me, these are carbon copy the instructions i wrote for the project) 
When the program is running, White is prompted to go first, so select a piece from white's side, then enter a location with a letter ranging from a-h and a number ranging from 1-8. Then you'll be prompted with move to where you insert another location in the same format to move your selected chess piece. There are highlights on the places that you can move the selected piece to. If you enter a location that your opponent's piece is on it prompts that is not your piece and if the location is empty then it prompts no piece there. If you enter an invalid moving location it says invalid destination and if you move the selected piece to a location they can't move to it says that that piece cannot move there. There are also checks for when your king is in check or checkmate.

### Background Context:
Built as a two-person final project for AP Computer Science. My partner and I collaborated on designing the programming as well as debugging; my primary focus was on game logic for the chess board itself, enforcing rules are followed, promotions, as well as rendering the board itself in the terminal, while my partner focused on logic for each specific type of piece as well as special rules in chess.
