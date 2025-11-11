public class FactorialProgram {
    public static void main(String[] args) {
        int n = 5; // You can change this value to calculate factorial of different numbers
        long factorial = 1;
        
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        
        System.out.println("Factorial of " + n + " is " + factorial);
    }
}
