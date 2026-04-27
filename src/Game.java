import java.util.Scanner;
public class Game {
      
Board playeBoard;
Scanner keyboard;
public Game(){
     playeBoard=new Board();
     playeBoard.placeShip();
     keyboard=new Scanner(System.in);
}
public void start(){
    System.out.println("Welcome to battleship");
    // saving the random length of the ship
    int targetHits=playeBoard.getShipLength();
    // printing the hint at the first of the game 
    System.out.println("HINT : There is a hidden ship that is " +targetHits+" spaces long!");
    int hits=0;
    while(hits<targetHits){
        playeBoard.printBoard();
    
        // taking the Row variable requested by the player
        System.out.println("\n Enter  row to shoot at (0-9):");
        int rowGuess=keyboard.nextInt();
        // taking the Colume varibale requested by the player 
        System.out.println( " Enter a columne to shoot(0-9):");
        int colGuess=keyboard.nextInt();
        //sendig the players corrdinates to the main 
        System.out.println("\n Firning at "+ rowGuess + ","+ colGuess +"....");
        boolean isHit=playeBoard.checkShot(rowGuess,colGuess);
        // if it is hit we need to save it 
        if (isHit== true){
            hits++;
        }
    }
    System.out.println("\n Congratualtion!!! you sunk my battleship");
    playeBoard.printBoard();
}


}
