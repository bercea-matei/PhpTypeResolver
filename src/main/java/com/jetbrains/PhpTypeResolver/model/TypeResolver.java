package com.jetbrains.PhpTypeResolver.model;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import com.jetbrains.PhpTypeResolver.model.apis.*;
import com.jetbrains.PhpTypeResolver.model.types.*;

public class TypeResolver {
    private TypeFactory typeFactory = new TypeFactory();

    public PhpType inferTypeFromDoc(PhpVariable variable) {
        //--return null for ide resposiveness
        if (variable == null)
            return typeFactory.createType("mixed");

        String varName = variable.getName();
        PhpDocBlock varDocBlock = variable.getDocBlock();
        if (varDocBlock == null)
            return typeFactory.createType("mixed");

        List<DocTag> varDocTags = varDocBlock.getTagsByName("var");
        if (varDocTags.isEmpty())
            return typeFactory.createType("mixed");

        Set<PhpType> matchedNameDocTags = new LinkedHashSet<>();
        Set<PhpType> anonymousMatchDocTags = new LinkedHashSet<>();

        for (DocTag dt : varDocTags) {
            String value = dt.getValue().trim();
            if (value.isEmpty())
                continue;

            int dollarIndex = value.indexOf('$');
            if (dollarIndex != -1) {
                String currName = value.substring(dollarIndex).trim().split("\\s+")[0];
                String currTypes = value.substring(0,dollarIndex).trim();

                if ((currName).equals(varName))
                    matchedNameDocTags.addAll(this.splitAndParse(currTypes));

            } else {
                anonymousMatchDocTags.addAll(this.splitAndParse(value.trim()));
            }
        }

        if (!matchedNameDocTags.isEmpty()) {
                return bundleTypes(new ArrayList<>(matchedNameDocTags));
            }

            if (!anonymousMatchDocTags.isEmpty()) {
                return bundleTypes(new ArrayList<>(anonymousMatchDocTags));
            }

        return typeFactory.createType("mixed");
    }

    private List<PhpType> splitAndParse(String typeString) {
        Set<PhpType> result = new LinkedHashSet<>();

        for (String part : typeString.split("\\|")) {
            String cleanPart = part.trim();
            if (!cleanPart.isEmpty())
                result.add(typeFactory.createType(cleanPart));
        }

        return new ArrayList<>(result);
    }

    private PhpType bundleTypes(List<PhpType> types) {
        if (types.isEmpty())
            return typeFactory.createType("mixed");

        if (types.size() == 1) {
            return types.get(0);
        }

        return typeFactory.createUnionType(types);
    }
}
