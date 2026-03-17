import java.util.*;

public class SecondVersion {
    public static void main(String[] args) {


        String[] firstNames = {"Robert", "Payton", "Bob", "Joseph", "Mario", "Beth"};

//        System.out.println("-".repeat(50));
//
//        Arrays.asList(firstNames).forEach(name -> {
//
//            char middleInitial = (char) random.nextInt(65, 90);
//            System.out.println(name + " " + middleInitial + ". ");
//        });
//
//        System.out.println("-".repeat(50));

//        System.out.println(firstNames[1]);
//
//        String name = "Shin";


        Arrays.setAll(firstNames, s -> firstNames[s].toUpperCase());
        Arrays.asList(firstNames).forEach(name -> System.out.println(name));
        System.out.println("-".repeat(50));

        Random random = new Random();
        Arrays.asList(firstNames).forEach(name -> {
            char middleInitial = (char) random.nextInt(65, 90);
            System.out.println(name + " " + middleInitial + ". ");

//            System.out.println("-".repeat(50));


        });


//                        ArrayList<String> newList = new ArrayList<>(List.of(firstNames));
//            newList.removeIf(s -> s.equalsIgnoreCase("Bob"));
//            newList.forEach(s -> System.out.println(s));


//
//

//
//
//            ArrayList<String> newList = new ArrayList<>(List.of(firstNames));
//            newList.removeIf(s -> s.equalsIgnoreCase(lastName.toString()));
//            System.out.println(name + " " + middleInitial + ". " + lastName);
//
//            newList.forEach(nombre -> newList.removeIf(naim -> naim.equalsIgnoreCase(String.valueOf(lastName)) ));
//            newList.forEach(l -> System.out.println(l));


//        System.out.println("-".repeat(50));


//        newList.forEach(name -> {
//            StringBuilder lastName = new StringBuilder(name);
//            String reversedLastName = String.valueOf(lastName.reverse());
//
//            newList.removeIf( names -> names.equalsIgnoreCase(reversedLastName));
//        });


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
