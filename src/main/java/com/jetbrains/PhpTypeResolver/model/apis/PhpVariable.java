package com.jetbrains.PhpTypeResolver.model.apis;

public class PhpVariable {
    private PhpDocBlock docBlock;
    private String varName;

    public PhpVariable(PhpDocBlock docBlock, String varName) {
        this.docBlock = docBlock;
        this.varName = varName;
    }

    public PhpDocBlock getDocBlock() {
        return this.docBlock;
    }

    public String getName() {
        return this.varName;
    }
}

