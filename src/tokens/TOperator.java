package tokens;

class TPlus extends Token {
    TPlus(int line, int col) {
        super("+", line, col);
    }
}

class TDash extends Token {
    TDash(int line, int col) {
        super("-", line, col);
    }
}

class TStar extends Token {
    TStar(int line, int col) {
        super("*", line, col);
    }
}

class TSlash extends Token {
    TSlash(int line, int col) {
        super("/", line, col);
    }
}
