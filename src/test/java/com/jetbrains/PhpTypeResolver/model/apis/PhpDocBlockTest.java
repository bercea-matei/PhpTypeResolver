package com.jetbrains.PhpTypeResolver.model.apis;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PhpDocBlockTest {

    @Test
    void testGetTagsByName() {
        DocTag varTag1 = new DocTag("var", "int $id");
        DocTag varTag2 = new DocTag("var", "string $name");
        DocTag paramTag = new DocTag("param", "string $input");

        PhpDocBlock block = new PhpDocBlock(Arrays.asList(varTag1, varTag2, paramTag));

        List<DocTag> varResults = block.getTagsByName("var");
        List<DocTag> paramResults = block.getTagsByName("param");
        List<DocTag> emptyResults = block.getTagsByName("return");

        assertEquals(2, varResults.size(), "Should find both @var tags");
        assertEquals(1, paramResults.size(), "Should find the @param tag");
        assertTrue(emptyResults.isEmpty(), "Should return empty list if tag name doesn't exist");
    }
}
