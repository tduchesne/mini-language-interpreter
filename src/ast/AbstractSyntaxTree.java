package ast;

import tokens.Token;

import java.util.ArrayList;

class AbstractSyntaxTree {

    private final NBlock root;

    protected AbstractSyntaxTree (ArrayList<Token> tokens) {
        root = new NBlock(tokens, null);
    }

}