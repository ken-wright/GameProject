/**
 *
 *
 * @author Ken Wright (entire class)
 */
package Project;
import Interfaces.BeadColour;

import java.util.ArrayList;

public class TestCommands {

    private ArrayList<String> commands;
    private Game game;


    public TestCommands(Game game){
        this.game = game;
        this.commands = new ArrayList<String>();


        commands.add("show all commands.");
        commands.add("go test.");
        commands.add("show rulebook.");
        commands.add("draw board.");
        commands.add("go interactive.");
        commands.add("clear.");
        commands.add("quit.");
        commands.add("show board.");
        commands.add("get black move.");
        commands.add("get white move.");

        // All commands for adding a black bead
        commands.add("add black bead to A1.");
        commands.add("add black bead to A2.");
        commands.add("add black bead to A3.");
        commands.add("add black bead to A4.");
        commands.add("add black bead to B1.");
        commands.add("add black bead to B2.");
        commands.add("add black bead to B3.");
        commands.add("add black bead to B4.");
        commands.add("add black bead to C1.");
        commands.add("add black bead to C2.");
        commands.add("add black bead to C3.");
        commands.add("add black bead to C4.");
        commands.add("add black bead to D1.");
        commands.add("add black bead to D2.");
        commands.add("add black bead to D3.");
        commands.add("add black bead to D4.");

        // All commands for adding a white bead
        commands.add("add white bead to A1.");
        commands.add("add white bead to A2.");
        commands.add("add white bead to A3.");
        commands.add("add white bead to A4.");
        commands.add("add white bead to B1.");
        commands.add("add white bead to B2.");
        commands.add("add white bead to B3.");
        commands.add("add white bead to B4.");
        commands.add("add white bead to C1.");
        commands.add("add white bead to C2.");
        commands.add("add white bead to C3.");
        commands.add("add white bead to C4.");
        commands.add("add white bead to D1.");
        commands.add("add white bead to D2.");
        commands.add("add white bead to D3.");
        commands.add("add white bead to D4.");

        // remove bead commands
        commands.add("remove bead from A1.");
        commands.add("remove bead from A2.");
        commands.add("remove bead from A3.");
        commands.add("remove bead from A4.");
        commands.add("remove bead from B1.");
        commands.add("remove bead from B2.");
        commands.add("remove bead from B3.");
        commands.add("remove bead from B4.");
        commands.add("remove bead from C1.");
        commands.add("remove bead from C2.");
        commands.add("remove bead from C3.");
        commands.add("remove bead from C4.");
        commands.add("remove bead from D1.");
        commands.add("remove bead from D2.");
        commands.add("remove bead from D3.");
        commands.add("remove bead from D4.");
    }

    /**
     * Prints every command that may be utilized within the game.
     */
    public void showAllCommands(){
        for (String s : commands) {
            System.out.println(s);
        }
    }

    /**
     * Takes user input from the console and checks through arrayList of commands for correspondence.
     * @param userInput
     */
    public void testCommandCaller(String userInput){
        //game.setChosenColour(!game.getChosenColour());

        switch (userInput){

            case "show all commands.":
                showAllCommands();
                break;

            case "show rulebook.":
                // call rulebook printer method
                break;

            case "draw board.":
                 game.passGameBoard().drawBoard(game);
                break;

            case "go interactive.":
                System.out.println("Going interactive...");
                break;

            case "clear.":
                game.passGameBoard().clearBoard();
                break;

            case "quit.":
                game.passHuman().quit();
                break;

            // non-functional when called right now
            case "show board.":
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        Spike spike = game.passGameBoard().getGameBoard()[j][i];
                        spike.toString();
                    }
                }
                break;

            // figure these out - AI based - see moodle instructions
            case "get black move.":
                System.out.println("Getting black move...");
                break;

            case "get white move.":
                System.out.println("Getting white move...");
                break;

            // All commands for adding a black bead
            case "add black bead to A1.":{
                Spike spike = game.passGameBoard().getGameBoard()[0][0];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to A2.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to A3.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to A4.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to B1.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][0];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to B2.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to B3.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to B4.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to C1.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][0];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to C2.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to C3.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to C4.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to D1.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][0];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to D2.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to D3.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}

            case "add black bead to D4.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.B);
                 
                break;}


            // All commands for adding a white bead - don't forget to add board redraw method for everything
            case "add white bead to A1.":{
                Spike spike = game.passGameBoard().getGameBoard()[0][0];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to A2.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to A3.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to A4.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to B1.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][0];
                game.passHuman().playerMove (spike, game);
                 
                break;}

            case "add white bead to B2.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to B3.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to B4.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to C1.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][0];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to C2.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to C3.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to C4.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to D1.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][0];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to D2.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][1];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to D3.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][2];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}

            case "add white bead to D4.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][3];
                game.passHuman().playerMoveTest(spike, game, BeadColour.W);
                 
                break;}


            // All commands for removing a bead - don't forget to add board redraw method for everything
            case "remove bead from A1.":{
                Spike spike = game.passGameBoard().getGameBoard()[0][0];
                spike.removeBead();
                 
                break;}

            case "remove bead from A2.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][1];
                spike.removeBead();
                 
                break;}

            case "remove bead from A3.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][2];
                spike.removeBead();
                 
                break;}

            case "remove bead from A4.": {
                Spike spike = game.passGameBoard().getGameBoard()[0][3];
                spike.removeBead();
                 
                break;}

            case "remove bead from B1.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][0];
                spike.removeBead();
                 
                break;}

            case "remove bead from B2.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][1];
                spike.removeBead();
                 
                break;}

            case "remove bead from B3.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][2];
                spike.removeBead();
                 
                break;}

            case "remove bead from B4.": {
                Spike spike = game.passGameBoard().getGameBoard()[1][3];
                spike.removeBead();
                 
                break;}

            case "remove bead from C1.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][0];
                spike.removeBead();
                 
                break;}

            case "remove bead from C2.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][1];
                spike.removeBead();
                 
                break;}

            case "remove bead from C3.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][2];
                spike.removeBead();
                 
                break;}

            case "remove bead from C4.": {
                Spike spike = game.passGameBoard().getGameBoard()[2][3];
                spike.removeBead();
                 
                break;}

            case "remove bead from D1.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][0];
                spike.removeBead();
                 
                break;}

            case "remove bead from D2.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][1];
                spike.removeBead();
                 
                break;}

            case "remove bead from D3.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][2];
                spike.removeBead();
                 
                break;}

            case "remove bead from D4.": {
                Spike spike = game.passGameBoard().getGameBoard()[3][3];
                spike.removeBead();
                 
                break;}

            default:
                System.out.println("Unknown command: " + userInput);
                break;
        }
    }



}