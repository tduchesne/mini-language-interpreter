package types;

import exceptions.TypeInvalidException;

public class IntValue implements Value {
    Integer value;

    protected IntValue(int value) {
        this.value = value;
    }

    @Override
    public void setValue(Object value) {
        if(value instanceof Integer) {
            this.value = (Integer) value;
        }
    }

    @Override
    public boolean equals(Value value) {
        if(value instanceof IntValue) {
            return this.value.equals(((IntValue) value).value);
        }
        throw new TypeInvalidException();
    }
}
