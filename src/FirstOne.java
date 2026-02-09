//psvm
//sout

// variables

import java.sql.SQLOutput;

public class FirstOne {
    static void main(String[] args) {
       final int myNum = 10;
       int x = 5;
       int y = 6;
       System.out.println(myNum);
       System.out.println("this is the sum " + x + y); // Prints: The sum is 56
       System.out.println("this is the sum " + (x + y));  // Prints: The sum is 11

        // creating more than one variable of the same data type
        int a = 5, b = 4, c = 3;
        // assigning same value to multiple variable
        int aA, bA, cA;
        aA =  bA =  cA = 30 ;

        long myL = 150000L;
        System.out.println(myL);

        float myF = 1.3f;   // precession of double can hold 6 - 7 digits after the decimal point
        double myD = 23.55d; // precession of double can hold 16 digits after the decimal point
        System.out.println(myF);

        // creating variables of different data types

        int item = 50;
        float costPerItem = 9.88f;
        float totalCost = item * costPerItem;
        char currency = '$';

        //Type Casting
        System.out.println("TYPE CASTING");

           // wide casting
        int myInt2 = 34;
        double myDoble2 = myInt2;
        System.out.println(myDoble2);

           // narrow casting
        double myDouble = 24.455;
        int myInt = (int) myDouble;
        System.out.println(myInt);

//OPERATORS
        System.out.println("OPERATORS");
    //example of arithmetic operators below
        // +, -, *, /, %, ++, --
        System.out.println(" Arithmetic Operator");
        int no = 30;
        int no2 = 5;
        System.out.println(no + no2);
        System.out.println(no - no2);
        System.out.println(no * no2);
        System.out.println(no / no2);
        System.out.println(no % no2);
        System.out.println(++no);
        System.out.println(--no2);
        System.out.println(++no2); //this will go back down again so no2 becomes 5 again

        // real life example of an operator
        System.out.println("Real Life Example Of Arithmetic Operator");
        int peopleInRoom = 0;
        // 3 people enters the room, step 1
        peopleInRoom++;  // 1 person in room
        peopleInRoom++;  // 2 people in room
        peopleInRoom++;  // 3 people in rom
        System.out.println(peopleInRoom);
        peopleInRoom--;
        System.out.println(peopleInRoom);
         //assignment operator e.g
          // =
        // comparison operators e.g
         // ==, !=, >, <, >=, <=,

        int age = 18;
        System.out.println(age >= 18);

        // real life example
        int passwordLength = 5;
        System.out.println(passwordLength >= 8);
        System.out.println(passwordLength < 8);

        // LOGICAL OPERATORS e.g &&, ||, !
        // real life example of logical operators
        boolean isLoggedIn = true;
        boolean isAdmin = false;
        System.out.println("Regular user: " + (isLoggedIn && !isAdmin));
        System.out.println("Has access: " + (isLoggedIn || isLoggedIn));
        System.out.println("Not logged in: " + (!isLoggedIn));

        //PRECEDENCE
        int result1 = 2 + 3 * 4;     // 2 + 12 = 14
        int result2 = (2 + 3) * 4;   // 5 * 4 = 20
        //highest to lowest priority
        // (), *, /, %, +, -, >, <, >=, <=, ==, !=, &&, ||, =
        // Subtraction and addition are done from left to right, unless you add parentheses:
        // e.g
        int result = 10 - 2 + 5;
        int result3 = 10 - (2 + 5);


    }
}