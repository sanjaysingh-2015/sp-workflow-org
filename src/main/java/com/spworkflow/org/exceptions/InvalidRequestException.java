package com.spworkflow.org.exceptions;

public class InvalidRequestException extends BaseException {
    public InvalidRequestException(String resource, String field, String value) {
        super(String.format("%s not found with %s: '%s'", resource, field, value));
    }
}

