package models.clubs.post;

import java.util.List;

public record ClubsPostResponseSuccessModel(Integer id,
                                            String bookTitle,
                                            String bookAuthors,
                                            Integer publicationYear,
                                            String description,
                                            String telegramChatLink,
                                            Integer owner,
                                            List<Integer> members,
                                            List<Integer> reviews,
                                            String created,
                                            Boolean modified
) {
}
