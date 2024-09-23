package wlow01_java_basic._0_test;

import java.time.LocalDateTime;
import java.time.temporal.ChronoField;

public class Main {
    public static void main(String[] args) {
        long aLong = LocalDateTime.now().getLong(ChronoField.NANO_OF_DAY);
        System.out.println(aLong);
    }
}