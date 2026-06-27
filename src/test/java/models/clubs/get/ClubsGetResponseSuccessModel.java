package models.clubs.get;

import models.clubs.ClubsBaseModel;

import java.util.List;

public record ClubsGetResponseSuccessModel(
        Integer count,
        String next,
        String previous,
        List<ClubsBaseModel> results
) {
}
