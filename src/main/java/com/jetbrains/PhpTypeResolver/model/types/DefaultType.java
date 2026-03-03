package com.jetbrains.PhpTypeResolver.model.types;

public enum DefaultType implements PhpType {
    NULL, BOOL, INT, FLOAT, STRING, ARRAY, OBJECT, CALLABLE, RESOURCE, MIXED,
    //--hardcoded values for simulation purposes
    //--no full on logic as this is outside our scope
    USER, LOGGER;

    @Override
    public String getTypeName() {
        return name().toLowerCase();
    }

}
