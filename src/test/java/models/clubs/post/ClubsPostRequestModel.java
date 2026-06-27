package models.clubs.post;

public record ClubsPostRequestModel(String bookTitle,
                                    String bookAuthors,
                                    Integer publicationYear,
                                    String description,
                                    String telegramChatLink) {
}
