package apiClients.clubs;

import io.qameta.allure.Step;
import models.clubs.ClubsBaseErrorModel;
import models.clubs.ClubsBaseModel;
import models.clubs.id.patch.ClubsIdPatchRequestBookTitleOnlydModel;
import models.clubs.id.patch.ClubsIdPatchRequestModel;

import static io.restassured.RestAssured.given;
import static specs.clubs.ClubsIdPatchSpec.*;

public class ClubsIdPatchApiClient {
    @Step("Execute successful request for edit a book club with valid data by valid identifier")
    public static ClubsBaseModel mainReq(Integer clubId, ClubsIdPatchRequestModel body, String accessToken) {
        return given(clubsIdPatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdPatchResponseSuccessSpec)
                .extract()
                .as(ClubsBaseModel.class);
    }

    @Step("Execute successful request for edit a book club with title book only by valid identifier")
    public static ClubsBaseModel goodReqWithTitleBookOnly(Integer clubId, ClubsIdPatchRequestBookTitleOnlydModel body, String accessToken) {
        return given(clubsIdPatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdPatchResponseSuccessSpec)
                .extract()
                .as(ClubsBaseModel.class);
    }

    @Step("Execute bad request for edit a book club with valid data by wrong identifier")
    public static ClubsBaseErrorModel wrongClubId(Integer clubId, ClubsIdPatchRequestModel body, String accessToken) {
        return given(clubsIdPatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdPatchClubIdErrorSpec)
                .extract()
                .as(ClubsBaseErrorModel.class);
    }

    @Step("Execute bad request for edit a book club with valid data by wrong identifier")
    public static ClubsBaseErrorModel wrongNoAuthReq(Integer clubId, ClubsIdPatchRequestModel body) {
        return given(clubsIdPatchRequestSpec)
                .body(body)
                .when()
                .patch("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdPatchNoAuthErrorSpec)
                .extract()
                .as(ClubsBaseErrorModel.class);
    }
}
