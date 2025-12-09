public class RecursiveFactorial {

    public static int calculateFactorial(int n) {
        System.out.println("n = " + n);  

        if (n == 0) {     
            return 1;
        } else {         
            return n * calculateFactorial(n - 1);
        }
    }

    public static void main(String[] args) {
        int number = 5; 

        int result = calculateFactorial(number); 

        System.out.println("Factorial of " + number + " is: " + result);
    }
}
