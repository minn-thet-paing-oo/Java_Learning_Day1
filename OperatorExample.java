public class OperatorExample {
    public static void main(String[] args) {
        int a = 10, b = 5;

        // ===== Arithmetic Operators =====
        System.out.println("=== Arithmetic Operators ===");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b)); // remainder
        System.out.println();

        // ===== Relational (Comparison) Operators =====
        System.out.println("=== Relational Operators ===");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println();

        // ===== Logical Operators =====
        boolean x = true, y = false;
        System.out.println("=== Logical Operators ===");
        System.out.println("x && y: " + (x && y)); // AND
        System.out.println("x || y: " + (x || y)); // OR
        System.out.println("!x: " + (!x));          // NOT
        System.out.println();

        // ===== Assignment Operators =====
        System.out.println("=== Assignment Operators ===");
        int c = 20;
        c += 5;  // same as c = c + 5
        System.out.println("c += 5 → " + c);
        c -= 3;  // same as c = c - 3
        System.out.println("c -= 3 → " + c);
        c *= 2;  // same as c = c * 2
        System.out.println("c *= 2 → " + c);
        c /= 4;  // same as c = c / 4
        System.out.println("c /= 4 → " + c);
        c %= 3;  // same as c = c % 3
        System.out.println("c %= 3 → " + c);
        System.out.println();

        // ===== Unary Operators =====
        System.out.println("=== Unary Operators ===");
        int d = 5;
        System.out.println("d = " + d);
        System.out.println("++d = " + (++d)); // pre-increment
        System.out.println("d++ = " + (d++)); // post-increment
        System.out.println("After d++: " + d);
        System.out.println("--d = " + (--d)); // pre-decrement
        System.out.println("d-- = " + (d--)); // post-decrement
        System.out.println("After d--: " + d);
        System.out.println();

        // ===== Ternary Operator =====
        System.out.println("=== Ternary Operator ===");
        int max = (a > b) ? a : b;
        System.out.println("Max between a and b: " + max);
    }
}
