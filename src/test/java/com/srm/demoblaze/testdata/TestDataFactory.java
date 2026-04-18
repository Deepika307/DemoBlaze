package com.srm.demoblaze.testdata;

import java.util.concurrent.atomic.AtomicInteger;

import com.srm.demoblaze.model.OrderDetails;
import com.srm.demoblaze.model.UserCredentials;

public final class TestDataFactory {

    private static final AtomicInteger COUNTER = new AtomicInteger();

    private TestDataFactory() {
    }

    public static UserCredentials createUniqueUser() {
        String uniqueValue = System.currentTimeMillis() + String.valueOf(COUNTER.incrementAndGet());
        return new UserCredentials("test_user_" + uniqueValue, "Pwd@" + uniqueValue);
    }

    public static UserCredentials createUniqueSignupUserFromExcelSeed() {
        UserCredentials baseUser = ExcelDataReader.getPrimaryLoginUser();
        return createUniqueSignupUserFrom(baseUser);
    }

    public static UserCredentials createUniqueSignupUserFrom(UserCredentials baseUser) {
        String uniqueValue = System.currentTimeMillis() + String.valueOf(COUNTER.incrementAndGet());
        return new UserCredentials(baseUser.getUsername() + "_" + uniqueValue, baseUser.getPassword());
    }

    public static UserCredentials getPrimaryExcelUser() {
        return ExcelDataReader.getPrimaryLoginUser();
    }

    public static String createWrongPasswordFor(UserCredentials userCredentials) {
        return userCredentials.getPassword() + "_wrong";
    }

    public static OrderDetails createValidOrderDetails() {
        return ExcelDataReader.getPrimaryOrderDetails();
    }

    public static OrderDetails getPrimaryExcelOrderDetails() {
        return ExcelDataReader.getPrimaryOrderDetails();
    }

    public static OrderDetails createOrderDetailsWithEmptyNameAndCard() {
        OrderDetails baseOrder = ExcelDataReader.getPrimaryOrderDetails();
        return new OrderDetails("", baseOrder.getCountry(), baseOrder.getCity(), "",
                baseOrder.getMonth(), baseOrder.getYear());
    }

    public static OrderDetails getExcelOrderDetailsFor(String name) {
        return ExcelDataReader.getOrderDetailsByName(name);
    }
}
