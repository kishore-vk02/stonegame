import java.util.*;
public class stonegame {
    public static void main(String[]args){
      Scanner sc = new Scanner(System.in);
      int random = (int)(Math.random()*1000);
      int guess = -1;
      while(guess != random){
        System.out.println("Guess a number between 0 and 1000");
        guess = sc.nextInt();
        if(guess < random){
          System.out.println("Too low");
        }else if(guess > random){
          System.out.println("Too high");
        }else{
          System.out.println("You guessed it!");
        }
      }
    }
}
