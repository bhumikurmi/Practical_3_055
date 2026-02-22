public class EvenNumbers {
    public static void main(String[] args) {

        int min = 2;
        int max = 0;
        int sum = 0;

        System.out.println("Even numbers between 1 to 100:");

        for(int i = 1; i <= 100; i++) {
            if(i % 2 == 0) {
                System.out.print(i + " ");
                max = i;
                sum += i;
            }
        }

        System.out.println("\nMinimum Even Number: " + min);
        System.out.println("Maximum Even Number: " + max);
        System.out.println("Sum of Even Numbers: " + sum);
    }
}