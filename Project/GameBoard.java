/**
 * TO DO:
 * Create a DrawBoard method, drawing something similar to the example one on moodle, or
 * something simpler.
 *
 * Create a goGUI command that calls drawBoard
 *
 * Need a way for each time a bead is played to draw the board again, updating it.
 *
 */
package Project;

import Interfaces.BeadColour;
public class GameBoard {

    private Spike[][] gameBoard;

    /**
     * Creates a game board of 16 spike using a 2D Spike array, each spike has its own
     * reference coordinate.
     * @author Ken Wright
     */
    public GameBoard(){
        this.gameBoard = new Spike[4][4];
        Spike A1 = new Spike();
        Spike A2 = new Spike();
        Spike A3 = new Spike();
        Spike A4 = new Spike();
        Spike B1 = new Spike();
        Spike B2 = new Spike();
        Spike B3 = new Spike();
        Spike B4 = new Spike();
        Spike C1 = new Spike();
        Spike C2 = new Spike();
        Spike C3 = new Spike();
        Spike C4 = new Spike();
        Spike D1 = new Spike();
        Spike D2 = new Spike();
        Spike D3 = new Spike();
        Spike D4 = new Spike();
        gameBoard[0][0] = A1;
        gameBoard[0][1] = A2;
        gameBoard[0][2] = A3;
        gameBoard[0][3] = A4;
        gameBoard[1][0] = B1;
        gameBoard[1][1] = B2;
        gameBoard[1][2] = B3;
        gameBoard[1][3] = B4;
        gameBoard[2][0] = C1;
        gameBoard[2][1] = C2;
        gameBoard[2][2] = C3;
        gameBoard[2][3] = C4;
        gameBoard[3][0] = D1;
        gameBoard[3][1] = D2;
        gameBoard[3][2] = D3;
        gameBoard[3][3] = D4;
    }

    /**
     * Call method for the game board to use in other classes.
     * @return Spike[][]
     * @author Ken Wright
     */
    public Spike[][] getGameBoard() {
        return gameBoard;
    }

    /**
     * Draws the game board.
     * Note: can draw spikes with | using if ( indexes are null) S.O.Pln "|" on the board.
     * @author Vedant Angre
     */
    public void drawBoard(Game game) {
        int levels = 4; // The number of levels deep (rows in your case)
        int height = 4; // The height of each stack of vertical bars
        int width = 4;  // The width of the board (number of stacks)

        // Print the board from the top down
        for (int level = 0; level < levels; level++) {
            // Print the vertical bars for each level
            for (int h = 0; h < height; h++) {
                // Print leading spaces for the 3D effect
                for (int space = 0; space < (levels - level - 1) * 2; space++) {
                    System.out.print(" ");
                }

                // Print the spikes with beads or empty spaces
                for (int w = 0; w < width; w++) {
                    Spike spike = gameBoard[level][w];
                    System.out.print("|");

                    // Check and print bead or space
                    if (spike.height() > (height - h - 1)) {
                        BeadColour bead = spike.beadColourAt(height - h - 1);
                        if (bead != null) {
                            // Check the chosen bead color
                            if(game.getIsTestMode()) {
                                BeadColour testModeBead = spike.beadColourAt(height - h - 1);
                                System.out.print(testModeBead);
                            }
                            else{System.out.print((game.getChosenColour() ? "B" : "W"));}

                        } else {
                            System.out.print(" ");
                        }
                    } else {
                        System.out.print(" ");
                    }

                    // Print the space between spikes
                    System.out.print("        "); // Eight spaces
                }
                System.out.println(); // go to the next line
            }

            // Print the base-line after each level
            for (int space = 0; space < (levels - level - 1) * 2; space++) {
                System.out.print(" "); // Leading spaces for 3D effect
            }
            for (int w = 0; w < width; w++) {
                System.out.print("--------"); // Eight dashes
            }
            System.out.println(); // go to the next line
        }
    }




    /**
     * Clears the entire game board by looping through all 16 spikes and using the clear method
     * from the spike class.
     * @author Ken Wright
     */
    public void clearBoard(){
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Spike spike = gameBoard[j][i];
                gameBoard[j][i].clear();
            }
        }
    }


}