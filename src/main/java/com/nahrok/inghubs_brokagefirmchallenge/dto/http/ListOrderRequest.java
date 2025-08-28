package com.nahrok.inghubs_brokagefirmchallenge.dto.http;

import com.nahrok.inghubs_brokagefirmchallenge.util.DateUtils;
import lombok.Data;

import java.text.ParseException;
import java.util.Date;

@Data
public class ListOrderRequest {
    private Long customerId;
    private String startDate;
    private String endDate;

    public Date getFotmattedStartDate() throws ParseException {
        return DateUtils.getDateFromString(startDate);
    }

    public Date getFotmattedEndDate() throws ParseException {
        return DateUtils.getDateFromString(endDate);
    }
}
