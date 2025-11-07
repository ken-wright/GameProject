package Project;
import Interfaces.BeadColour;
import Interfaces.Player;


public class Human implements Player {

    private boolean isHumanTurn = true;


    public Human() {

    }

    /**
     * Checks if the spike is full before the player can add a bead and that it is the human
     * player's turn, then adds the bead and sets the human turn boolean value to false,
     * which is the activator for the AI player component.
     * @param s Spike
     * @author Ken Wright
     */
    @Override
    public void playerMove(Spike s, Game game) {
        if (game.getChosenColour()) {
            if (!s.isFull()) { // *****add && isHumanTurn as well - when Ai is implemented*****
                s.addBead(BeadColour.B);
                game.passGameBoard().drawBoard(game);

                if (game.checkAllWin()) {
                    System.exit(0);
                }

                game.isDraw();
                isHumanTurn = false;
                // check wins and check if draw game
                System.out.println("Done.");
            } else {
                System.out.println("Impossible.");
            }
        }
        if (game.getChosenColour() == false) {
            if (!s.isFull() && isHumanTurn) { // *****add && isHumanTurn as well - when Ai is implemented*****
                s.addBead(BeadColour.W);
                game.passGameBoard().drawBoard(game);
                if (game.checkAllWin()) {
                    System.exit(0);
                }

                game.isDraw();
                isHumanTurn = false;
                // check wins and check if draw game
                System.out.println("Done.");
            } else {
                System.out.println("Impossible.");
            }
        }
    }

    /**
     *
     * @param s
     * @param game
     * @param beadColour
     */
    public void playerMoveTest(Spike s, Game game, BeadColour beadColour) {
        if (!s.isFull()) {
            s.addBead(beadColour);
            game.passGameBoard().drawBoard(game);
            if (game.checkAllWin()) {
                System.exit(0);
            }
            game.isDraw();
            isHumanTurn = false;
            System.out.println("Done.");
        } else {
            System.out.println("Impossible.");
        }
    }

    /**
     * Calls the removeBead method in Spike, which takes the bead off the highest point
     * of the spike.
     * @param s Spike
     * @author Ken Wright
     */
     @Override
     public void removeBead(Spike s) {
            s.removeBead();
            }


    /**
     * Quits the game by using the boolean gameRunning value from the Game class
     * @author Ken Wright
     */
    public void quit() {
        System.out.println("Player has quit the game.");
        System.exit(0);
    }



  }