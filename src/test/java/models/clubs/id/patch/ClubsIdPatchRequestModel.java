package models.clubs.id.patch;

public record ClubsIdPatchRequestModel(String bookTitle,
                                       String bookAuthors,
                                       Integer publicationYear,
                                       String description,
                                       String telegramChatLink) {
}
