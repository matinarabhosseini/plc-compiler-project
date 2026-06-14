package main.ast.types;

import main.visitor.IVisitor;

public class PrimitiveType extends Type {
    public enum Primitive {
        INT,
        FLOAT,
        DOUBLE,
        CHAR,
        BOOL,
        VOID
    }

    private Primitive primitive;

    public PrimitiveType(Primitive primitive) {
        this.primitive = primitive;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public Primitive getPrimitive() {
        return primitive;
    }

    public void setPrimitive(Primitive primitive) {
        this.primitive = primitive;
    }

    @Override
    public String getStr() {
        switch (primitive) {
            case INT:
                return "int";
            case FLOAT:
                return "float";
            case DOUBLE:
                return "double";
            case CHAR:
                return "char";
            case BOOL:
                return "bool";
            case VOID:
                return "void";
            default:
                return "";
        }
    }

    @Override
    public String toString() {
        return getStr();
    }
}
