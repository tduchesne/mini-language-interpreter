import ast.Lexer;
import exceptions.SyntaxErrorException;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final String FILENAME = "code.txt";
        try {
            File file = new File(FILENAME);
            Scanner scanner = new Scanner(file);
            Lexer lexer = new Lexer(scanner);

            scanner.close();
        }
        catch (NullPointerException e) {
            System.out.println("NullPointerException : " + e.getMessage());
        }
        catch (FileNotFoundException e) {
            System.out.println("FileNotFoundException : " + e.getMessage());
        }
        catch (SyntaxErrorException e) {
            System.out.println(e.getMessage());
        }
    }
}
