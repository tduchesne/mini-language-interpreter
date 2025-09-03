package ast;

import types.Value;

import java.util.HashMap;

public class Scope {
    private final Scope parent;
    private final HashMap<String, Value> variables = new HashMap<>();

    protected Scope(Scope parent) {
        this.parent = parent;
    }

    public boolean exists(String name) {
        return variables.containsKey(name) || parent.exists(name);
    }

    public void setValue(String name, Value value) {
        variables.put(name, value);
    }
}
