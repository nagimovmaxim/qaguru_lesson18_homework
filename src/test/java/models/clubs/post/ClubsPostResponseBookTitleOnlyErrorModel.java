package models.clubs.post;

import java.util.List;

public record ClubsPostResponseBookTitleOnlyErrorModel(List<String> bookAuthors,
                                                       List<String> publicationYear,
                                                       List<String> description,
                                                       List<String> telegramChatLink
) {
}
