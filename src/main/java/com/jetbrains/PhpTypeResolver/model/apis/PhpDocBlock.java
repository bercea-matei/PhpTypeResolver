package com.jetbrains.PhpTypeResolver.model.apis;

import java.util.List;
import java.util.stream.Collectors;

public class PhpDocBlock {
    private List<DocTag> docTags;

    public PhpDocBlock(List<DocTag> docTags) {
        this.docTags = docTags;
    }

    public List<DocTag> getTagsByName(String tagName) {
        return docTags.stream()
                        .filter(s -> s.getTagName().equals(tagName))
                        .collect(Collectors.toList());
    }
}

