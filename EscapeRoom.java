/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;
    int penalty = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      /* TODO: get all the commands working */
	  /* Your code here */
      int incrx = 0;
      int incry = 0;
      String input = in.nextLine();
      if (input.equals("help") || input.equals("?"))
      {
        System.out.println("Valid commands are: ");
        for (String command : validCommands)
        {
          System.out.print(command + " ");
        }
        System.out.println(" ");
      }

      if (!input.equals("right") && !input.equals("left") && !input.equals("up") && !input.equals("down") &&
          !input.equals("r") && !input.equals("l") && !input.equals("u") && !input.equals("d") &&
          !input.equals("jump") && !input.equals("jr") && !input.equals("jumpleft") && !input.equals("jl") &&
          !input.equals("jumpup") && !input.equals("ju") && !input.equals("jumpdown") && !input.equals("jd") &&
          !input.equals("pickup") && !input.equals("p") && !input.equals("quit") && !input.equals("q") &&
          !input.equals("replay") && !input.equals("help") && !input.equals("?"))
      {
        System.out.println(input + " is not a valid command. Type help or ? for a list of valid commands.");
      }

      if (input.equals("right") || input.equals("r"))
      {
        px += m;
        incrx += m;
      }
      else if (input.equals("left") || input.equals("l"))
      {
        px -= m;
        incrx -= m;
      }
      else if (input.equals("up") || input.equals("u"))
      {
        py -= m;
        incry -= m;
      }
      else if (input.equals("down") || input.equals("d"))
      {
        py += m;
        incry += m;
      }
      else if (input.equals("jump") || input.equals("jr"))
      {
        px += 2 * m;
        incrx += 2*m;
      }
      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        px -= 2 * m;
        incrx -= 2*m;

      }
      else if (input.equals("jumpup") || input.equals("ju"))
      {
        py -= 2 * m;
        incry -= 2 * m;

      }
      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        py += 2 * m;
        py += 2 * m;
//Makes user able to pick up prizes by typing "pickup" or "p" into the terminal - Done by Bhargava
      }
	    else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }
		//Every square you move it checks whether that it has a trap or not using the isTrap method. 
     //Then it makes the accurate score change with the springTrap method - Done by Bhargava
      if (game.isTrap(px, py))
      {
        score += game.springTrap(px, py);
      }
      score += game.movePlayer(incrx, incry);
      System.out.println("penalty=" + penalty);
      if (input.equals("q") || input.equals("quit")) {
        play = false;
      }
      px = 0;
      py = 0;
    }

  

    score += game.endGame();
    in.close();
    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}

        
