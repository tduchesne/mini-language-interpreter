package ast;

import tokens.Token;
import tokens.TokenFactory;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Convert file scanner to Tokens then create an AbstractSyntaxTree.
 * */
public class Lexer {
    private final ArrayList<Token> tokens = new ArrayList<>();
    private final AbstractSyntaxTree ast;

    public Lexer(Scanner scanner) {
        int lineNumber = 0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            convertLine(line, lineNumber);
            lineNumber += 1;
        }
        ast = createAbstractSyntaxTree();
        System.out.println("Tree successfully created");
    }

    /**
     * Evaluate tokens and create an AbstractSyntaxTree.
     * */
    private AbstractSyntaxTree createAbstractSyntaxTree() {
        return new AbstractSyntaxTree(tokens);
    }

    /**
     * Convert a line of file scanner to tokens.
     * This methode uses Interpreter.convertWord().
     * */
    private void convertLine(String line, int lineNumber) {
        final String REGEX_BLANK = "\\s+";
        final String REGEX_STRING_LITERAL = "\"(.)*\"";
        final String REGEX = REGEX_BLANK + '|' + REGEX_STRING_LITERAL;
        final String[] splited = line.splitWithDelimiters(REGEX, 0);

        int colNumber = 0;
        for(String word : splited) {
            if(word.matches(REGEX_STRING_LITERAL)) {
                tokens.add(new TokenFactory().createToken(word, lineNumber, colNumber));
            }
            else {
                convertWord(word, colNumber, lineNumber);
            }
            colNumber += word.length();
        }
    }

    /**
     * Convert a word to Tokens :
     * example "a=b+c" -> TIdentifier, TEqual, TIdentifier, TPlus, TIdentifier.
     * example "print("abc");" -> TPrint, TLeftPar, TText, TRightPar,
     *     TSemiColon.
     * */
    private void convertWord(String word, int lineNumber, int colNumber) {
        final String DELIMINATORS = "={2}|!=|\\(|\\)|\\{|\\}|\\+|-|\\*|\\/|!|;|\\\"|:|,|=";
        final TokenFactory tf = new TokenFactory();
        String[] split = word.splitWithDelimiters(DELIMINATORS, 0);

        for(String s : split) {
            if(!s.isEmpty()) {
                Token token = tf.createToken(s, lineNumber, colNumber);
                // remove blank tokens (blank could be useful)
                if(!tf.isTBlank(token)){
                    tokens.add(tf.createToken(s, lineNumber, colNumber));
                }
                colNumber += s.length();
            }
        }
    }
}
