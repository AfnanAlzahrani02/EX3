


import java.util.Scanner;
//Q1
/*
public class Main {


    public static void main(String[] args) {


      for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");}

            else if (i % 3 == 0) {
                System.out.println("Fizz");
            }


         else if (i % 5 == 0) {
                System.out.println("Buzz");
            }
            else {
                System.out.println(i);}
             }}}
*/
//
// Q2
/*
public class Main {
    public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
            System.out.print("Input a string ");
        String str = input.nextLine();
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);}

        System.out.println("revrse string: " + reverse);}}


 */

//Q3
/*
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number");
        int number = input.nextInt();
        int factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }
        System.out.println("factorial is "  + factorial);
    }
}*/
//Q4
/*
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Base");
        int base = input.nextInt();
        System.out.print("Enter Power ");
        int power = input.nextInt();
        long result = 1;
        for (int i = 1; i<=power ; i++) {
            result = result * base;
        }
        System.out.println( + result);
    }
}

 */

//Q5
/*
public class Main
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many numbers:");
         int count = input.nextInt();
         int sumEven = 0;
        int sumOdd = 0;
         for (int i = 1; i <= count; i++) {
            System.out.print("Enter number " + i );
             int num = input.nextInt();
              if (num % 2 == 0) {
                sumEven = sumEven+num;
            } else {
                sumOdd= sumOdd+num;
            }}
        System.out.println("Sum of evan integers:" +sumEven);
        System.out.println("  Sum of odd integers:" +sumOdd);}}

*/

//Q6
/*

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number to check if it's prime");
        int num = input.nextInt();
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            System.out.println(num + " is prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }}}*/
//Q7
/*
public class Main {
    public static void main(String[] args) {
        for (int week = 1; week <= 4; week++) {
            System.out.println("Week"+week);
            for (int day = 1; day <= 7;day++) {
                System.out.println("Day"+day);
            }}
    }}

 */

//Q8

/*
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a word:");
        String original = input.next();
        String reverse = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reverse = reverse + original.charAt(i);
        }

        if (original.equalsIgnoreCase(reverse)) {
            System.out.println(original + "is palindrome");
        } else {
            System.out.println(original + " is not palindrome");
        }
    }}
*/