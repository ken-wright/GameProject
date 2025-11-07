package Project;

import Interfaces.BeadColour;


public class Game {

    private GameBoard gameBoard;
    private Human human;
    private boolean humanTurn;
    private boolean chosenBeadColour; // Current chosen color (for interactive mode)
    private boolean isTestMode;

    /**
     * Creates a new Game board of 16 spikes with coordinates to reference them.
     * @author Ken Wright
     */
    public Game() {
        this.human = new Human();
        this.gameBoard = new GameBoard();
        this.humanTurn = true;
        this.chosenBeadColour = false;
        this.isTestMode = false;
    }

    /**
     * Calls all checks for winning combinations
     *
     * @author Ken Wright
     */
    public boolean checkAllWin() {
        if (checkHorizontalWin() || checkVerticalWin() || checkDiagonalWin()) {
            
            return true;
        }
        return false;
    }

    /**
     * Checks every x and y combination of horizontal wins of the same height.
     *
     * @return boolean
     * @author Ken Wright
     */
    public boolean checkHorizontalWin() {
        Spike[][] board = gameBoard.getGameBoard();
        for (int j = 0; j < 4; j++) {
            // Checks for horizontal wins of the same height (x-axis of board)
            if (checkLineForWin(board[j][0], board[j][1], board[j][2], board[j][3])) {
                return true;
            }
            // Checks for horizontal wins of the same height (y-axis of board)
            if (checkLineForWin(board[0][j], board[1][j], board[2][j], board[3][j])) {
                return true;
            }
            // Checking for horizontal diagonal wins (staircase on x-axis of board)
            if (checkWinStaircase(board[j][0], board[j][1], board[j][2], board[j][3])) {
                return true;
            }
            // Checking for horizontal diagonal wins (staircase on y-axis of board)
            if (checkWinStaircase(board[0][j], board[1][j], board[2][j], board[3][j])) {
                return true;
            }

        }
        return false;
    }

    /**
     * Goes through each spike (16) and checks if every bead colour matches on each individual
     * spike.
     *
     * @return boolean
     * @author Ken Wright
     */
    public boolean checkVerticalWin() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Spike currentSpike = gameBoard.getGameBoard()[j][i];
                // Check if the current spike has at least four beads
                if (currentSpike.height() >= 4) {
                    BeadColour currentBead = gameBoard.getGameBoard()[j][i].beadColourAt(0);
                    if (currentBead != null &&
                            currentBead == gameBoard.getGameBoard()[j][i].beadColourAt(1) &&
                            currentBead == gameBoard.getGameBoard()[j][i].beadColourAt(2) &&
                            currentBead == gameBoard.getGameBoard()[j][i].beadColourAt(3)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Uses the checkLineForWin method for the two ways a player can win diagonally where
     * the beads are all at the same level.
     *
     * @return boolean
     * @author Ken Wright
     */
    public boolean checkDiagonalWin() {
        Spike[][] board = gameBoard.getGameBoard();
            // Handles diagonal wins at same level (A1 - D4)
            if (checkLineForWin(board[0][0], board[1][1], board[2][2], board[3][3])) {
                return true;
            }
            // Handles diagonal wins at same level (D1 - A4)
            else if (checkLineForWin(board[0][3], board[1][2], board[2][1], board[3][0])) {
                return true;
            }
            //  Handles special cases of diagonal wins of the above two checks (staircases)
            else if (checkWinStaircase(board[0][0], board[1][1], board[2][2], board[3][3])) {
                return true;
            }
            else if (checkWinStaircase(board[0][3], board[1][2], board[2][1], board[3][0])) {
                return true;
            }
            return false;
        }


    /**
     * Takes 4 separate spikes and compares each bead at each index, checking for wins
     * horizontally at all heights so long as the spikes are not empty. Used as a base of other check win
     * methods to keep things cohesive.
     *
     * @param s1 Spike
     * @param s2 Spike
     * @param s3 Spike
     * @param s4 Spike
     * @return boolean
     * @author Ken Wright
     */
    public boolean checkLineForWin(Spike s1, Spike s2, Spike s3, Spike s4) {
        if (!s1.isEmpty() && !s2.isEmpty() && !s3.isEmpty() && !s4.isEmpty()) {
            for (int i = 0; i < 4; i++) {
                if (s1.beadColourAt(i) != null && s1.beadColourAt(i).equals(s2.beadColourAt(i)) &&
                        s1.beadColourAt(i).equals(s3.beadColourAt(i)) &&
                        s1.beadColourAt(i).equals(s4.beadColourAt(i))) {
                    return true;
                }
            }
        }
        return false;
    } 


    /**
     * Checks the case of a diagonal win, where each bead is one higher than the next, as well
     * as staircase horizontal wins, used to be implemented in the checkHorizontalWin method.
     *
     * @return boolean
     * @author Ken Wright
     */
    public boolean checkWinStaircase(Spike s1, Spike s2, Spike s3, Spike s4) {
        if (!s1.isEmpty() && !s2.isEmpty() && !s3.isEmpty() && !s4.isEmpty()) {
            // Diagonal (ascending staircase)
            if (s1.beadColourAt(0) == s2.beadColourAt(1) &&
                    s1.beadColourAt(0) == s3.beadColourAt(2) &&
                    s1.beadColourAt(0) == s4.beadColourAt(3)) {
                return true;
            }
            // Diagonal (descending staircase)
            else if (s1.beadColourAt(3) == s2.beadColourAt(2) &&
                    s1.beadColourAt(3) == s3.beadColourAt(1) &&
                    s1.beadColourAt(3) == s4.beadColourAt(0)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks through every spike on the board to see if it is full, if every spike is full,
     * game ends in a draw.
     * @return boolean
     * @author Ken Wright
     */
    public void isDraw(){
        int spikeFullCount = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Spike spike = gameBoard.getGameBoard()[j][i];
                if(spike.isFull()){
                    spikeFullCount++;
                }
            }
        }
        if (spikeFullCount == 16){
            System.out.println("Tie game!");
            System.exit(0);
        }
    }
    
    
    public BeadColour getWinner() {
        if (checkAllWin()) {
            return BeadColour.W; // Assuming human player is always white
        } else {
            return null; // Game is not over or ended in a draw
        }
    }
    
    public boolean isGameOver() {
        if (checkAllWin() == true) {
    	return true;
    }else {
    	return false;
    }
    }
    
    // Method to toggle the turn between human and AI
    public boolean toggleTurn() {
        humanTurn = !humanTurn;
        return true;
    } 

    // Method to check if it's the human's turn
    public boolean humanTurn() {
        return humanTurn;
    }
    
    
    /**
     * This block of code implements Ai logic.
     *  
     *  @author Himanshu Maonj Parmar
     */
    public void aiMove() {
        // This block of code checks for winning move.
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Spike currentSpike = gameBoard.getGameBoard()[i][j];
                if (!currentSpike.isFull()) {
                    currentSpike.addBead(BeadColour.B);
                    if (checkAllWin()) {
                        return; // If winning move is found
                    }
                    currentSpike.removeBead(); // Undo move
                }
            }
        }

        // This block of code checks for blocking move
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Spike currentSpike = gameBoard.getGameBoard()[i][j];
                if (!currentSpike.isFull()) {
                    currentSpike.addBead(BeadColour.W); // Assume opponent's move
                    if (checkAllWin()) {
                        currentSpike.removeBead(); // Undo move
                        currentSpike.addBead(BeadColour.B); // Makes the blocking move
                        return;
                    }
                    currentSpike.removeBead(); // Undo move
                }
            }
        }

        // This makes a random move
        while (true) {
            int row = (int) (Math.random() * 4);
            int col = (int) (Math.random() * 4);
            Spike randomSpike = gameBoard.getGameBoard()[row][col];
            if (!randomSpike.isFull()) {
                randomSpike.addBead(BeadColour.B);
                return;
            }
        }
    }
    
    
    // This block of code uses same logic as above but instead of placing a bead it suggests the generated coordinate to the player.
    public void aiSuggestions(Game game) {
        // Check for winning move suggestions
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Spike currentSpike = game.passGameBoard().getGameBoard()[i][j];
                if (!currentSpike.isFull()) {
                    currentSpike.addBead(BeadColour.B);
                    if (game.checkAllWin()) {
                        System.out.println("Suggestion: Making a move at (" + i + ", " + j + ") will result in a win.");
                    }
                    currentSpike.removeBead(); // Undo move
                }
            }
        }

        // Check for blocking move suggestions
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Spike currentSpike = game.passGameBoard().getGameBoard()[i][j];
                if (!currentSpike.isFull()) {
                    currentSpike.addBead(BeadColour.W); // Assume opponent's move
                    if (game.checkAllWin()) {
                        System.out.println("Suggestion: Making a move at (" + i + ", " + j + ") will block the opponent from winning.");
                    }
                    currentSpike.removeBead(); // Undo move
                }
            }
        }

    }
    
    

    
    
    
    
    

    /**
     * Another game board getter to be used for commands
     * @return GameBoard
     * @author Ken Wright
     */
    public GameBoard passGameBoard() {
        return this.gameBoard;
    }


    /**
     * getter method to be used for the commands class
     * @return Human
     * @author Ken Wright
     */
    public Human passHuman(){
        return this.human;
    }

    // Method to set the chosen color explicitly
    public void setChosenColour(boolean colour) {
        this.chosenBeadColour = colour;
    }



    // Method to get the chosen color (for interactive mode)
    public boolean getChosenColour() {
        return chosenBeadColour;
    }

    public boolean getIsTestMode(){
        return isTestMode;
    }

    public void setTestMode(boolean b){
        isTestMode = b;
    }




}