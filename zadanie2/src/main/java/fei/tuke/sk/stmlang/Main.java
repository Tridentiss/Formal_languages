package fei.tuke.sk.stmlang;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            // Vytvorenie lexeru a parsera
            FileReader fileReader = new FileReader("C:\\Users\\senta\\Documents\\Formálne jazyky\\Zadania\\fj_stmlang_template\\fj_stmlang\\stmlang\\src\\main\\resources\\input.txt");
            Lexer lexer = new Lexer(fileReader);
            Parser parser = new Parser(lexer);

            // Analyzovanie vstupu a vytvorenie definície stavového automatu
            StateMachineDefinition stateMachine = parser.stateMachine();


            // Vytvorenie generátora kódu a výstupného súboru
            FileWriter fileWriter = new FileWriter("C:\\Users\\senta\\Documents\\Formálne jazyky\\na_puschovanie\\fj-8049\\zadanie2\\src\\files\\output.c");
            Generator generator = new Generator(stateMachine, fileWriter);

            // Generovanie kódu
            generator.generateCode();

            // Zatvorenie vstupného a výstupného súboru
            fileReader.close();
            fileWriter.close();

            System.out.println("Generovanie kódu úspešne dokončené.");

        } catch (IOException e) {
            System.err.println("Chyba pri práci so súbormi: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Vyskytla sa chyba: " + e.getMessage());
        }
    }
}
