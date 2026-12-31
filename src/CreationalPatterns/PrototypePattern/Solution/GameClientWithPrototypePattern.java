package CreationalPatterns.PrototypePattern.Solution;

import CreationalPatterns.PrototypePattern.Solution.GameBoard;
import CreationalPatterns.PrototypePattern.Solution.GamePiece;

public class GameClientWithPrototypePattern {

    public static void main(String[] args) {
        GameBoard gameBoard = new GameBoard();
        gameBoard.addPiece(new GamePiece("Red" , 1));
        gameBoard.addPiece(new GamePiece("Blue" , 5));

        gameBoard.showBoardState();
         /*
         1.Less Flexible
         2. Manual copy
         3.since this is client code , any change in game piece like if we introduce piece type which
         denotes if it opponents or his own , then for copying the state we need to change the code manually
         and therefore it is tightly coupled
         * */

        //checkpoint this state
        GameBoard copiedBoard = gameBoard.clone();

        System.out.println("Copied Board state");
        copiedBoard.showBoardState();
    }
}
