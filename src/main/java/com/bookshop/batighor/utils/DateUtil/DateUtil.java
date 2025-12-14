package com.bookshop.batighor.utils.DateUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {
    public static String dateTimeFormatter( Object date ) {
        DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern( "MMM d, yyyy" );

        if ( date instanceof LocalDate localDate ) {
            return localDate.format( FORMATTER );
        } else if ( date instanceof LocalDateTime localDateTime ) {
            return localDateTime.toLocalDate().format( FORMATTER );
        } else {
            return null;
        }
    }
}
