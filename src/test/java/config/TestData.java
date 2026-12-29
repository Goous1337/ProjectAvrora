package config;

import java.util.UUID;

public final class TestData {
    private TestData() {
    }

    public static final String VALID_PASSWORD = "Test@1234";
    public static final String SUCCESS_STATUS = "Success";
    public static final String EXISTING_BOOK_ISBN = "9781449325862";
    public static final String UNKNOWN_BOOK_ISBN = "0000000000000";
    public static final String USER_ID_FIELD_CREATE = "userID";
    public static final String USER_ID_FIELD_GET = "userId";
    public static final String TOKEN_FIELD = "token";

    // Synthetic, non-personal fixtures shared by UI tests.
    public static final String UI_FULL_NAME = "Avrora Test User";
    public static final String UI_EMAIL = "avrora.test@example.com";
    public static final String UI_INVALID_EMAIL = "avrora.invalid-email";
    public static final String PRACTICE_FIRST_NAME = "Avrora";
    public static final String PRACTICE_LAST_NAME = "Automation";
    public static final String PRACTICE_EMAIL = "avrora.practice@example.com";
    public static final String PRACTICE_MOBILE = "9876543210";
    public static final String PROMPT_TEXT = "Avrora QA";

    public static String uniqueUsername() {
        return "avrora_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
}
