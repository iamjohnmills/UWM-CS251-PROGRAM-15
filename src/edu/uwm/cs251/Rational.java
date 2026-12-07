package edu.uwm.cs251;

/**
 * An immutable class representing rational numbers.
 * It can only represent rationals in which both the
 * numerator and denominator are 32 bit integers,
 * and the denominator positive.
 */
public final class Rational implements Comparable<Rational> {

  public static final Rational ZERO = new Rational(0,1);
  public static final Rational ONE = new Rational(1,1);
  public static final Rational TWO = new Rational(2,1);
  public static final Rational HALF = new Rational(1,2);

  // Data Structure invariant:
  // den: Denominator must be positive and if numerator is 0, must be 1.
  // num: If numerator is not 0 than the gcd of the two must be 1.
  private final int den, num;

  /**
   * Create the rational number n/1.
   * @param n integer value
   */
  public Rational(int n) {
    this(n,1);
  }

  /**
   * Create the representation of m/n as a rational number.
   * @param m numerator
   * @param n denominator, must not be zero
   * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
   * where the denominator is positive.  For example, if n is zero, or if m is 1, and
   * n is Integer.MIN_VALUE.
   */
  public Rational(int m, int n) {
    this((long)m, (long)n);
  }

  /**
   * Internal constructor so that intermediate computation can get bigger than
   * the size of an int.
   * @param m numerator
   * @param n denominator, must not be zero
   * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
   */
  private Rational (long m, long n) {
    if(n == 0) { // Cannot divide by zero
      throw new ArithmeticException("Denominator cannot be zero");
    } else if (m == 0) { // A zero numerator will always be 0/1
      this.num = 0;
      this.den = 1;
      return;
    } else if (n < 0) { // Normalize sign so n not negative
      m = -m;
      n = -n;
    }
    long divisor = gcd(Math.abs(m), n); // Get greatest common divisor
    m /= divisor; // Reduce values to lowest terms
    n /= divisor;
    num = Math.toIntExact(m);
    den = Math.toIntExact(n);
  }

  /**
   * Return the (positive) greatest common divisor of two non-negative integers.
   * If one (or both) are 0, return the largest of the absolute values of the two numbers.
   * In other words, return the largest positive number n such that n divides both a and b.
   * For example the GCD of -12 and 18 is 6.
   * As a special case: the gcd of Long.MIN_VALUE and itself, is itself.
   * @param a first number
   * @param b second number
   * @return GCD of the two arguments
   */
  public static long gcd(long a, long b) {
    if(a == 0 && b == 0) return 0;
    long max = Math.max(a, b);
    long min = Math.min(a, b);
    long r;
    while(min != 0) { // Euclidean algorithm
      r = max % min;
      max = min;
      min = r;
    }
    return Math.abs(max);
  }

  /**
   * Return the rational with the given output.
   * This method should accept strings of the form m/n
   * so that <code>r.equals(fromString(r.toString())</code> returns true
   * @param s string, must not be null
   * @exception IllegalArgumentException if there is no '/' in the string, or the denominator is zero
   * @exception NumberFormatException if either number is badly formatted
   * @return rational described by the string
   * @exception ArithmeticException if the rational number cannot be represented.
   */
  public static Rational fromString(String s) {
    if(!s.contains("/")) throw new IllegalArgumentException("Number is not a fraction.");
    String[] parts = s.split("/");
    if(parts.length == 1) throw new NumberFormatException("Number is not valid format.");
    int m = Integer.parseInt(parts[0]), n = Integer.parseInt(parts[1]);
    if(n == 0 || (m > 0 && n == Integer.MIN_VALUE)) throw new ArithmeticException("A rational number cannot be represented.");
    return new Rational(m, n);
  }

  /**
   * Convert this rational to its closest double approximation.
   * @return the closest double approximation
   */
  public double asDouble() {
    return (double) this.num / this.den;
  }

  /**
   * Return the sum of this rational and the argument.
   * @param r rational to add, must not be null
   * @return rational that is the number of this and r.
   * @exception ArithmeticException if the resulting rational cannot be
   * represented as m/n where both m and n are ints and n is positive.
   */
  public Rational add(Rational r) {
    long m = (long) this.num * r.den + (long) r.num * this.den; // Compute addition
    long n = (long) this.den * r.den;
    long divisor = gcd(Math.abs(m), Math.abs(n)); // Get greatest common divisor
    m /= divisor; // Reduce to lowest terms
    n /= divisor;
    return new Rational(m,n);
  }

  /**
   * Return the negative of the current instance.
   * @return rational that is this negated.
   * */
  public Rational neg() { // TODO
    // 1. NEGATE NUMERATOR AS LONG
    //   // Casting to long prevents overflow if this.num == Integer.MIN_VALUE
    long m = -(long) this.num;
    return new Rational(m, this.den);
  }

  /**
   * Return the product of this and another Rational number
   * @return rational that is the product of this and r.
  * */
  public Rational mul(Rational r) { // TODO
    long m = (long) this.num * r.num; // Compute products
    long n = (long) this.den * r.den;
    return new Rational(m,n);
  }

  /**
   * Returns the inverse of the current instance.
   * @return rational that is this inverted.
   * */
  public Rational inv() {
    return new Rational(this.den,this.num); // Swap numerator and denominator
  }

  @Override
  public boolean equals(Object x) { // TODO
    if(this == x) return true;
    if(x == null || !(x instanceof Rational)) return false;
    Rational rx = (Rational) x;
    return this.num == rx.num && this.den == rx.den;
  }

  @Override
  public int compareTo(Rational r) {
    long left  = (long) this.num * r.den; // Cross-multiply to compare (-1, 0, OR 1)
    long right = (long) r.num * this.den;
    return Long.compare(left, right);
  }

  @Override
  public int hashCode() {
    return Double.hashCode(asDouble());
  }

  @Override
  public String toString() {
    return num + "/" + den;
  }

}
