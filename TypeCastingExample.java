public class TypeCastingExample {
    public static void main(String[] args) {
        
        // ===== Implicit Type Conversion (Widening Conversion) =====
        // Automatically converts smaller data type to larger type
        int num = 100;
        double doubleValue = num;  // int -> double
        
        System.out.println("Implicit (Widening) Conversion:");
        System.out.println("int value: " + num);
        System.out.println("Converted to double: " + doubleValue);
        System.out.println();

        // ===== Explicit Type Casting (Narrowing Conversion) =====
        // Manually converting larger data type to smaller type
        double price = 9.99;
        int intPrice = (int) price; // double -> int (fraction lost)
        
        System.out.println("Explicit (Narrowing) Casting:");
        System.out.println("double value: " + price);
        System.out.println("Converted to int: " + intPrice);
        System.out.println();

        // ===== Another Example =====
        long bigNumber = 100000L;
        short smallNumber = (short) bigNumber; // long -> short
        
        System.out.println("long value: " + bigNumber);
        System.out.println("Converted to short: " + smallNumber);
        System.out.println();

        // ===== Character and Integer Conversion =====
        char letter = 'A';
        int ascii = letter; // char -> int
        System.out.println("char value: " + letter);
        System.out.println("Converted to ASCII int: " + ascii);

        int num2 = 66;
        char letter2 = (char) num2; // int -> char
        System.out.println("int value: " + num2);
        System.out.println("Converted to char: " + letter2);
    }
}
