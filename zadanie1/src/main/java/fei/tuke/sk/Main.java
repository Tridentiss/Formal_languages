package fei.tuke.sk;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        try {
            /*Scanner scanner = new Scanner(System.in);
            System.out.print("Enter number: ");
            String stringInput = scanner.nextLine().trim();
            System.out.println();*/

            Reader reader = new InputStreamReader(System.in);
            //Reader readerStr = new StringReader(stringInput);
            BufferedReader buffreader = new BufferedReader(reader);

            Lexer lexer = new Lexer(buffreader);
            long result = new Parser(lexer).statement();

            System.out.printf("\nResult %d\n", result);
        } /*catch (Exception e) {
        }*/
        catch (CalculatorException e) {
            System.err.println("Calculator Exception: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}