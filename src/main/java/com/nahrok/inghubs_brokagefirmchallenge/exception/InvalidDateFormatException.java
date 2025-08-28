package com.nahrok.inghubs_brokagefirmchallenge.exception;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class InvalidDateFormatException extends IngHubsException {
    private static final String INVALID_DATE_FORMAT = "Invalid Date Format";

    private List<String> format;

    public InvalidDateFormatException() {
        super(INVALID_DATE_FORMAT);
    }

    public InvalidDateFormatException(String... format) {
        super(INVALID_DATE_FORMAT);
        this.format = List.of(format);
    }


}
