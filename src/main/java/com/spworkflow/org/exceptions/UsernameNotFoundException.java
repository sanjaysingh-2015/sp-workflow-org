package com.spworkflow.org.exceptions;

public class UsernameNotFoundException extends BaseException {
    public UsernameNotFoundException(String resource) {
        super(resource);
    }
}
