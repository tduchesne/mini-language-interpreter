package ast;

import types.Value;

public abstract class NExpression {
    Value value;

    public void setValue(Value value) {
        this.value = value;
    }

    public void getValue(Value v) {
        this.value = v;
    }
}

class AExprIdentifier extends NExpression {

}

class AExprLiteralNumber extends NExpression {

}

class AExprLiteralString extends NExpression {

}

abstract class AExprUnaryOperation extends NExpression {
    NExpression nExpr;
    public void setNExpr(NExpression nExpr) {
        this.nExpr = nExpr;
    }
}

abstract class AExprBinaryOperation extends NExpression {
    private NExpression left;
    private NExpression right;

    public void setLeft(NExpression left) {
        this.left = left;
    }

    public void setRight(NExpression right) {
        this.right = right;
    }

    public boolean hasRight() {
        return this.right != null;
    }
}

class AExprPosOperation extends AExprUnaryOperation {

}

class AExprNegOperation extends AExprUnaryOperation {

}

class AExprAddOperation extends AExprBinaryOperation {

}

class AExprSubOperation extends AExprBinaryOperation {

}

class AExprMulOperation extends AExprBinaryOperation {

}

class AExprDivOperation extends AExprBinaryOperation {

}