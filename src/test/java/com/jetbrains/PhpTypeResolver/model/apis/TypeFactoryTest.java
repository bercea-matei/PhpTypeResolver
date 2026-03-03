package com.jetbrains.PhpTypeResolver.model.apis;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.jetbrains.PhpTypeResolver.model.types.DefaultType;
import com.jetbrains.PhpTypeResolver.model.types.PhpType;

class TypeFactoryTest {
    private final TypeFactory factory = new TypeFactory();

    @Test
    void testCreateKnownType() {
        PhpType type = factory.createType("int");

        assertEquals(DefaultType.INT, type);
    }

    @Test
    void testCreateTypeCaseInsensitivity() {
        assertEquals(DefaultType.STRING, factory.createType("STRING"));
        assertEquals(DefaultType.STRING, factory.createType("String"));
    }

    @Test
    void testFallbackToMixed() {
        PhpType type = factory.createType("UserRepository");

        assertEquals(PhpType.MIXED, type);
    }

    @Test
    void testNullAndEmpty() {
        assertEquals(PhpType.MIXED, factory.createType(null));
        assertEquals(PhpType.MIXED, factory.createType(""));
    }
}


