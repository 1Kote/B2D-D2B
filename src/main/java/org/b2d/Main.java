package org.b2d;

import java.util.Scanner;

//main
public class Main
{
    static void DeToBi(int decimal)
    {
        if (decimal == 0)
        {
            System.out.println("Binary: 0");
        }

        int n = decimal;
        StringBuilder sb = new StringBuilder();

        while (n > 0)
        {
            int mod  = n % 2;
            sb.append(mod);
            n /= 2;
        }
        System.out.println("Binary: " + sb.reverse().toString());


    }
    static void BiToDe(long binary)
    {
        long n = binary;
        int decimal = 0;
        int power = 0;

        while (n > 0)
        {
            long lastDigit = n % 10;
            decimal += (int) (lastDigit * Math.pow(2, power));
            power++;
            n = n / 10;
        }
        System.out.println("Decimal: " + decimal);

    }

    static boolean isBinary(long num)
    {
        if (num < 0) return false;
        if (num == 0) return true;

        long copy = num;
        while (copy > 0)
        {
            if (copy % 10 > 1) return false;
            copy /= 10;
        }
        return true;
    }

    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);
        while (true)
        {
            System.out.println("=============Welcome to the B2D=======================");
            System.out.println("Do you wish to convert a Binary number or a Decimal number?\n" +
                    "1. Decimal\n" +
                    "2. Binary\n" +
                    "3. Exit Application");

            while (!sc.hasNextInt())
            {
                String invalidInput = sc.next();
                System.out.println("ERROR: The input '" + invalidInput + "' is invalid. Try again.");
                System.out.println("Do you wish to convert a Binary number or a Decimal number?\n" +
                        "1. Decimal\n" +
                        "2. Binary\n" +
                        "3. Exit Application");
            }

            int choice = sc.nextInt();
            if (choice == 1)
            {
                System.out.println("Enter a Decimal number: ");

                while (!sc.hasNextInt())
                {
                    String invalid = sc.next();
                    System.out.println("ERROR: The input '" + invalid + "' is not a valid decimal number. Try again.");
                    System.out.println("Enter a Decimal number: ");
                }
                int decimal = sc.nextInt();
                DeToBi(decimal);

            } else if (choice == 2)
            {
                System.out.println("Enter a Binary number: ");
                long binary = -1;
                boolean validInput = false;

                while (!validInput)
                {
                    if(sc.hasNextLong())
                    {
                        binary = sc.nextLong();
                        if(isBinary(binary))
                        {
                            validInput = true;
                        }
                        else
                        {
                            System.out.println("ERROR: '" + binary + "' is not a valid binary number. Try again.");
                            System.out.println("Enter a Binary number: ");
                        }
                    }
                    else
                    {
                        String invalidInput = sc.next();
                        System.out.println("ERROR: '" + invalidInput + "' is not a number. Try again." );
                    }
                }
                BiToDe(binary);
            } else if (choice == 3)
            {
                System.out.println("Exiting application...");
                System.exit(0);
            }
        }
    }
}