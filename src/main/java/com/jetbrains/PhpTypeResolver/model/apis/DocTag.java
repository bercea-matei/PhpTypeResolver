package com.jetbrains.PhpTypeResolver.model.apis;

public class DocTag {
    private String context;
    //--internal helper for simulation purposes
    private String tagName;

    public DocTag(String tagName, String context) {
        this.tagName = tagName;
        this.context = context;
    }

    public String getValue() {
        return this.context;
    }

    //--internal helper for simulation purposes
    String getTagName() {
        return this.tagName;
    }
}

