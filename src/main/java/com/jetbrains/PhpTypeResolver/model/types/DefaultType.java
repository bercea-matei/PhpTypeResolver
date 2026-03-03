package com.jetbrains.PhpTypeResolver.model.types;

public enum DefaultType implements PhpType {
    NULL, BOOL, INT, FLOAT, STRING, ARRAY, OBJECT, CALLABLE, RESOURCE, MIXED;

    @Override
    public String getTypeName() {
        return name().toLowerCase();
    }

}
