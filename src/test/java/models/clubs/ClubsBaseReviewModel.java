package models.clubs;

public record ClubsBaseReviewModel(
        Integer id,
        Integer club,
        ClubsBaseReviewUserModel user,
        String review,
        Integer assessment,
        Integer readPages,
        String created,
        String modified
) {
}
