package com.jetbrains.PhpTypeResolver.model.apis;

import java.util.List;

import com.jetbrains.PhpTypeResolver.model.types.DefaultType;
import com.jetbrains.PhpTypeResolver.model.types.PhpType;
import com.jetbrains.PhpTypeResolver.model.types.UnionType;

public class TypeFactory {
    public TypeFactory() {}

    public PhpType createType(String typeName) {
        try {
            return DefaultType.valueOf(typeName.toUpperCase());
        } catch (Exception e) {
            return PhpType.MIXED; 
        }
    }

    public UnionType createUnionType(List<PhpType> types) {
        return new UnionType(types);
    }
}

