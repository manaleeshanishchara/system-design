package streams.Basics.B14NewSyntax;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import javax.management.remote.SubjectDelegationPermission;

import streams.common.*;

/*
 * Newer Java features that make code shorter. The number in brackets is the
 * Java version that added each one.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B14NewSyntax {

    // 1. var (10)
    // Make an ArrayList with var, add the name, then return the list. With var,
    // Java works out the type from the right side.
    // Asha -> [Asha]
    //
    // Answer:
    // var names = new ArrayList<String>();
    // names.add(name);
    // return names;
    static List<String> listWithOneName(String name) {
        // TODO: write your code 
        var names = new ArrayList<String>();
        names.add(name);
        return names;
    }

    // 2. switch expression (14)
    // Return "Weekend" for SAT and SUN, and "Weekday" for any other day. Use a
    // switch that returns a value.
    // SAT -> Weekend
    //
    // Answer:
    // return switch (day) {
    //     case "SAT", "SUN" -> "Weekend";
    //     default -> "Weekday";
    // };
    static String dayType(String day) {
        // TODO: write your code
        return switch(day){
            case "SAT", "SUN" -> "Weekend";
            default -> "Weekday";
        };
    }

    // 3. text block (15)
    // Return these two lines as one text, without writing \n:
    // Dear Asha
    // Welcome to Java
    //
    // Answer:
    // return """
    //         Dear Asha
    //         Welcome to Java
    //         """;
    static String welcomeMessage() {
        // TODO: write your code
        return """
               Dear Asha
               Welcome to Java 
               """;
    }

    // 4. record (16)
    // Write a record called Student with a name and marks. Make one, then return
    // its toString. You can write a record inside a method.
    // Asha, 90 -> Student[name=Asha, marks=90]
    //
    // Answer:
    // record Student(String name, int marks) {
    // }
    // return new Student(name, marks).toString();
    static String studentText(String name, int marks) {
        // TODO: write your code
        record Student(String name, int marks){

        }
        return new Student(name, marks).toString();
    }

    // 5. instanceof pattern (16)
    // If the value is a String, return it in upper case. Otherwise return
    // "not text". Check the type and get the variable in one step.
    // "hello" -> HELLO
    //
    // Answer:
    // if (value instanceof String text) {
    //     return text.toUpperCase();
    // }
    // return "not text";
    static String upperCaseIfText(Object value) {
        // TODO: write your code
        if(value instanceof String text){
            return text.toUpperCase();
        }
        return "not text";
    }

    public static void main(String[] args) {
        System.out.println("\n1. var (10)");
        Check.check(List.of("Asha"), listWithOneName("Asha"));

        System.out.println("\n2. switch expression (14)");
        Check.check("Weekend", dayType("SAT"));
        Check.check("Weekday", dayType("MON"));

        System.out.println("\n3. text block (15)");
        Check.check("Dear Asha\nWelcome to Java\n", welcomeMessage());

        System.out.println("\n4. record (16)");
        Check.check("Student[name=Asha, marks=90]", studentText("Asha", 90));

        System.out.println("\n5. instanceof pattern (16)");
        Check.check("HELLO", upperCaseIfText("hello"));
        Check.check("not text", upperCaseIfText(42));
    }
}
