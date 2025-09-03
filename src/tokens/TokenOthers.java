package tokens;

class TBlank extends Token {
    TBlank(String text, int line, int column) {
        super(text, line, column);
    }
}

class TDoubleEqual extends Token {
    TDoubleEqual(int line, int col) {
        super("==", line, col);
    }
}

class TNotEqual extends Token {
    TNotEqual(int line, int col) {
        super("!=", line, col);
    }
}

class TEqual extends Token {
    TEqual(int line, int col) {
        super("=", line, col);
    }
}

class TExclm extends Token {
    TExclm(int line, int col) {
        super("!", line, col);
    }
}

class TSemiColon extends Token {
    TSemiColon(int line, int col) {
        super(";", line, col);
    }
}

class TQuote extends Token {
    TQuote(int line, int col) {
        super("\"", line, col);
    }
}

class TColon extends Token {
    TColon(int line, int col) {
        super(":", line, col);
    }
}

class TComma extends Token {
    TComma(int line, int col) {
        super(",", line, col);
    }
}