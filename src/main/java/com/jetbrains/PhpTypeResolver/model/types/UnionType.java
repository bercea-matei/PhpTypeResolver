package com.jetbrains.PhpTypeResolver.model.types;

import java.util.List;
import java.util.stream.Collectors;

public class UnionType implements PhpType{
    private List<PhpType> types;

    public UnionType(List<PhpType> types) {
        this.types = types;
    };
    
    @Override public String getTypeName() {
        return types.stream()
                .map(PhpType::getTypeName)
                .collect(Collectors.joining("|"));
    }
}
