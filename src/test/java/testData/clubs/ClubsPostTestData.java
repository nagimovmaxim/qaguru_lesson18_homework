package testData.clubs;

public class ClubsPostTestData {
    public String bookTitle;
    public static final String BOOK_AUTHORS = "OBOBA";
    public static final int PUBLICATION_YEAR = 2147483647;
    public static final String DESCRIPTION = "PIPIPUPU";
    public static final String TELEGRAM_CHAT_LINK = "https://t.me/chat";
    public static final String SAME_BOOK_TITLE_ERROR = "Book Club with this Book Title already exists.";
    public static final String BAD_TELEGRAM_CHAT_LINK = "httpstmechat";
    public static final String BAD_TELEGRAM_CHAT_LINK_ERROR = "Enter a valid URL.";
    public static final String NEED_FIELD_ERROR = "This field is required.";
    public static final String NO_AUTH_ERROR = "Authentication credentials were not provided.";

    public ClubsPostTestData() {
        this.bookTitle = "bookTitle_" + System.currentTimeMillis();
    }
}
