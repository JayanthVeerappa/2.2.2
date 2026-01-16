/*
 * Activity 2.2.2
 *
 *  The PhraseSolver class the PhraseSolverGame
 */
import java.util.Scanner;
  
public class PhraseSolver
{
  /* your code here - attributes */
  private Player player1;
  private Player player2;
  private Board board;
  private boolean solved;

  /* your code here - constructor(s) */ 
  public PhraseSolver(){
    player1 = new Player();
    player2 = new Player();
    board = new Board();
    solved = false;
  }



  public void play()
  {
    solved = false;
    int currentPlayer = 1;

    Scanner input = new Scanner(System.in);
    
    while (solved == false) 
    {
      Player current;
      if(currentPlayer == 1){
        current = player1;
      } else {
        current = player2;
      }
      
      System.out.println("");
      System.out.println(player1.getName() + " Score: " + player1.getPoints());
      System.out.println(player2.getName() + " Score: " + player2.getPoints());
      System.out.println("");
      System.out.println("Current Player: " + current.getName());
      System.out.println("Phrase: " + board.getSolvedPhrase());
      System.out.println("Letter Value: " + board.getCurrentLetterValue() + " points");
      System.out.println("");
      System.out.print("Guess a letter or solve the phrase: ");
      
      String guess = input.nextLine();
      
      if(board.isSolved(guess)){
        solved = true;
        System.out.println("");
        System.out.println(current.getName() + " wins!");
        System.out.println("The phrase was: " + board.getPhrase());
        System.out.println("");
        System.out.println("Final Scores:");
        System.out.println(player1.getName() + ": " + player1.getPoints() + " points");
        System.out.println(player2.getName() + ": " + player2.getPoints() + " points");
      } else if(guess.length() == 1){
        boolean found = board.guessLetter(guess);
        if(found){
          current.addPoints(board.getCurrentLetterValue());
          System.out.println("");
          System.out.println("Correct! +" + board.getCurrentLetterValue() + " points");
          board.setLetterValue();
          
          String checkPhrase = board.getSolvedPhrase();
          boolean allGuessed = true;
          for(int i = 0; i < checkPhrase.length(); i++){
            if(checkPhrase.substring(i, i + 1).equals("_")){
              allGuessed = false;
            }
          }
          
          if(allGuessed == true){
            solved = true;
            System.out.println("");
            System.out.println(current.getName() + " wins!");
            System.out.println("The phrase was: " + board.getPhrase());
            System.out.println("");
            System.out.println("Final Scores:");
            System.out.println(player1.getName() + ": " + player1.getPoints() + " points");
            System.out.println(player2.getName() + ": " + player2.getPoints() + " points");
          }
        } else {
          System.out.println("");
          System.out.println("Incorrect letter. Switching players.");
          if(currentPlayer == 1){
            currentPlayer = 2;
          } else {
            currentPlayer = 1;
          }
          board.setLetterValue();
        }
      } else {
        System.out.println("");
        System.out.println("Incorrect phrase. Switching players.");
        if(currentPlayer == 1){
          currentPlayer = 2;
        } else {
          currentPlayer = 1;
        }
        board.setLetterValue();
      }
    } 
   
  }
  
}