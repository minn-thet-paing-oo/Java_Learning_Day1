public class VariableExample {
    public static void main(String[] args) {
        byte age = 25;                     // byte: small integer (-128 to 127)
        short year = 2025;                 // short: small-range integer
        int population = 100000;           // int: normal integer
        long worldPopulation = 8000000000L;// long: large integer (must add 'L' at the end)
        float price = 19.99f;              // float: decimal (must add 'f' at the end)
        double height = 1.75;              // double: decimal (more precise)
        char grade = 'A';                  // char: single character
        boolean isStudent = true;          // boolean: true/false
        String name = "Alice";             // String: text

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Population: " + population);
        System.out.println("World Population: " + worldPopulation);
        System.out.println("Price: " + price);
        System.out.println("Height: " + height);
        System.out.println("Grade: " + grade);
        System.out.println("Is Student: " + isStudent);
    }
}
