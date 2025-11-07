package Project;

/**
 * TO DO: rewrite every single one of these to something simpler to write for efficiency.
 *
 * @author Ken Wright (entire class)
 */

import Interfaces.BeadColour;

import java.util.ArrayList;

public class InteractiveCommands {

    private ArrayList<String> commands;
    private Game game;


    public InteractiveCommands(Game game){
       this.game = game;
        this.commands = new ArrayList<String>();


        commands.add("show all commands");
        commands.add("go test mode");
        commands.add("show rulebook.");
        commands.add("draw board.");
        commands.add("go interactive.");
        commands.add("clear.");
        commands.add("quit");
        commands.add("show board");
        commands.add("get black move");
        commands.add("get white move");

        // All commands for adding a black bead
        commands.add("+ B A1");
        commands.add("+ B A2");
        commands.add("+ B A3");
        commands.add("+ B A4");
        commands.add("+ B B1");
        commands.add("+ B B2");
        commands.add("+ B B3");
        commands.add("+ B B4");
        commands.add("+ B C1");
        commands.add("+ B C2");
        commands.add("+ B C3");
        commands.add("+ B C4");
        commands.add("+ B D1");
        commands.add("+ B D2");
        commands.add("+ B D3");
        commands.add("+ B D4");

        // All commands for adding a white bead
        commands.add("+ W A1");
        commands.add("+ W A2");
        commands.add("+ W A3");
        commands.add("+ W A4");
        commands.add("+ W B1");
        commands.add("+ W B2");
        commands.add("+ W B3");
        commands.add("+ W B4");
        commands.add("+ W C1");
        commands.add("+ W C2");
        commands.add("+ W C3");
        commands.add("+ W C4");
        commands.add("+ W D1");
        commands.add("+ W D2");
        commands.add("+ W D3");
        commands.add("+ W D4");

        // remove bead commands
        commands.add("- A1");
        commands.add("- A2");
        commands.add("- A3");
        commands.add("- A4");
        commands.add("- B1");
        commands.add("- B2");
        commands.add("- B3");
        commands.add("- B4");
        commands.add("- C1");
        commands.add("- C2");
        commands.add("- C3");
        commands.add("- C4");
        commands.add("- D1");
        commands.add("- D2");
        commands.add("- D3");
        commands.add("- D4");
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
     *
     */
    public void interactiveCommandCaller(String userInput){
        switch (userInput){

            case "show all commands":
                showAllCommands();
                break;

            case "show rulebook":
                // call rulebook printer method
                break;

            case "draw board":
                 game.passGameBoard().drawBoard(game);
                break;

            case "go interactive":
                System.out.println("Going interactive...");
                break;

            case "clear":
                game.passGameBoard().clearBoard();
                break;

            case "quit":
                game.passHuman().quit();
                break;

            // non-functional when called right now
            case "show board":
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        Spike spike = game.passGameBoard().getGameBoard()[j][i];
                        spike.toString();
                    }
                }
                break;

            // All commands for adding a black bead - don't forget to add board redraw method for everything
            case "+ B A1":{
                Spike spike = game.passGameBoard().getGameBoard()[0][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B A2": {
                Spike spike = game.passGameBoard().getGameBoard()[0][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B A3": {
                Spike spike = game.passGameBoard().getGameBoard()[0][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B A4": {
                Spike spike = game.passGameBoard().getGameBoard()[0][3];
                game.passHuman().playerMove(spike, game);
                
                break;}

            case "+ B B1": {
                Spike spike = game.passGameBoard().getGameBoard()[1][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B B2": {
                Spike spike = game.passGameBoard().getGameBoard()[1][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B B3": {
                Spike spike = game.passGameBoard().getGameBoard()[1][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B B4": {
                Spike spike = game.passGameBoard().getGameBoard()[1][3];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B C1": {
                Spike spike = game.passGameBoard().getGameBoard()[2][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B C2": {
                Spike spike = game.passGameBoard().getGameBoard()[2][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B C3": {
                Spike spike = game.passGameBoard().getGameBoard()[2][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B C4": {
                Spike spike = game.passGameBoard().getGameBoard()[2][3];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B D1": {
                Spike spike = game.passGameBoard().getGameBoard()[3][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B D2": {
                Spike spike = game.passGameBoard().getGameBoard()[3][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B D3": {
                Spike spike = game.passGameBoard().getGameBoard()[3][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ B D4": {
                Spike spike = game.passGameBoard().getGameBoard()[3][3];
                game.passHuman().playerMove(spike, game);
                 
                break;}


            // All commands for adding a white bead - don't forget to add board redraw method for everything
            case "+ W A1":{
                Spike spike = game.passGameBoard().getGameBoard()[0][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W A2": {
                Spike spike = game.passGameBoard().getGameBoard()[0][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W A3": {
                Spike spike = game.passGameBoard().getGameBoard()[0][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W A4": {
                Spike spike = game.passGameBoard().getGameBoard()[0][3];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W B1": {
                Spike spike = game.passGameBoard().getGameBoard()[1][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W B2": {
                Spike spike = game.passGameBoard().getGameBoard()[1][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W B3": {
                Spike spike = game.passGameBoard().getGameBoard()[1][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W B4": {
                Spike spike = game.passGameBoard().getGameBoard()[1][3];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W C1": {
                Spike spike = game.passGameBoard().getGameBoard()[2][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W C2": {
                Spike spike = game.passGameBoard().getGameBoard()[2][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W C3": {
                Spike spike = game.passGameBoard().getGameBoard()[2][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W C4": {
                Spike spike = game.passGameBoard().getGameBoard()[2][3];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W D1": {
                Spike spike = game.passGameBoard().getGameBoard()[3][0];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W D2": {
                Spike spike = game.passGameBoard().getGameBoard()[3][1];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W D3": {
                Spike spike = game.passGameBoard().getGameBoard()[3][2];
                game.passHuman().playerMove(spike, game);
                 
                break;}

            case "+ W D4": {
                Spike spike = game.passGameBoard().getGameBoard()[3][3];
                game.passHuman().playerMove(spike, game);
                 
                break;}


            // All commands for removing a bead - don't forget to add board redraw method for everything
            case "- A1":{
                Spike spike = game.passGameBoard().getGameBoard()[0][0];
                spike.removeBead();
                 
                break;}

            case "- A2": {
                Spike spike = game.passGameBoard().getGameBoard()[0][1];
                spike.removeBead();
                 
                break;}

            case "- A3": {
                Spike spike = game.passGameBoard().getGameBoard()[0][2];
                spike.removeBead();
                 
                break;}

            case "- A4": {
                Spike spike = game.passGameBoard().getGameBoard()[0][3];
                spike.removeBead();
                 
                break;}

            case "- B1": {
                Spike spike = game.passGameBoard().getGameBoard()[1][0];
                spike.removeBead();
                 
                break;}

            case "- B2": {
                Spike spike = game.passGameBoard().getGameBoard()[1][1];
                spike.removeBead();
                 
                break;}

            case "- B3": {
                Spike spike = game.passGameBoard().getGameBoard()[1][2];
                spike.removeBead();
                 
                break;}

            case "- B4": {
                Spike spike = game.passGameBoard().getGameBoard()[1][3];
                spike.removeBead();
                 
                break;}

            case "- C1": {
                Spike spike = game.passGameBoard().getGameBoard()[2][0];
                spike.removeBead();
                 
                break;}

            case "- C2": {
                Spike spike = game.passGameBoard().getGameBoard()[2][1];
                spike.removeBead();
                 
                break;}

            case "- C3": {
                Spike spike = game.passGameBoard().getGameBoard()[2][2];
                spike.removeBead();
                 
                break;}

            case "- C4": {
                Spike spike = game.passGameBoard().getGameBoard()[2][3];
                spike.removeBead();
                 
                break;}

            case "- D1": {
                Spike spike = game.passGameBoard().getGameBoard()[3][0];
                spike.removeBead();
                 
                break;}

            case "- D2": {
                Spike spike = game.passGameBoard().getGameBoard()[3][1];
                spike.removeBead();
                 
                break;}

            case "- D3": {
                Spike spike = game.passGameBoard().getGameBoard()[3][2];
                spike.removeBead();
                 
                break;}

            case "- D4": {
                Spike spike = game.passGameBoard().getGameBoard()[3][3];
                spike.removeBead();
                 
                break;}

            default:
                System.out.println("Unknown command: " + userInput);
                break;
        }
    }



}