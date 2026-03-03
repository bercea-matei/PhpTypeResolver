package com.jetbrains.PhpTypeResolver.model;

import java.util.Arrays;

import com.jetbrains.PhpTypeResolver.model.apis.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TypeResolverTest {
    private final TypeResolver resolver = new TypeResolver();

    private PhpVariable createVar(String varName, DocTag... tags) {
        PhpDocBlock block = new PhpDocBlock(Arrays.asList(tags));
        return new PhpVariable(block, varName);
    }

    @Test
    void testStandardType() {
        // /** @var User */ for $user
        PhpVariable var = createVar("$user", new DocTag("var", "User"));
        assertEquals("user", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testUnionType() {
        // /** @var string|int */ for $id
        PhpVariable var = createVar("$id", new DocTag("var", "string|int"));
        assertEquals("string|int", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testNamedTagMatch() {
        // /** @var Logger $log */ for $log
        PhpVariable var = createVar("$log", new DocTag("var", "Logger $log"));
        assertEquals("logger", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testNameMismatch() {
        // /** @var Admin $adm */ for $guest
        //--should ignore and return mixed
        PhpVariable var = createVar("$guest", new DocTag("var", "Admin $adm"));
        assertEquals("mixed", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testPrioritySpecificOverAnonymous() {
        // /** @var int (anonymous)
        // @var string $name (specific) */
        //--if we are looking for $name, it should be string, not int.
        PhpVariable var = createVar("$name",
            new DocTag("var", "int"),
            new DocTag("var", "string $name")
        );
        assertEquals("string", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testMultipleSpecificTags() {
        // /** @var string $id
        // @var int $id */var
        //--should be string|int
        PhpVariable var = createVar("$id",
            new DocTag("var", "string $id"),
            new DocTag("var", "int $id")
        );
        assertEquals("string|int", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testFallback() {
        //--we pass null instead of a variable
        assertEquals("mixed", resolver.inferTypeFromDoc(null).getTypeName());
        //--no docblock -> mixed
        PhpVariable varNoDB = new PhpVariable(null, "$none");
        assertEquals("mixed", resolver.inferTypeFromDoc(varNoDB).getTypeName());
        //--docblock has no tags
        PhpVariable varNoTag = createVar("$none");
        assertEquals("mixed", resolver.inferTypeFromDoc(varNoTag).getTypeName());
        //--we have no match with the name
        PhpVariable varNoMatch = createVar("$none", new DocTag("var", "Admin $adm"));
        assertEquals("mixed", resolver.inferTypeFromDoc(varNoMatch).getTypeName());
    }

    @Test
    void testMessyWhitespaceAndPipes() {
        //--test spaces around the union pipe and multiple spaces between type and name
        // /** @var   int   |   string       $id  */
        //--should return int|string not mixed|mixed
        PhpVariable var = createVar("$id", new DocTag("var", "  int   |   string       $id  "));

        assertEquals("int|string", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testDeduplication() {
        // /** @var string $id
        // @var string $id */
        //--should be "string", not "string|string"
        PhpVariable var = createVar("$id",
            new DocTag("var", "string $id"),
            new DocTag("var", "string $id")
        );

        assertEquals("string", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testMalformedUnion() {
        // /** @var |string||int| $id */
        //--should be string|int
        PhpVariable var = createVar("$id", new DocTag("var", "|string||int| $id"));

        assertEquals("string|int", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testEmptyVarTag() {
        // /** @var */
        PhpVariable var = createVar("$any", new DocTag("var", "   "));
        assertEquals("mixed", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testTrailingComments() {
        // /** @var User $id This is a comment */
        PhpVariable var = createVar("$id", new DocTag("var", "User $id This is a comment"));
        assertEquals("user", resolver.inferTypeFromDoc(var).getTypeName());
    }

    @Test
    void testMissingType() {
        // /** @var $id */
        // should be mixed, as we don't have a type
        PhpVariable var = createVar("$id", new DocTag("var", "$id"));
        assertEquals("mixed", resolver.inferTypeFromDoc(var).getTypeName());
        // /** @var $id
        // @var string $id*/
        // should ignore @var $id and return just string
        PhpVariable varSemiSpecif = createVar("$id", new DocTag("var", "$id"), new DocTag("var", "string $id"));
        assertEquals("string", resolver.inferTypeFromDoc(varSemiSpecif).getTypeName());
    }

    @Test
    void testCaseSensitivity() {
        // /** @var string $ID */
        // should be mixed, as $id != $ID
        PhpVariable var = createVar("$id", new DocTag("var", "string $ID"));
        assertEquals("mixed", resolver.inferTypeFromDoc(var).getTypeName());
    }

}
