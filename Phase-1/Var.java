// public class Var {
//     public static void main(String[] args) {

//         // 1. Variable cannot start with number
//         // int 1age = 20;   // Wrong

//         int age1 = 20;     // Correct
//         System.out.println(age1);

//         // 2. Variable should not contain space
//         // int my age = 25;   // Wrong

//         int myAge = 25;      // Correct
//         System.out.println(myAge);

//         // 3. Variable can start with _ or $
//         int _marks = 90;
//         int $salary = 50000;

//         System.out.println(_marks);
//         System.out.println($salary);

//         // 4. Keywords cannot be variable names
//         // int class = 10;   // Wrong

//         int studentClass = 10;
//         System.out.println(studentClass);

//         // 5. Case Sensitive
//         int number = 100;
//         int Number = 200;

//         System.out.println(number);
//         System.out.println(Number);

//         // 6. Meaningful variable names
//         int studentMarks = 95;

//         System.out.println(studentMarks);
//     }
// }

import java.util.Scanner;

public class Var {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Variable cannot start with number
        // int 1age = 20;   // Wrong

        System.out.print("Enter age1: ");
        int age1 = sc.nextInt();

        // 2. Variable should not contain space
        // int my age = 25;   // Wrong

        System.out.print("Enter myAge: ");
        int myAge = sc.nextInt();

        // 3. Variable can start with _ or $
        System.out.print("Enter marks: ");
        int _marks = sc.nextInt();

        System.out.print("Enter salary: ");
        int $salary = sc.nextInt();

        // 4. Keywords cannot be variable names
        // int class = 10;   // Wrong

        System.out.print("Enter student class: ");
        int studentClass = sc.nextInt();

        // 5. Case Sensitive
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        System.out.print("Enter Number: ");
        int Number = sc.nextInt();

        // 6. Meaningful variable names
        System.out.print("Enter student marks: ");
        int studentMarks = sc.nextInt();

        // Output
        System.out.println("\nage1 = " + age1);
        System.out.println("myAge = " + myAge);
        System.out.println("_marks = " + _marks);
        System.out.println("$salary = " + $salary);
        System.out.println("studentClass = " + studentClass);
        System.out.println("number = " + number);
        System.out.println("Number = " + Number);
        System.out.println("studentMarks = " + studentMarks);

        sc.close();
    }
}