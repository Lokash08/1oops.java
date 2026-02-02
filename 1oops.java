import java.util.Scanner;

public class Assignment6 {

    // 1. Even or Odd
    static void checkEvenOdd(int num) {
        if (num % 2 == 0)
            System.out.println("Number is Even");
        else
            System.out.println("Number is Odd");
    }

    // 2. Positive, Negative or Zero
    static void checkNumberType(int num) {
        if (num > 0)
            System.out.println("Number is Positive");
        else if (num < 0)
            System.out.println("Number is Negative");
        else
            System.out.println("Number is Zero");
    }

    // 3. Count vowels
    static void countVowels(String str) {
        int count = 0;
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                count++;
        }
        System.out.println("Number of vowels: " + count);
    }

    // 4. Count words
    static void countWords(String str) {
        String[] words = str.trim().split("\\s+");
        System.out.println("Number of words: " + words.length);
    }

    // 5. Sum of digits
    static void sumOfDigits(int num) {
        int sum = 0;
        num = Math.abs(num);

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        System.out.println("Sum of digits: " + sum);
    }

    // Main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----- Assignment 6 Program -----");

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        checkEvenOdd(number);
        checkNumberType(number);
        sumOfDigits(number);

        sc.nextLine(); // clear buffer

        System.out.print("\nEnter a string: ");
        String text = sc.nextLine();

        countVowels(text);
        countWords(text);

        sc.close();
    }
}
