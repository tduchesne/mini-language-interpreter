package ast;

import exceptions.SyntaxErrorException;
import tokens.Token;
import tokens.TokenFactory;

import java.util.ArrayList;

public abstract class Node {
}

class NBlock extends Node {
    private final ArrayList<NStatement> stmts = new ArrayList<>();
    private final ArrayList<Token> tokens;
    private final Scope scope ;

    protected void addChild(NStatement stmt) {
        stmts.add(stmt);
    }

    public NBlock(ArrayList<Token> tokens, Scope parent) {
        this.tokens = tokens;
        this.scope = new Scope(parent);
        createNBlock(this);
    }

    protected Scope getScope() {
        return scope;
    }

    /**
     * Create node NBlock which starts with TLeftBrace and ends with
     * TRightBrace.
     * @throws SyntaxErrorException when block doesn't start with TLeftBrace.
     * */
    protected void createNBlock(NBlock node) {
        TokenFactory tf = new TokenFactory();
        Token currentToken = tokens.removeFirst();
        String msg = "in createNBlock() : ";

        // Block starts with TLeftBrace.
        if(tf.isTLeftBrace(currentToken)) {
            // Block ends with TRightBrace
            while(!tf.isTRightBrace(currentToken)) {
                addNStatementsToNBlock(node);
                if(!tokens.isEmpty()) {
                    currentToken = tokens.removeFirst();
                }
                else {
                    throw new SyntaxErrorException(msg + "tokens is empty");
                }
            }
        }
        else {
            throw new SyntaxErrorException(msg + "Missing '{'");
        }
    }

    /**
     * Create appropriate statement based on incoming tokens.
     * */
    private void addNStatementsToNBlock(NBlock node) {
        TokenFactory tf = new TokenFactory();
        NStatementFactory nsf = new NStatementFactory(tokens);
        // Loop ends when tokens is empty or incoming token is TRightBrace.
        while(!tokens.isEmpty()) {
            if(tf.isTRightBrace(tokens.getFirst())) {
                break;
            }
            node.addChild(nsf.createNstatement(node.getScope()));
        }
    }
}

