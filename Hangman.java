import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
public class Hangman {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    ArrayList<String> words = new ArrayList<>();

    String filepath = "data.txt";
    try(BufferedReader reader = new BufferedReader(new FileReader(filepath))){
      String line;
      while((line = reader.readLine()) != null){
        words.add(line.trim());
      }  
    }catch(FileNotFoundException e){
      System.out.println("File not found");
    }
    catch(IOException e){
      System.out.println("Something went wrong!");
    }
   
    Random random = new Random();

    String word = words.get(random.nextInt(words.size()));
    System.out.println(word);
    
    int wrongGuess = 0;
    
    ArrayList<Character> list = new ArrayList<>();
    for(int i = 0; i < word.length(); i++){
      list.add('_');
    }

    System.out.println("***********************");
    System.out.println("Welcome to Java Hangman");
    System.out.println("***********************");
    while(wrongGuess < 6){

      System.out.println(hangman(wrongGuess));
      System.out.print("Word: ");
      for(char c : list){
        System.out.print(c + " ");
      }
      
      System.out.println();
      System.out.print("Enter the guess: ");
      
      char guess = scanner.next().toLowerCase().charAt(0);
      if(word.toLowerCase().indexOf(guess) >= 0){
        System.out.println("Correct Guess");

        for(int i = 0; i < word.length(); i++){
          if(word.toLowerCase().charAt(i) == guess){
            list.set(i, guess);
          }
        }

        if(!list.contains('_')){
          System.out.println(hangman(wrongGuess));
          System.out.println("You Win");
          System.out.println("The Word is: "+ word);
          break;
        }

      }else{
        wrongGuess++;
        System.out.println("Wrong Guess!");
      }
    }

    if(wrongGuess >= 6){
      System.out.println(hangman(wrongGuess));
      System.out.println("The word is: "+ word);
      System.out.println("Game Over");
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
