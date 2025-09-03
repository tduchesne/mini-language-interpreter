package ast;

public abstract class NStatement extends Node{

}

class AStmtAssign extends NStatement {
    AExprIdentifier identifier;
    NExpression expr;

    protected void setIdentifier(AExprIdentifier identifier) {
        this.identifier = identifier;
    }

    protected void setExpr(NExpression expr) {
        this.expr = expr;
    }
}

class AStmtIf extends NStatement {
    private NCondition condition;
    private NBlock thenBlock;
    private NBlock elseBlock = null;

    protected void setCondition(NCondition condition) {
        this.condition = condition;
    }

    protected void setThenBlock(NBlock thenBlock) {
        this.thenBlock = thenBlock;
    }

    protected void setElseBlock(NBlock elseBlock) {
        this.elseBlock = elseBlock;
    }
}

class AStmtWhile extends NStatement {
    private NCondition condition;
    private NBlock block;

    public void setCondition(NCondition condition) {
        this.condition = condition;
    }

    public void setBlock(NBlock block) {
        this.block = block;
    }
}

class AStmtPrint extends NStatement {
    private NExpression expr;

    public void setExpr(NExpression expr) {
        this.expr = expr;
    }
}

class AStmtRead extends NStatement {
    private AExprLiteralString label;
    private AExprIdentifier identifier;

    public void setLabel(AExprLiteralString label) {
        this.label = label;
    }

    public void setIdentifier(AExprIdentifier identifier) {
        this.identifier = identifier;
    }
}