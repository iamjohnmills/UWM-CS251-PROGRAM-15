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
          String[] parts = input.split(" ");
          Rational total = new Rational(0);
          for(int i = 0; i<parts.length; i++){
            if(parts[i].equals("+") || parts[i].equals("-") || parts[i].equals("*") || parts[i].equals("/")) {
              String[] r1_parts = parts[i-1].split("/");
              String[] r2_parts = parts[i+1].split("/");
              Rational r1 = !total.equals(Rational.ZERO) ? total : new Rational(Integer.parseInt(r1_parts[0]), Integer.parseInt(r1_parts[1]));
              Rational r2 = new Rational(Integer.parseInt(r2_parts[0]), Integer.parseInt(r2_parts[1]));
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
