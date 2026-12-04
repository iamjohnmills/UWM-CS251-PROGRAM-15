import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

  public static void main(String[] args) {
    try (
      Scanner scanner = new Scanner(System.in) ) {
      Rational number = new Rational(1);

      System.out.println(number);
      System.out.println(Rational.ZERO);
      System.out.println(Rational.ONE);
      System.out.println(Rational.TWO);
      System.out.println(Rational.HALF);


      while (true) {
        System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
        scanner.nextInt();
      }
    }
  }

}
