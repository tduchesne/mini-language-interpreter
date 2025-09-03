package tokens;

/**
 * Token with keywords like if, then, else, etc.
 * */
public abstract class Token {
    private final String text;
    private final int line;
    private final int column;

    protected Token(String text, int line, int column) {
        this.text = text;
        this.line = line;
        this.column = column;
    }

    public String getText() {
        return this.text;
    }

    public String getPosition() {
        return "line : " + this.line + ", " + "col : " + this.column;
    }
}

class TIf extends Token{
    protected TIf(int line, int col) {
        super("if", line, col);
    }
}

class TThen extends Token{
    public TThen(int line, int col) {
        super("then", line, col);
    }
}

class TElse extends Token{
    public TElse(int line, int col) {
        super("else", line, col);
    }
}

class TWhile extends Token{
    public TWhile(int line, int col) {
        super("while", line, col);
    }
}

class TPrint extends Token{
    public TPrint(int line, int col) {
        super("print", line, col);
    }
}

class TRead extends Token{
    public TRead(int line, int col) {
        super("read", line, col);
    }
}
