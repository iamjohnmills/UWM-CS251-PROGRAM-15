# A rational number fraction calculator in Java

AUTHOR: John Mills\
COURSE: COMPSCI 251, FALL 2026\
NAME: Program 15\
DUE: TUE-DEC-15\
DESCRIPTION: A rational number fraction calculator in Java

---

## Instructions

In this assignment, you will implement a class to represent “rational” numbers, those that can be represented as a fraction of two integers. You will then write a fraction calculator using this class. This assignment has much the flavor that assignments in CompSci 351 will have.

### 1. The Rational class
The rational class is an “immutable” class representing a fixed value. If you want a different value, you need a new instance. A rational number is represented by two ints in reduced form (no common divisors other than 1). The class has two fields which are private and final (hence the class is immutable). The class supports the following operations:

**Rational(int)**\
Represent an integer n as the rational number n/1

**Rational(int m, int n)**\
Initialize the rational number for m/n. This constructor throws an arithmetic exception if the rational cannot be represented, for example if n is zero, or if m is odd and the n is−231 (AKA Integer.MIN_VALUE).

**toString()**\
Return the string m/n for the rational number m/n.

**fromString(String)** (static method)\
Convert a string of the form m/n into the rational number for m/n. A number of errors can result: IllegalArgumentException if the string doesn’t have a slash character (/) in it; NumberFormatException if the parts before or after the slash cannot be parsed as integers; and ArithmeticException if the rational cannot be represented.

**asDouble()**\
Return the closest approximation to this rational number.

**equals(Object)**\
Return true if the argument is a rational number that is equal to this.

**hashCode()**\
Return the hashcode of the double approximation. (Completed for you.)

**compareTo(Rational)**\
Return something less than zero if this rational is less than the argument, something greater than zero if this rational is greater argument. Return zero if they are equal. It is always possible to compare rationals, even if their difference cannot be represented as a rational.

**add(Rational)**\
Return the sum of this and the argument rational numbers. This will throw an exception if the sum cannot be represented. It will throw a NullPointerException if the argument is null.

**neg()**\
Return the arithmetic negation of this rational:−m/n. This will throw anArithmeticException if the negation cannot be represented. **If one wishes to subtract two rational numbers r1 and r2, one can use r1.add(r2.neg()).**

**mul(Rational)**\
Return the product of this and the argument rational numbers. This will throw an exception if the product cannot be represented. It will throw aNullPointerException if the argument is null.

**inv()**\
Return the multiplicative inverse of this rational n/m. This operation will throw an ArithmeticException if the inverse cannot be represented, for example if this rational is zero. **This operation can be used to implement division.**

**Constants**\
It also provides the following named constants (“public static final”):\
ZERO: The number zero.\
ONE: The number one.\
HALF: The number one-half (1/2).\
TWO: The number two.

The declarations should all be public and documented with “element comments” (Eclipse can generate the form of these).

### 1.1 Representation limitations
You will notice that many of the operations can fail due to a result not being able to be represented. For example, if we try to add

```sh
665857     961664     886731088897
------  +  ------  =  ------------
470832     665857     313506783024
```

The result cannot be represented by Rational because the numbers are too big. The number itself is not very big (it’s about 2.8284), but the precision cannot be handled. A sloppy way to handle this would be to just allow integers to roll over (Java does this silently), but this could end up with the nonsensical result that the sum was negative or some other completely different number. The result wouldn’t make any sense. This is poor software practice. A program shouldn’t present a result when it couldn’t be right; better for the program to crash with an exception.

For these reasons, if an operation cannot compute the result correctly it throws an instance of ArithmeticException to indicate that the operation could not be completed.

### 1.2 The private constructor
It can be hard to determine whether an operation can succeed without trying to do it. For example an addition similar to that above can be done:

```sh
665857     961665     1086680017
------  +  ------  =  ----------
470832     665856     384198912
```

The result herecan be represented with the Rational class as the numerator and demoninator are within the range of Java ints. As a simpler example of the way that addition can lead to simplification, consider:

```sh
5     7      1
--  + --  =
12    12
```

So how can we tell if the result of addition can be represented? From simpler mathematics, you may recall that

```sh
a     c     ad     bc     ad + bc
-  +  -  =  --  +  --  =  -------
b     d     bd     bd       bd
```

And then even if the two fractions a/b and c/d are already in lowest terms, the result will still need be converted into lowest terms. So it could be that the numerator or the denominator is “temporarily” too big to represented as an integer, but that the final result will fit.

As it happens, the intermediate results (e.g., ad+bc) will always fit in the range of a Java long if the inputs are in the range of int. (For extreme values, these intermediate values comes close to but never exceed the range.)

For this reason, the Rational class defines a private constructor that takes two long values, and all operations that need to check a result use this constructor with precisely computed arguments. This constructor will then convert the fraction into lowest terms and then see if the results will fit into Java ints. All this is done inside this single constructor so that the rest of the class can delegate all these checks to one place.

### Required Coding Conventions
In the code that you write for this course, you must follow some guidelines:

**Documentation Comments:** Classes and public methods must have appropriate “Java-doc” comments. As an exception, methods annotated @Override need not have documentation comments. Documentation comments should describe the operation, and include @param describing each parameter, @return for the return value and @exception for any exception not implied by other comments. E.g., if a @param says that it “must not be null” then there’s no need to document that a null pointer exception could result if the argument is null.

**Private Fields:** Fields should be private. As an exception, constants (static final immutable fields) need not be private.

**Naming Conventions:** Methods should start with lowercase characters and use “camelCase” to handle multiple words.

**Override Conventions:** Methods that override those in a super class (for example, toString() and clone()) should be annotated @Override.

**Formatting Conventions:** Code should be appropriately indented with tabs and/or spaces.

### 3. Test Programs
We provide a JUnit test suite TestRational.java. Do not modify it. Ensure that your project passes all tests. We sometime grade tests according to the first failure; thus it is in your interest to work on the tests in the order given. The tests are given boring names (e.g., test43) so that there is a well-defined order.

### 4. Fraction Calculator
The fraction calculator is a program that interacts with the user and uses the Rational class to do the work. It should work as follows:
```sh
Type a fraction an operation (e.g. ’+’) and another fraction:
1/2 + 1/3
result is 5/6
Type a fraction an operation (e.g. ’+’) and another fraction:
3/5 - 1/7
result is 16/35
Type a fraction an operation (e.g. ’+’) and another fraction:
6/7 / 2/3
result is 9/7
Type a fraction an operation (e.g. ’+’) and another fraction:
5/8 * 3/64
result is 15/512
Type a fraction an operation (e.g. ’+’) and another fraction:
```

(The second, fifth, eights and eleventh lines are the user input.)

You code should create a Scanner (or a similar class) and read each part as a “token.” You do not need to support the user leaving out spaces (e.g., 1/2+1/2).

Your code should use the existing public methods of Rational. You should not create any new methods or expose any private fields. You will need to figure out how to implement subtraction and division with two method calls each, since Rational doesn’t provide sub or div.

### 5. Files
We use “git” to access programs. Follow the instructions given in the lab to clone your homework repository onto your own or lab computer. It is very much in your interest to push changes back (commit is insufficient) after every session of work so that you have a backup of your program.

Your task is to write the following files: src/edu/uwm/cs251/Rational.java

**src/FracCalc.java**\
Please turn in your classes on Canvas as you usually do in CompSci 251. In CompSci 351, you turn in your projects on GitHub, but that requires the graders keeping a mapping between your UWM identity and your GitHub identity. This is tedious to do for a large class and is not worth it for a single assignment.

### 6. Objectives
In doing this homework, it is intended that the student will learn
• to implement characteristically immutable classes,
• to implement from specification rather than from directions,
• to use standard exceptions to signal client errors,
• to write documentation comments,
• to validate code using unit tests,
• to write code using a class’ public methods, and
• to use GitHub.
```

**From Original Source Repo**

```markdown
# CompSci 251 / CompSt 750 Homework Assignment 15

This is a homework assignment at University of Wisconsin-Milwaukee.

## Contents

The repository is set up to run with Eclipse.
You are on your own if you wish to use a different ADT.

### Rational.java

This file in the package `edu.uwm.cs251` is the one you should edit.

### TestRational.java

This is a test file.  It is run using Junit and requires the JAR file foir ``locked tests''.  Do not change this file.

## Submitting

In CompSci 351, you will submit homework by pushing to Github.
We recommend that you push to github frequently
as a backup.  But submission for this assignment is using Canvas
as for all other homework assignments: copy the entire contents
of the `Rational.java` file and paste into Canvas.
```

