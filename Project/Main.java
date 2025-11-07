package Project;
import java.util.Scanner;

/**
 *
 * @author Ken Wright
 */
public class Main {

    public static void main(String[] args) {


        Game game = new Game();
        TestCommands tCommands = new TestCommands(game);
        InteractiveCommands iCommands = new InteractiveCommands(game);
        Scanner scanner = new Scanner(System.in);


        System.out.println("Welcome to Score 4: FYI: the top left corner is coordinate A1.");
        System.out.println("Please type either \"go test\" or \"go interactive\"");
        String modeSelector = scanner.nextLine();


        // System.out.println("Note: if you try to add a bead that is not the colour you picked, it will add you colour.");



        if (modeSelector.equals("go test")) {
            game.setTestMode(true);
            System.out.println("Testing mode beginning...");
            while (true) {
                System.out.print("Enter a command:");
                String input = scanner.nextLine();
                tCommands.testCommandCaller(input);
            }

        } else if (modeSelector.equals("go interactive")) {

            System.out.println("Please choose your color :type either \"B\" or \"W\":");
            String colourSelector = scanner.nextLine();
            if (colourSelector.equals("B")) {
                game.setChosenColour(true);

            } else if (colourSelector.equals("W")) {
                game.setChosenColour(false);

            } else {
                System.out.println("Invalid color selection. Please choose either \"B\" or \"W\".");
                return; // Exits the program if an invalid color is selected
            }

            System.out.println("Chosen color: " + (game.getChosenColour()? "Black": "White"));
            
            // Interactive mode game loop
           
                if (game.checkAllWin() == false)
                    game.aiSuggestions(game);
                    System.out.print("Your move: ");
                    String input = scanner.nextLine();
                    iCommands.interactiveCommandCaller(input);
                
                    System.out.println("AI's move:");
                    game.aiMove();
                    game.toggleTurn();
                
                    
                game.checkAllWin(); // Check for win after each move


            // Print the winner
            System.out.println("Game over. Winner: " + game.getWinner());
        } else {
            System.out.println("Invalid mode selection. Please choose either \"go test\" or \"go interactive\".");
        }
    
        scanner.close(); // Close the scanner to prevent resource leak
    }


        
    }
    
    
