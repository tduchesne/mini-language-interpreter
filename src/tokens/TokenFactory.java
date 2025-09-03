package tokens;

import exceptions.TokenNotFoundException;

public class TokenFactory {
    private boolean isBlank(String token) {
        String regex = "(\\s)+";
        return token.matches(regex);
    }

    private boolean isLiteralNumber(String token) {
        String regex = "[0-9]+";
        return token.matches(regex);
    }

    public boolean isStringLiteral(String token) {
        String regex = "\"(.)*\"";
        return token.matches(regex);
    }

    private boolean isIdentifier(String token) {
        String regex = "[a-zA-Z]+";
        return token.matches(regex);
    }

    public Token createToken(String token, int line, int col) {
        if(isStringLiteral(token)) {
            return new TText(token, line, col);
        }

        return switch (token) {
            case "if" -> new TIf(line, col);
            case "then" -> new TThen(line, col);
            case "else" -> new TElse(line, col);
            case "while" ->  new TWhile(line, col);
            case "read" -> new TRead(line, col);
            case "print" -> new TPrint(line, col);

            case "(" -> new TLeftPar(line, col);
            case ")" -> new TRightPar(line, col);
            case "{" -> new TLeftBrace(line, col);
            case "}" -> new TRightBrace(line, col);

            case "+" -> new TPlus(line, col);
            case "-" -> new TDash(line, col);
            case "*" -> new TStar(line, col);
            case "/" -> new TSlash(line, col);

            case "==" -> new TDoubleEqual(line, col);
            case "!=" -> new TNotEqual(line, col);

            case "=" -> new TEqual(line, col);
            case "!" -> new TExclm(line, col);
            case ";" -> new TSemiColon(line, col);
            case ":" -> new TColon(line, col);
            case "," -> new TComma(line, col);
            case "\"" -> new TQuote(line, col);

            default -> {
                if(isBlank(token)) {
                    yield new TBlank(token, line, col);
                }

                if(isLiteralNumber(token)) {
                    yield new TNumber(token, line, col);
                }

                if(isIdentifier(token)) {
                    yield new TIdentifier(token, line, col);
                }

                throw new TokenNotFoundException("Token " + token + " not supported");
            }
        };
    }

    public boolean isTBlank(Token token) {
        return token instanceof TBlank;
    }

    public boolean isTIdentifier(Token token) {
        return token instanceof TIdentifier;
    }

    public boolean isTNumber(Token token) {
        return token instanceof TNumber;
    }

    public boolean isTText(Token token) {
        return token instanceof TText;
    }

    public boolean isTEqual(Token token) {
        return token instanceof TEqual;
    }

    public boolean isTLeftBrace(Token token) {
        return token instanceof TLeftBrace;
    }

    public boolean isTRightBrace(Token token) {
        return token instanceof TRightBrace;
    }

    public boolean isTLeftPar(Token token) {
        return token instanceof TLeftPar;
    }

    public boolean isTRightPar(Token token) {
        return token instanceof TRightPar;
    }

    public boolean isTIf(Token token) {
        return token instanceof TIf;
    }

    public boolean isTThen(Token token) {
        return token instanceof TThen;
    }

    public boolean isTElse(Token token) {
        return token instanceof TElse;
    }

    public boolean isTWhile(Token token) {
        return token instanceof TWhile;
    }

    public boolean isTRead(Token token) {
        return token instanceof TRead;
    }

    public boolean isTPrint(Token token) {
        return token instanceof TPrint;
    }

    public boolean isTSemicolon(Token token) {
        return token instanceof TSemiColon;
    }

    public boolean isTStar(Token token) {
        return token instanceof TStar;
    }

    public boolean isTSlash(Token token) {
        return token instanceof TSlash;
    }

    public boolean isTPlus(Token token) {
        return token instanceof TPlus;
    }

    public boolean isTDash(Token token) {
        return token instanceof TDash;
    }

    public boolean isTComma(Token token) {
        return token instanceof TComma;
    }

    public boolean isTDoubleEqual(Token token) {
        return token instanceof TDoubleEqual;
    }

    public boolean isTNotEqual(Token token) {
        return token instanceof TNotEqual;
    }
}
