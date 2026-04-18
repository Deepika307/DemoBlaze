package com.srm.demoblaze.testdata;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.srm.demoblaze.model.OrderDetails;
import com.srm.demoblaze.model.UserCredentials;

public final class ExcelDataReader {

    private static final String WORKBOOK_NAME = "testsdata.xlsx";
    private static final String LOGIN_SIGNUP_SHEET = "LoginSignup";
    private static final String ORDER_SHEET = "Order";

    private static final List<UserCredentials> LOGIN_USERS = loadLoginUsers();
    private static final List<OrderDetails> ORDER_DETAILS = loadOrderDetails();

    private ExcelDataReader() {
    }

    public static List<UserCredentials> getLoginUsers() {
        return LOGIN_USERS;
    }

    public static UserCredentials getPrimaryLoginUser() {
        if (LOGIN_USERS.isEmpty()) {
            throw new IllegalStateException("No login/signup data found in " + LOGIN_SIGNUP_SHEET + " sheet.");
        }
        return LOGIN_USERS.get(0);
    }

    public static UserCredentials getLoginUserByUsername(String username) {
        return LOGIN_USERS.stream()
                .filter(user -> user.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No login data found for username: " + username));
    }

    public static OrderDetails getPrimaryOrderDetails() {
        if (ORDER_DETAILS.isEmpty()) {
            throw new IllegalStateException("No order data found in " + ORDER_SHEET + " sheet.");
        }
        return ORDER_DETAILS.get(0);
    }

    public static OrderDetails getOrderDetailsByName(String name) {
        return ORDER_DETAILS.stream()
                .filter(order -> order.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No order data found for name: " + name));
    }

    private static List<UserCredentials> loadLoginUsers() {
        try (InputStream inputStream = ExcelDataReader.class.getClassLoader().getResourceAsStream(WORKBOOK_NAME)) {
            if (inputStream == null) {
                throw new IllegalStateException("Unable to find workbook: " + WORKBOOK_NAME);
            }

            try (XSSFWorkbook workbook = new XSSFWorkbook(inputStream)) {
                Sheet sheet = workbook.getSheet(LOGIN_SIGNUP_SHEET);
                if (sheet == null) {
                    throw new IllegalStateException("Sheet not found: " + LOGIN_SIGNUP_SHEET);
                }

                DataFormatter formatter = new DataFormatter();
                List<UserCredentials> users = new ArrayList<>();

                for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                    Row row = sheet.getRow(rowIndex);
                    if (row == null) {
                        continue;
                    }

                    String username = formatter.formatCellValue(row.getCell(0)).trim();
                    String password = formatter.formatCellValue(row.getCell(1)).trim();

                    if (!username.isEmpty() && !password.isEmpty()) {
                        users.add(new UserCredentials(username, password));
                    }
                }
                return Collections.unmodifiableList(users);
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to load login/signup data from workbook.", exception);
        }
    }

    private static List<OrderDetails> loadOrderDetails() {
        try (InputStream inputStream = ExcelDataReader.class.getClassLoader().getResourceAsStream(WORKBOOK_NAME)) {
            if (inputStream == null) {
                throw new IllegalStateException("Unable to find workbook: " + WORKBOOK_NAME);
            }

            try (XSSFWorkbook workbook = new XSSFWorkbook(inputStream)) {
                Sheet sheet = workbook.getSheet(ORDER_SHEET);
                if (sheet == null) {
                    throw new IllegalStateException("Sheet not found: " + ORDER_SHEET);
                }

                DataFormatter formatter = new DataFormatter();
                List<OrderDetails> orders = new ArrayList<>();

                for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                    Row row = sheet.getRow(rowIndex);
                    if (row == null) {
                        continue;
                    }

                    String name = formatter.formatCellValue(row.getCell(0)).trim();
                    String country = formatter.formatCellValue(row.getCell(1)).trim();
                    String city = formatter.formatCellValue(row.getCell(2)).trim();
                    String creditCard = formatter.formatCellValue(row.getCell(3)).trim();
                    String month = formatter.formatCellValue(row.getCell(4)).trim();
                    String year = formatter.formatCellValue(row.getCell(5)).trim();

                    if (!name.isEmpty()) {
                        orders.add(new OrderDetails(name, country, city, creditCard, month, year));
                    }
                }
                return Collections.unmodifiableList(orders);
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to load order data from workbook.", exception);
        }
    }
}
