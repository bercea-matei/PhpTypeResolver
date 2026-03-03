package com.jetbrains.PhpTypeResolver;

import java.util.List;

import com.jetbrains.PhpTypeResolver.model.TypeResolver;
import com.jetbrains.PhpTypeResolver.model.apis.DocTag;
import com.jetbrains.PhpTypeResolver.model.apis.PhpDocBlock;
import com.jetbrains.PhpTypeResolver.model.apis.PhpVariable;
import com.jetbrains.PhpTypeResolver.model.types.PhpType;

public class App {
    public static void main(String[] args) {
        TypeResolver resolver = new TypeResolver();

        // Simulate: /** @var string $id | @var int $id */
        PhpDocBlock doc = new PhpDocBlock(List.of(
            new DocTag("var", "string $id"),
            new DocTag("var", "int $id")
        ));

        PhpVariable var = new PhpVariable(doc, "$id");
        PhpType inferred = resolver.inferTypeFromDoc(var);

        System.out.println(inferred.getTypeName());
    }
}
