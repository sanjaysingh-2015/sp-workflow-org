package com.spworkflow.org.exceptions;

public class DuplicateObjectException extends BaseException {
    public DuplicateObjectException(String resource, String field, String value) {
        super(String.format("%s already found with %s: '%s'", resource, field, value));
    }
}

