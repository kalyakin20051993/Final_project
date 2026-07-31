package utils;

public class TestData {

    private static final String EMAIL_DOMAIN = "@test.local";
    private static final String DEFAULT_PASSWORD = "Qwerty12345";

    public static String email() {
        return "qa_user_" + System.currentTimeMillis() + EMAIL_DOMAIN;
    }

    public static String password() {
        return DEFAULT_PASSWORD;
    }

    public static String adTitle() {
        return "QA ad " + System.currentTimeMillis();
    }

    public static String adDescription() {
        return "Описание объявления для UI автотеста";
    }

    public static int adPrice() {
        return 12345;
    }
}
