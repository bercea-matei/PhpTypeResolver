package com.jetbrains.PhpTypeResolver.model.types;

public interface PhpType {
    PhpType MIXED = () -> "mixed";
    String getTypeName();
}
    


