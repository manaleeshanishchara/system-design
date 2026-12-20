package streams.Basics.B09Optional;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * Optional is a box that holds one value or nothing. It reminds you to handle
 * the "nothing" case instead of getting a NullPointerException.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B09Optional {

    // 1. of
    // Put the name in an Optional. The name is never null.
    // "Asha" -> Optional[Asha]
    //
    // Answer:
    // return Optional.of(name);
    static Optional<String> wrapName(String name) {
        // TODO: write your code
        return Optional.of(name);
    }

    // 2. ofNullable
    // Find the city of a person. Return an empty Optional if the person is not in
    // the map.
    // {Asha=Pune}, Asha -> Optional[Pune]
    //
    // Answer:
    // return Optional.ofNullable(cities.get(name));
    static Optional<String> findCity(Map<String, String> cities, String name) {
        // TODO: write your code
        return Optional.ofNullable(cities.get(name));
    }

    // 3. empty
    // Return an Optional with nothing inside.
    //
    // Answer:
    // return Optional.empty();
    static Optional<String> nothing() {
        // TODO: write your code
        return Optional.empty();
    }

    // 4. isPresent
    // Is there a value inside?
    // Optional[Asha] -> true
    //
    // Answer:
    // return name.isPresent();
    static boolean hasValue(Optional<String> name) {
        // TODO: write your code
        return name.isPresent();
    }

    // 5. ifPresent
    // Print "Hi" and the name, but only if there is a value inside.
    //
    // Answer:
    // name.ifPresent(value -> System.out.println("Hi " + value));
    static void greetIfPresent(Optional<String> name) {
        // TODO: write your code
        name.ifPresent(value -> System.out.println("HI" + value));
    }

    // 6. map
    // Change the name inside into its length. An empty Optional stays empty.
    // Optional[Asha] -> Optional[4]
    //
    // Answer:
    // return name.map(String::length);
    static Optional<Integer> nameLength(Optional<String> name) {
        // TODO: write your code
        return name.map(String::length);
    }

    // 7. orElse
    // Return the name, or "Guest" if there is nothing inside.
    // Optional.empty -> "Guest"
    //
    // Answer:
    // return name.orElse("Guest");
    static String nameOrGuest(Optional<String> name) {
        // TODO: write your code
        return name.orElse("Guest");
    }

    // 8. orElseThrow
    // Return the name. If there is nothing inside, throw an
    // IllegalArgumentException with the message "Name is missing".
    // Optional[Asha] -> "Asha"
    //
    // Answer:
    // return name.orElseThrow(() -> new IllegalArgumentException("Name is
    // missing"));
    static String nameOrError(Optional<String> name) {
        // TODO: write your code
        return name.orElseThrow(() -> new IllegalArgumentException("name is empty!"));
    }

    public static void main(String[] args) {
        System.out.println("\n1. of");
        Check.check(Optional.of("Asha"), wrapName("Asha"));

        System.out.println("\n2. ofNullable");
        Check.check(Optional.of("Pune"), findCity(Map.of("Asha", "Pune"), "Asha"));
        Check.check(Optional.empty(), findCity(Map.of("Asha", "Pune"), "Ravi"));

        System.out.println("\n3. empty");
        Check.check(Optional.empty(), nothing());

        System.out.println("\n4. isPresent");
        Check.check(List.of(true, false), List.of(hasValue(Optional.of("Asha")), hasValue(Optional.empty())));

        System.out.println("\n5. ifPresent");
        System.out.println("should print only: Hi Asha");
        greetIfPresent(Optional.of("Asha"));
        greetIfPresent(Optional.empty());

        System.out.println("\n6. map");
        Check.check(Optional.of(4), nameLength(Optional.of("Asha")));
        Check.check(Optional.empty(), nameLength(Optional.empty()));

        System.out.println("\n7. orElse");
        Check.check("Asha", nameOrGuest(Optional.of("Asha")));
        Check.check("Guest", nameOrGuest(Optional.empty()));

        System.out.println("\n8. orElseThrow");
        Check.check("Asha", nameOrError(Optional.of("Asha")));
        System.out.println("should print: Name is missing");
        try {
            nameOrError(Optional.empty());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
