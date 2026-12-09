import java.util.Scanner;
import edu.uwm.cs251.Rational;

public class FracCalc {

  public static void main(String[] args) {
    try (
      Scanner scanner = new Scanner(System.in) ) {
      while (true) {
        try{
          System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
          String input = scanner.nextLine();
          if(input.isEmpty()) continue;
          String[] parts = input.split(" ");
          Rational total = new Rational(0);
          for(int i = 0; i<parts.length; i++){
            if(parts[i].equals("+") || parts[i].equals("-") || parts[i].equals("*") || parts[i].equals("/")) {
              Rational r1 = !total.equals(Rational.ZERO) ? total : Rational.fromString(parts[i-1]);
              Rational r2 = Rational.fromString(parts[i+1]);
              if(parts[i].equals("+")) total = r1.add(r2);
              else if(parts[i].equals("-")) total = r1.add(r2.neg());
              else if(parts[i].equals("*")) total = r1.mul(r2);
              else if(parts[i].equals("/")) total = r1.mul(r2.inv());
            }
          }
          System.out.println("result is " + total.toString());
        } catch (Exception e) {
          System.out.println("Invalid input.");
        }
      }
    }
  }

}
