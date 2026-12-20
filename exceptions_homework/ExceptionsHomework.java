package exceptions_homework;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Homework exercises practicing Java Exception Handling (try-catch-finally, throw, custom exceptions).
 */
public class ExceptionsHomework {

    /**
     * Entry point of the application that runs all exception handling tasks.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Task 1: Reciprocal ===");
        task1Reciprocal(scanner);

        System.out.println("\n=== Task 2: Array Sum ===");
        task2ArraySum(scanner);

        System.out.println("\n=== Task 3: Division ===");
        task3Division(scanner);

        System.out.println("\n=== Task 4: Read File Contents ===");
        task4ReadFile(scanner);

        System.out.println("\n=== Task 5: Square Root (try-catch-finally) ===");
        task5SquareRoot(scanner);

        System.out.println("\n=== Task 6: Three Custom Exceptions (Single Catch) ===");
        try {
            throwThreeExceptions(2);
        } catch (FirstCustomException | SecondCustomException | ThirdCustomException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }

        System.out.println("\n=== Task 7: Age Validation ===");
        task7CheckAge(scanner);

        System.out.println("\n=== Task 8: Email Validation ===");
        task8ValidateEmail(scanner);

        System.out.println("\n=== Task 9: Positive Quotient ===");
        task9PositiveQuotient(scanner);

        System.out.println("\n=== Task 10 (*): Count Words in File ===");
        task10CountWordsInFile(scanner);

        System.out.println("\n=== Task 11 (*): String Operations ===");
        task11StringOperations(scanner);

        scanner.close();
    }

    /**
     * Task 1: Reads an integer from the user and prints its reciprocal.
     * Throws an exception if the user enters 0.
     */
    public static void task1Reciprocal(Scanner scanner) {
        try {
            System.out.print("Enter an integer: ");
            int number = Integer.parseInt(scanner.nextLine());
            if (number == 0) {
                throw new ArithmeticException("Cannot calculate the reciprocal of zero.");
            }
            double reciprocal = 1.0 / number;
            System.out.println("Reciprocal: " + reciprocal);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid integer.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 2: Reads an array of integers from the user and calculates their sum.
     * Throws an exception if a non-integer value is entered.
     */
    public static void task2ArraySum(Scanner scanner) {
        try {
            System.out.print("Enter the number of elements in the array: ");
            int size = Integer.parseInt(scanner.nextLine());
            if (size < 0) {
                throw new IllegalArgumentException("Array size cannot be negative.");
            }

            int[] numbers = new int[size];
            int sum = 0;

            for (int i = 0; i < size; i++) {
                System.out.print("Enter integer #" + (i + 1) + ": ");
                numbers[i] = Integer.parseInt(scanner.nextLine());
                sum += numbers[i];
            }
            System.out.println("Sum of array elements: " + sum);
        } catch (NumberFormatException e) {
            System.out.println("Error: Non-integer value entered. Only integers are allowed.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 3: Reads two numbers from the user and divides them.
     * Throws an exception if the second number is 0.
     */
    public static void task3Division(Scanner scanner) {
        try {
            System.out.print("Enter the first number: ");
            double num1 = Double.parseDouble(scanner.nextLine());
            System.out.print("Enter the second number: ");
            double num2 = Double.parseDouble(scanner.nextLine());

            if (num2 == 0) {
                throw new ArithmeticException("Division by zero is not allowed.");
            }
            System.out.println("Result: " + (num1 / num2));
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numeric input.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 4: Reads a file name from the user and prints its contents to the console.
     * Throws an exception if the file does not exist or cannot be opened.
     */
    public static void task4ReadFile(Scanner scanner) {
        System.out.print("Enter file name to read: ");
        String fileName = scanner.nextLine();
        File file = new File(fileName);

        try {
            if (!file.exists() || !file.canRead()) {
                throw new FileNotFoundException("File does not exist or cannot be opened: " + fileName);
            }
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 5: Reads an integer and prints its square root.
     * Prints "Invalid number" on invalid/negative input and always prints "Good bye" in finally.
     */
    public static void task5SquareRoot(Scanner scanner) {
        try {
            System.out.print("Enter an integer for square root: ");
            int number = Integer.parseInt(scanner.nextLine());
            if (number < 0) {
                throw new IllegalArgumentException();
            }
            System.out.println("Square root: " + Math.sqrt(number));
        } catch (Exception e) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }

    /**
     * Task 6: Method that throws one of three custom exceptions depending on the input code.
     */
    public static void throwThreeExceptions(int choice)
            throws FirstCustomException, SecondCustomException, ThirdCustomException {
        if (choice == 1) {
            throw new FirstCustomException("First custom exception occurred.");
        } else if (choice == 2) {
            throw new SecondCustomException("Second custom exception occurred.");
        } else {
            throw new ThirdCustomException("Third custom exception occurred.");
        }
    }

    /**
     * Task 7: Prompts the user to enter their age and validates that it is between 0 and 120.
     */
    public static void task7CheckAge(Scanner scanner) {
        try {
            System.out.print("Enter your age: ");
            int age = Integer.parseInt(scanner.nextLine());
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age must be between 0 and 120.");
            }
            System.out.println("Valid age entered: " + age);
        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a valid integer.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 8: Reads a string from the user and validates whether it is a valid email address.
     */
    public static void task8ValidateEmail(Scanner scanner) {
        try {
            System.out.print("Enter an email address: ");
            String email = scanner.nextLine();
            if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                throw new IllegalArgumentException("Invalid email address format.");
            }
            System.out.println("Valid email address: " + email);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 9: Reads two integers and calculates their quotient.
     * Throws an exception if the second integer is 0 or negative.
     */
    public static void task9PositiveQuotient(Scanner scanner) {
        try {
            System.out.print("Enter the first integer: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter the second integer (must be > 0): ");
            int b = Integer.parseInt(scanner.nextLine());

            if (b <= 0) {
                throw new IllegalArgumentException("The second integer must be positive (greater than 0).");
            }
            System.out.println("Quotient: " + (a / b));
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integers.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 10 (*): Reads a file name and counts the number of words in the file.
     * Throws an exception if the file does not exist or cannot be opened.
     */
    public static void task10CountWordsInFile(Scanner scanner) {
        System.out.print("Enter file name to count words: ");
        String fileName = scanner.nextLine();
        File file = new File(fileName);

        try {
            if (!file.exists() || !file.canRead()) {
                throw new FileNotFoundException("File does not exist or cannot be opened: " + fileName);
            }
            Scanner fileScanner = new Scanner(file);
            int wordCount = 0;
            while (fileScanner.hasNext()) {
                fileScanner.next();
                wordCount++;
            }
            fileScanner.close();
            System.out.println("Total words in file: " + wordCount);
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Task 11 (*): Reads a string and converts it to uppercase, reverses it, and counts vowels.
     * Throws exceptions if the string is null, empty, or contains non-alphabetic characters.
     */
    public static void task11StringOperations(Scanner scanner) {
        try {
            System.out.print("Enter a text string (letters and spaces only): ");
            String input = scanner.nextLine();

            if (input == null || input.trim().isEmpty()) {
                throw new IllegalArgumentException("Input string cannot be empty or null.");
            }
            if (!input.matches("[a-zA-Z\\s]+")) {
                throw new IllegalArgumentException("Invalid input: string must contain only letters and spaces.");
            }

            String upper = input.toUpperCase();
            String reversed = new StringBuilder(input).reverse().toString();

            int vowelCount = 0;
            for (char c : input.toLowerCase().toCharArray()) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowelCount++;
                }
            }

            System.out.println("Uppercase: " + upper);
            System.out.println("Reversed: " + reversed);
            System.out.println("Vowel count: " + vowelCount);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

/**
 * First custom exception class for Task 6.
 */
class FirstCustomException extends Exception {
    public FirstCustomException(String message) {
        super(message);
    }
}

/**
 * Second custom exception class for Task 6.
 */
class SecondCustomException extends Exception {
    public SecondCustomException(String message) {
        super(message);
    }
}

/**
 * Third custom exception class for Task 6.
 */
class ThirdCustomException extends Exception {
    public ThirdCustomException(String message) {
        super(message);
    }
}
