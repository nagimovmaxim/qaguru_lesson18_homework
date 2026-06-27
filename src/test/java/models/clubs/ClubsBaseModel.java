package models.clubs;

import java.util.List;

public record ClubsBaseModel(
        Integer id,
        String bookTitle,
        String bookAuthors,
        Integer publicationYear,
        String description,
        String telegramChatLink,
        Integer owner,
        List<Integer> members,
        List<ClubsBaseReviewModel> reviews,
        String created,
        String modified
) {
}
