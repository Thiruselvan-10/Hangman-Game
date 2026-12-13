import java.util.Scanner;
import java.util.ArrayList;
public class Hangman {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String word = "Pizza";
    int wrongGuess = 0;
    
    ArrayList<Character> list = new ArrayList<>();
    for(int i = 0; i < word.length(); i++){
      list.add('_');
    }
    for(char c : list){
      System.out.print(c + " ");
    }
    System.out.println();
    while(wrongGuess <= 6){
    System.out.println(hangman(wrongGuess));
    System.out.print("Enter the guess: ");
    char guess = scanner.next().toLowerCase().charAt(0);
    if(word.toLowerCase().contains(String.valueOf(guess))){
      for(int i = 0; i < word.length(); i++){
        if(word.toLowerCase().charAt(i) == guess){
          list.set(i, guess);
        }
      }
      for(char c : list){
        System.out.print(c + " ");
      }
      
    }else{
      wrongGuess++;
      
    }
   
    }
    scanner.close();
  }

 

  static String hangman(int wrongGuess){
    return switch(wrongGuess){
      case 0 -> """


      """;

      case 1 -> """
                o


      """;

      case 2 -> """
              o
              |

      """;

      case 3 -> """
             o
            /|

      """;

      case 4 -> """
             o
            /|\\

      """;
      
      case 5 -> """
             o
            /|\\
            /
      """;

      case 6 -> """
             o
            /|\\
            / \\
      """;

      default -> "Game Over!";
    };
  }
  
}
