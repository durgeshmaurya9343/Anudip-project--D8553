// guessing no. game 
// import java.text.ListFormat;
import java.util.Random;
import java.util.Scanner;
import java.util.random.*;
class  guessingGame{
int scretNo;
int attempt;

  guessingGame() {
    Random ran= new Random();
    scretNo=ran.nextInt(100)+1;
    attempt=0;
    }
void startGame(){
    int guess;
    System.out.println("=====================");
    System.out.println("    GAME START    ");
    System.out.println("=====================");
    do { 
      Scanner sc= new Scanner(System.in);
      guess =sc.nextInt();  
      if(guess>scretNo){
        System.out.println("TOO HIGH");
      }else if(guess<scretNo){
    System.out.println("TOO LOW");
      }
      else{
        System.out.println("CONGRATULATION YOU WON !");
        System.out.println("NO OF ATTEMPT: ="+attempt);
        System.out.println("THE SCRENT NO WAS="+scretNo);
      }
      }while(guess !=scretNo);
      System.out.println("=========");
    System.out.println("    GAME OVER   ");
    System.out.println("=====================");
}
}
 public class guess{
    
    public static void main(String[] args) {
        guessingGame game=new  guessingGame();
        game.startGame();
    }
    
}
