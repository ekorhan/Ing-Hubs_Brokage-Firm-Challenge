package com.nahrok.inghubs_brokagefirmchallenge.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class DateUtils {
    public static final String POINTED_DATE_FORMAT = "dd.MM.yyyy";

    private DateUtils() {
    }

    public static Date getDateFromString(String dateString) throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat(POINTED_DATE_FORMAT);
        return formatter.parse(dateString);
    }
}
