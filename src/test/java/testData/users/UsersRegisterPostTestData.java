package testData.users;

public class UsersRegisterPostTestData {
    public static final String EXIST_UNAME_ERROR =
            "A user with that username already exists.";
    public static final String BLANK_FIELD_ERROR =
            "This field may not be blank.";
    public static final String LONG_UNAME_ERROR =
            "Ensure this field has no more than 150 characters.";
    public static final String LONG_UNAME =
            "U" .repeat(151);
    public static final String LONG_PWD_ERROR =
            "Ensure this field has no more than 128 characters.";
    public static final String LONG_PWD =
            "U" .repeat(129);
    public static final String BAD_UNAME_ERROR =
            "Enter a valid username. This value may contain only letters, numbers, and @/./+/-/_ characters.";
    public static final String BAD_UNAME_SYMBOLS =
            "' -- ";
    public static final String BAD_UNAME_SYMBOLS_SPACE =
            "sd fsd";
}
