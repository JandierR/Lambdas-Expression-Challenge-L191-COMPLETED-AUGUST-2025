import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {


        String[] firstNames = {"Robert", "Payton", "Bob", "Joseph", "Mario", "Beth"};
        Arrays.setAll(firstNames, s -> firstNames[s].toUpperCase());
        Arrays.asList(firstNames).forEach(name -> System.out.println(name));

        System.out.println("-".repeat(50));

        Random random = new Random();
        Arrays.asList(firstNames).forEach(name -> {

            char middleInitial = (char) random.nextInt(65, 90);
            System.out.println(name + " " + middleInitial + ". ");
        });

        System.out.println("-".repeat(50));


        Arrays.asList(firstNames).forEach(name -> {
            StringBuilder lastName = new StringBuilder(name);
            lastName.reverse();
            char middleInitial = (char) random.nextInt(65, 90);
            System.out.println(name + " " + middleInitial + ". " + lastName);

        });

        System.out.println("-".repeat(50));


            List<String> newList = new ArrayList<>(
                    List.of("Robert", "Payton", "Bob", "Joseph", "Mario", "Beth"));

//            StringBuilder lastName = new StringBuilder(newList);
//            String reversedLastName = String.valueOf(lastName.reverse());

//        newList.removeIf(s -> s.equalsIgnoreCase("Bob"));
//
//        newList.forEach(s -> System.out.println(s));

//            newList.removeIf( names -> names.equalsIgnoreCase(reversedLastName));
//            newList.forEach(s -> System.out.println(s));





//        newList.forEach(names -> names.toUpperCase());
//        newList.forEach(name -> {
//            StringBuilder lastName = new StringBuilder(name);
//            lastName.reverse();
////            char middleInitial = (char) random.nextInt(65, 90);
//            newList.removeIf(s -> s.equalsIgnoreCase(String.valueOf(lastName)));

//            System.out.println(name + " " + middleInitial + ". " + lastName);
//        });



//        Arrays.asList(firstNames).forEach(name ->{
//            StringBuilder lastName = new StringBuilder(name);
//            lastName.reverse();
//            char myChar = (char) random.nextInt(65, 90);
//
//        });






    }
}
