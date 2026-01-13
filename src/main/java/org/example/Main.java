package org.example;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Sample People

        List<Person> people = Arrays.asList(
                new Person("Alice", 30, true, "Stockholm"),
                new Person("Bob", 25, false, "Gothenburg"),
                new Person("Charlie", 35, true, "Stockholm"),
                new Person("Diana", 40, false, "Malmö")
        );

        // Rules
        PersonRule isActive = p -> p.isActive();
        PersonRule isAdult = p -> p.getAge() >= 18;
        PersonRule livesInStockholm = p -> "Stockholm".equalsIgnoreCase(p.getCity());


        // Combined Rules
        PersonRule activeAdult = p -> isActive.test(p) && isAdult.test(p);
        PersonRule adultOrLivesInStockholm = p -> isAdult.test(p) || livesInStockholm.test(p);
        PersonRule notActive = p -> !isActive.test(p);

        // Actions
        PersonAction printPerson = p -> System.out.println(p.getName());
        PersonAction sendEmail = p -> System.out.println("Sending email to " + p.getName());

        // Processor
        PersonProcessor processor = new PersonProcessor();

        System.out.println("Active People");
        processor.applyToMatching(people, isActive, printPerson);

        System.out.println("Adults in Stockholm");
        processor.applyToMatching(people, adultOrLivesInStockholm, sendEmail);

        System.out.println("Not Active People");
        processor.applyToMatching(people, notActive, printPerson);

        System.out.println("Adult Or Lives In Stockholm");
        List<Person> result = processor.findPeople(people, adultOrLivesInStockholm);
        result.forEach(System.out::println);

    }
}
