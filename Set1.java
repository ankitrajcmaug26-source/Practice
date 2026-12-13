// package Interview_question;

import java.util.Scanner;

public class Set1 {

    // 1 Reverse a String
    public static String revString(String s) {
        String str = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            str += s.charAt(i);
        }
        System.out.println(" reverse of string : " + str);
    }

    // 2. Check for Palindrome
    public static boolean isPalindrome(String s) {
        String str = "";
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                str += s.charAt(i);
            }
        }
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }

    // 3. Fibonacci Series
    public static void Fibonacci(int n) {
        if (n <= 1) {
            System.out.print(0);
        } else if (n == 2) {
            System.out.print(0 + " " + 1 + " ");
        } else {
            int prev2 = 0, prev1 = 1;
            System.out.print(prev2 + " " + prev1 + " ");
            int i = 2;
            while (i < n) {
                int val = prev1 + prev2;
                System.out.print(val + " ");
                prev2 = prev1;
                prev1 = val;
                i++;
            }
        }
        System.out.println();
    }

    // 4. Factorial of a Number
    public static void factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println("factorial of " + n + " is : " + fact);
    }

    // 5. Prime Number Check
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // 6. Count Vowels and Consonants
    public static void counts(String str) {
        int vow = 0, cont = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I' || c == 'O'
                    || c == 'U') {
                vow++;
            } else {
                cont++;
            }
        }
        System.out.println("Number of vowels is: " + vow);
        System.out.println("Number of the const is:" + cont);
    }

    // 7. Sort an Array
    public static void sort(int[] num) {
        for (int i = 0; i < num.length; i++) {
            for (int j = i + 1; j < num.length; j++) {
                if (num[i] > num[j]) {
                    int temp = num[i];
                    num[i] = num[j];
                    num[j] = temp;
                }
            }
        }
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
    }

    // 8. Merge Two Arrays
    public static void merge(int[] num1, int[] num2) {
        int n1 = num1.length, n2 = num2.length;
        int[] ans = new int[n1 + n2];
        int t1 = 0, t2 = 0, k = 0;
        sort(num2);
        sort(num1);
        while (t1 < n1 && t2 < n2) {
            if (num1[t1] < num2[t2]) {
                ans[k++] = num1[t1++];
            } else {
                ans[k++] = num2[t2++];
            }
        }
        while (t1 < n1) {
            ans[k++] = num1[t1++];
        }
        while (t2 < n2) {
            ans[k++] = num2[t2++];
        }

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
        System.out.println();
    }

    // 9. Find the Largest Element in an Array
    public static void largest(int[] nums) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }
        System.out.println("Largest number in the array : " + max);
    }

    // 10. Remove Duplicates from an Array
    public static void removeDuplicate(int[] nums) {
        sort(nums);
        int k = 0;
        System.out.println("Array afte removing the duplicate: ");
        for (int i = 1; i < nums.length; i++) {
            if (nums[k] != nums[i]) {
                nums[++k] = nums[i];
            }
        }

        for (int i = 0; i <= k; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    // 11. Check if a Number is Armstrong
    public static void isArmstrong(int n) {
        long sum = 0;
        int num = n;
        int power = noOfDigits(num);
        while (n > 0) {
            int digit = n % 10;
            sum += Math.pow(digit, power);
            n /= 10;
        }
        if (num == sum) {
            System.out.println(num + " is a valid Armstrong number ");
        } else {
            System.out.println(num + " is not a valid Armstrong number");
        }
    }

    // 12. Reverse a Number
    public static void reverseNumber(int n) {
        int rev = 0;
        int num = n;
        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        System.out.println("Reverse of the " + num + " is: " + rev);
    }

    // 13. Calculate GCD of Two Numbers
    public static void gcd(int n1, int n2) {
        System.out.print("Gcd of " + n1 + " and " + n2);
        while (n2 > 0) {
            int temp = n1 % n2;
            n1 = n2;
            n2 = temp;
        }
        System.out.println(" is : " + n1);
    }

    // 14. Check for Anagram
    public static void isAnagram(String s1, String s2) {
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        if (s1.length() != s2.length()) {
            System.out.println("Is not a valid anagram");
            return;
        }
        char[] freq = new char[26];
        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s2.length(); i++) {
            freq[s2.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                System.out.println("Is not a valid anagram");
                return;
            }
        }
        System.out.println("It is a valid anagram");
    }

    // 15. Count the Number of Digits in a Number
    public static int noOfDigits(int n) {
        if (n == 0)
            return 1;
        int count = 0;
        while (n != 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    // 16. Print the Prime Numbers in a Range
    public static void primeInRange(int start, int end) {

        for (int i = start; i < end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // 17. Find the Second Largest Element in an Array
    public static void secondLargest(int[] nums) {
        int f = Integer.MIN_VALUE;
        int s = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (f < nums[i]) {
                s = f;
                f = nums[i];
            } else if (f > nums[i] && s < nums[i]) {
                s = nums[i];
            }
        }
        System.out.println("Second largest number in the array: " + s);
    }

    // 18. Swap Two Numbers
    public static void swap(int n1, int n2) {
        System.out.println(n1 + " " + n2);
        n1 = n1 ^ n2;
        n2 = n1 ^ n2;
        n1 = n1 ^ n2;
        System.out.println(n1 + " " + n2);
    }

    // 19. Print the Pascal's Triangle
    public static void pascalTringle(int row) {
        for (int i = 0; i < row; i++) {
            for (int sp = 0; sp < row - i; sp++) {
                System.out.print(" ");
            }
            int num = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(num + " ");
                num = num * (i - j) / (j + 1);
            }
            System.out.println();
        }

    }

    // 20. Find the Missing Number in an Array
    public static void missingNumber(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < nums.length; i++) {
            n ^= i;
            n ^= nums[i];
        }
        System.out.println("Missing number from the array: " + n);
    }

    // 21. Convert Decimal to Binary
    public static void binary(int n) {
        String bin = "";
        while (n > 0) {
            int temp = n & 1;
            bin = temp + bin;
            n = n >> 1;
        }
        System.out.println(bin);
    }

    // 22. Check for Perfect Number
    /*
     * A perfect number is a positive integer that is equal to the sum of its
     * positive divisors,
     * excluding the number itself. A divisor of an integer x is an integer that can
     * divide x evenly.
     */

    public static void checkPerfectNumber(int n) {
        int sum = 1;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        if (sum == n) {
            System.out.println(n + " is a perfect number");
        } else {
            System.out.println(n + " is not a perfect number");
        }
    }

    // 23. Implementing a Simple Calculator
    public static void simpleCalculator() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        switch (operator) {
            case '+':
                System.out.println("Result: " + (a + b));
                break;
            case '-':
                System.out.println("Result: " + (a - b));
                break;
            case '*':
                System.out.println("Result: " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Result: " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero!");
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }
    }

    // 24. Find the Sum of Digits of a Number
    public static void sumOfDigit(int n) {
        int sum = 0;
        while (n > 0) {
            sum += (n % 10);
            n /= 10;
        }
        System.out.println("Sum of the digit : " + sum);
    }

    // 25. Find the Length of a String
    public static void stringLength(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            count++;
        }
        System.out.println("length of string " + s + " is : " + count);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== JAVA CODING INTERVIEW PROGRAMS =====");
            System.out.println("1. Reverse a String");
            System.out.println("2. Check for Palindrome");
            System.out.println("3. Fibonacci Series");
            System.out.println("4. Factorial of a Number");
            System.out.println("5. Prime Number Check");
            System.out.println("6. Count Vowels and Consonants");
            System.out.println("7. Sort an Array");
            System.out.println("8. Merge Two Arrays");
            System.out.println("9. Find the Largest Element");
            System.out.println("10. Remove Duplicates from an Array");
            System.out.println("11. Check Armstrong Number");
            System.out.println("12. Reverse a Number");
            System.out.println("13. Calculate GCD");
            System.out.println("14. Check for Anagram");
            System.out.println("15. Count Number of Digits");
            System.out.println("16. Print Prime Numbers in a Range");
            System.out.println("17. Find Second Largest Element");
            System.out.println("18. Swap Two Numbers");
            System.out.println("19. Print Pascal's Triangle");
            System.out.println("20. Find Missing Number in an Array");
            System.out.println("21. Convert Decimal to Binary");
            System.out.println("22. Check Perfect Number");
            System.out.println("23. Implement Simple Calculator");
            System.out.println("24. Find Sum of Digits");
            System.out.println("25. Find Length of a String");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter a string: ");
                    sc.nextLine();
                    String s1 = sc.nextLine();
                    revString(s1);
                    break;
                }

                case 2: {
                    System.out.print("Enter a string: ");
                    sc.nextLine();
                    String s2 = sc.nextLine();
                    System.out.println(isPalindrome(s2));
                    break;
                }

                case 3: {
                    System.out.print("Enter number of terms: ");
                    int num3 = sc.nextInt();
                    Fibonacci(num3);
                    break;
                }

                case 4: {
                    System.out.print("Enter a number: ");
                    int num4 = sc.nextInt();
                    factorial(num4);
                    break;
                }

                case 5: {
                    System.out.print("Enter a number: ");
                    int num5 = sc.nextInt();
                    isPrime(num5);
                    break;
                }

                case 6: {
                    System.out.print("Enter a string: ");
                    sc.nextLine();
                    String s6 = sc.nextLine();
                    counts(s6);
                    break;
                }

                case 7: {
                    System.out.print("Enter array size: ");
                    int n7 = sc.nextInt();

                    int[] num7 = new int[n7];

                    System.out.println("Enter array elements:");
                    for (int i = 0; i < n7; i++) {
                        num7[i] = sc.nextInt();
                    }

                    sort(num7);
                    break;
                }

                case 8: {
                    System.out.print("Enter first array size: ");
                    int n8 = sc.nextInt();

                    int[] nums8 = new int[n8];

                    System.out.println("Enter first array elements:");
                    for (int i = 0; i < n8; i++) {
                        nums8[i] = sc.nextInt();
                    }

                    System.out.print("Enter second array size: ");
                    int n82 = sc.nextInt();

                    int[] nums82 = new int[n82];

                    System.out.println("Enter second array elements:");
                    for (int i = 0; i < n82; i++) {
                        nums82[i] = sc.nextInt();
                    }

                    merge(nums8, nums82);
                    break;
                }

                case 9: {
                    System.out.print("Enter array size: ");
                    int n9 = sc.nextInt();

                    int[] num9 = new int[n9];

                    System.out.println("Enter array elements:");
                    for (int i = 0; i < n9; i++) {
                        num9[i] = sc.nextInt();
                    }

                    largest(num9);
                    break;
                }

                case 10: {
                    System.out.print("Enter array size: ");
                    int n10 = sc.nextInt();

                    int[] num10 = new int[n10];

                    System.out.println("Enter array elements:");
                    for (int i = 0; i < n10; i++) {
                        num10[i] = sc.nextInt();
                    }

                    removeDuplicate(num10);
                    break;
                }

                case 11: {
                    System.out.print("Enter a number: ");
                    int num11 = sc.nextInt();
                    isArmstrong(num11);
                    break;
                }

                case 12: {
                    System.out.print("Enter a number: ");
                    int num12 = sc.nextInt();
                    reverseNumber(num12);
                    break;
                }

                case 13: {
                    System.out.print("Enter first number: ");
                    int num13 = sc.nextInt();

                    System.out.print("Enter second number: ");
                    int num132 = sc.nextInt();

                    gcd(num13, num132);
                    break;
                }

                case 14: {
                    System.out.print("Enter first string: ");
                    sc.nextLine();
                    String s14 = sc.nextLine();

                    System.out.print("Enter second string: ");
                    String s142 = sc.nextLine();

                    isAnagram(s14, s142);
                    break;
                }

                case 15: {
                    System.out.print("Enter a number: ");
                    int num15 = sc.nextInt();
                    System.out.println("Number of digits: " + noOfDigits(num15));
                    break;
                }

                case 16: {
                    System.out.print("Enter starting number: ");
                    int start = sc.nextInt();

                    System.out.print("Enter ending number: ");
                    int end = sc.nextInt();

                    primeInRange(start, end);
                    break;
                }

                case 17: {
                    System.out.print("Enter array size: ");
                    int n17 = sc.nextInt();

                    int[] num17 = new int[n17];

                    System.out.println("Enter array elements:");
                    for (int i = 0; i < n17; i++) {
                        num17[i] = sc.nextInt();
                    }

                    secondLargest(num17);
                    break;
                }

                case 18: {
                    System.out.print("Enter first number: ");
                    int num18 = sc.nextInt();

                    System.out.print("Enter second number: ");
                    int num182 = sc.nextInt();

                    swap(num18, num182);
                    break;
                }

                case 19: {
                    System.out.print("Enter number of rows: ");
                    int rows = sc.nextInt();
                    pascalTringle(rows);
                    break;
                }

                case 20: {
                    System.out.print("Enter array size: ");
                    int n20 = sc.nextInt();

                    int[] num20 = new int[n20];

                    System.out.println("Enter array elements:");
                    for (int i = 0; i < n20; i++) {
                        num20[i] = sc.nextInt();
                    }

                    missingNumber(num20);
                    break;
                }

                case 21: {
                    System.out.print("Enter a decimal number: ");
                    int num21 = sc.nextInt();
                    binary(num21);
                    break;
                }

                case 22: {
                    System.out.print("Enter a number: ");
                    int num22 = sc.nextInt();
                    checkPerfectNumber(num22);
                    break;
                }

                case 23: {
                    simpleCalculator();
                    break;
                }

                case 24: {
                    System.out.print("Enter a number: ");
                    int num24 = sc.nextInt();
                    sumOfDigit(num24);
                    break;
                }

                case 25: {
                    System.out.print("Enter a string: ");
                    sc.nextLine();
                    String s25 = sc.nextLine();
                    stringLength(s25);
                    break;
                }

                case 0:
                    System.out.println("Thank you! Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 0-25.");
            }

        } while (choice != 0);

        sc.close();
    }
}
