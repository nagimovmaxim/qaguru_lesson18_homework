package testData;

public class TestDataBase {
    public String usr;
    public String usrChanged;
    public String usrSurroundedBySpaces;
    public String pwd;
    public String bookTitle;
    public String bookTitleChanged;

    public static final String IP_REGEXP =
            "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}"
                    + "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$";

    public static final String TOKEN_PREFIX =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9";

    public TestDataBase() {
        this.usr = "usr_" + System.currentTimeMillis();
        this.usrChanged = usr + "_changed";
        this.usrSurroundedBySpaces = "  " + usr + "  ";
        this.pwd = "pwd_" + System.currentTimeMillis();
        this.bookTitle = "bookTitle_" + System.currentTimeMillis();
        this.bookTitleChanged = bookTitle + "_changed";

    }
}
