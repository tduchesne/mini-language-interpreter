package types;

public class StringValue implements Value{
    private String value;

    protected StringValue(String value) {
        this.value = value;
    }

    @Override
    public void setValue(Object value) {
        if(value instanceof String){
            this.value = (String) value;
        }
    }

    @Override
    public boolean equals(Value value) {
        if(value instanceof StringValue){
            return this.value.equals(((StringValue) value).value);
        }
        return false;
    }
}
