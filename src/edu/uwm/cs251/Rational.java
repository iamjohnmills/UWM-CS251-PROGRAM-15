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
  // den must be positive and if num is zero, must be 1.
  // If num is not zero than the gcd of the two
  // must be one.
  private final int den, num;

  /**
   * Create the rational number n/1.
   * @param n integer value
   */
  public Rational(int n) {
    // this.num = n;
    // this.den = 1;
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
    this((long)m, (long)n); // let the private constructor handle all the work.
  }

  /**
   * Internal constructor so that intermediate computation can get bigger than
   * the size of an int.
   * @param m numerator
   * @param n denominator, must not be zero
   * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
   */
  private Rational (long m, long n) {
    try {
      // 1. CHECK FOR ZERO DENOMINATOR (Error check)
      //   IF n == 0 THEN
      //       THROW ArithmeticException (or IllegalArgumentException, e.g., "Denominator cannot be zero")
      // if( (int) m <= Integer.MIN_VALUE  || (int) n <= Integer.MIN_VALUE ) throw new ArithmeticException("Rational overflow");

      if ((int) m > Integer.MAX_VALUE || (int) n > Integer.MAX_VALUE) throw new ArithmeticException("Rational overflow");

      if(n == 0) throw new ArithmeticException("Denominator cannot be zero");


      // 2. NORMALIZE THE SIGN (n cannot be negative)
      //   IF n < 0 THEN
      //       m = -m
      //       n = -n
      long m_abs = Math.abs(m);
      long n_abs = Math.abs(n);
      // m = Math.abs(m);
      // n = Math.abs(n);

      if(m_abs == 0) {
        // 3. HANDLE ZERO NUMERATOR (Canonical representation of 0 is 0/1)
        //   IF m == 0 THEN
        //       n = 1
        //       // (Skip step 4, or let GCD handle it if your GCD returns |n|)
        n = 1;
      } else {
        // 4. REDUCE TO LOWEST TERMS (Canonicalization)
        //   // Use Euclidean algorithm on positive magnitudes of m and n
        //   divisor = gcd(abs(m), n)
        //   m = m / divisor
        //   n = n / divisor

        // TODO: determine what sign and where to place
        long divisor = gcd(m_abs, n_abs);

        m = (int) (m / divisor);
        n = (int) (n / divisor);

        boolean m_not_min = m != Integer.MIN_VALUE;
        boolean n_not_min = n != Integer.MIN_VALUE;

        if(m_not_min && n_not_min && m > 0 && n < 0){
          m = m * -1;
          n = n * -1;
        } else if(m_not_min && n_not_min && m < 0 && n < 0){
          m = m * -1;
          n = n * -1;
        }

        // if(n == Integer.MIN_VALUE) throw new ArithmeticException("Denominator cannot be zero");


        // boolean negate_signs = n_not_min && m_not_min && m < 0 && n < 0;

        // r = new Rational(1,-1);
        // assertEquals("-1/1", r.toString());

        // m = (int) (m_abs / divisor) * (invert_signs ? -1 : 1);
        // n = (int) (n_abs / divisor) * (invert_signs ? -1 : 1);

      }

    } catch (ArithmeticException e) {
      System.out.println("Error: " + e.getMessage());
    } catch (Exception e) {
      System.out.println("Error: " + e.getMessage());
    }
    // Leave these last lines in place:
    num = Math.toIntExact(m); // will throw ArithmeticException if out of range
    den = Math.toIntExact(n);
  }

  /**
   * Return the (positive) greatest common divisor
   * of two non-negative integers.
   * If one (or both) are 0, return the largest of the absolute
   * values of the two numbers.
   * In other words, return the largest positive number n
   * such that n divides both a and b.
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
    // 1. CAST AND DIVIDE
    //   Cast at least one operand to double so Java performs floating-point division instead of truncating integer division
    //   RETURN (double) num / den
    return (double) this.num / this.den;
  }

  /**
   * Return the sum of this rational and the argument.
   * @param r rational to add, must not be null
   * @return rational that is the number of this and r.
   * @exception ArithmeticException if the resulting rational cannot be
   * represented as m/n where both m and n are ints and n is positive.
   */
  public Rational add(Rational r) { // TODO
    // 1. COMPUTE NUMERATOR AND DENOMINATOR AS LONG
    //    m = (long) this.num * r.den + (long) r.num * this.den
    //    n = (long) this.den * r.den
    // if (this.num >= Integer.MAX_VALUE || this.den >= Integer.MAX_VALUE) {
    //   throw new ArithmeticException("Rational overflow during addition");
    // }

    // if( (long) this.num * r.den > Integer.MAX_VALUE )
    //   throw new ArithmeticException("Rational overflow during addition");
    long m = (long) this.num * r.den + (long) r.num * this.den;
    long n = (long) this.den * r.den;

    // 2. You pass those exact m and n variables into gcd() to get the divisor:
    long divisor = gcd(Math.abs(m), Math.abs(n));

    // 3. You divide m and n by that divisor to reduce them:
    m /= divisor;
    n /= divisor;

    // if (this.num > Integer.MAX_VALUE || this.num < Integer.MIN_VALUE ||
    //     this.den > Integer.MAX_VALUE || this.den < Integer.MIN_VALUE) {
    //     throw new ArithmeticException("Rational overflow during addition");
    // }

    // boolean overflow = m > Integer.MAX_VALUE || n > Integer.MAX_VALUE;
    // if (overflow) {
    //   throw new ArithmeticException("Rational overflow during addition");
    // }

    // 2. CONSTRUCT AND RETURN CANONICAL RATIONAL
    //    RETURN new Rational(m, n)
    // 4. Now you can safely return the reduced Rational (or check Math.toIntExact):
    return new Rational(Math.toIntExact(m), Math.toIntExact(n));
  }

  /** TODO
   * Write this documentation comment
   * */
  public Rational neg() { // TODO
    // 1. NEGATE NUMERATOR AS LONG
    //   // Casting to long prevents overflow if this.num == Integer.MIN_VALUE
    //   m = -(long) this.num
    long m = -(long) this.num;

    // 2. CONSTRUCT AND RETURN CANONICAL RATIONAL
    //   RETURN new Rational(m, this.den)
    return new Rational(m, this.den);
  }

  /** TODO:
   * Write this documentation comment */
  public Rational mul(Rational r) { // TODO
    // 1. MULTIPLY NUMERATORS AND DENOMINATORS AS LONG
    //    m = (long) this.num * r.num
    //    n = (long) this.den * r.den
    long m = (long) this.num * r.num;
    long n = (long) this.den * r.den;

    // 2. CONSTRUCT AND RETURN CANONICAL RATIONAL
    //    RETURN new Rational(m, n)
    return new Rational(m,n);
  }

  /** TODO:
   * Write this documentation comment */
  public Rational inv() {
    // 1. SWAP NUMERATOR AND DENOMINATOR
    // If this.num is 0, the constructor's n == 0 check will throw ArithmeticException
    // If this.num is negative, the constructor will normalize the sign automatically
    //    RETURN new Rational(this.den, this.num)
    return new Rational(this.den,this.num);
  }

  @Override
  public boolean equals(Object x) { // TODO
    // 1. CHECK REFERENCE IDENTITY (Fast path)
    //   IF this == x THEN
    //       RETURN true
    if(this == x) return true;
    // 2. CHECK TYPE AND NULL
    //   // instanceof returns false if x is null or not a Rational
    //   IF NOT (x instanceof Rational) THEN
    //       RETURN false
    if(x == null || !(x instanceof Rational)) return false;

    // 3. CAST AND COMPARE FIELDS
    //   other = (Rational) x
    //   RETURN this.num == other.num AND this.den == other.den
    Rational rx = (Rational) x;
    // System.out.println(this.num + " " + rx.num + " " + this.den + " " + rx.den);
    return this.num == rx.num && this.den == rx.den;
  }

  @Override
  public int compareTo(Rational r) { // TODO: Not sure what this does
    // 1. CROSS-MULTIPLY USING 64-BIT LONG ARITHMETIC
    // Since both denominators (this.den and r.den) are strictly positive,
    // multiplying both sides by (this.den * r.den) preserves the inequality direction.
    long left  = (long) this.num * r.den;
    long right = (long) r.num * this.den;

    // 2. COMPARE AND RETURN (-1, 0, OR 1)
    //   RETURN Long.compare(left, right)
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
