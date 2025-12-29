package com.example.authdemo.shared.exceptions.authexceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ItemNotFoundException extends RuntimeException {

    public ItemNotFoundException(String message) {
        super(message);
    }

    private static final long serialVersionUID = -6876745701308382277L;
}