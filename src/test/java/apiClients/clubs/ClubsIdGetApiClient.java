package apiClients.clubs;

import io.qameta.allure.Step;
import models.clubs.ClubsBaseErrorModel;
import models.clubs.ClubsBaseModel;

import static io.restassured.RestAssured.given;
import static specs.clubs.ClubsIdGetSpec.*;

public class ClubsIdGetApiClient {
    @Step("Execute successful request for receive a book club with valid identifier")
    public static ClubsBaseModel mainReq(Integer clubId) {
        return given(clubsIdGetRequestSpec)
                .when()
                .get("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdGetResponseSuccessSpec)
                .extract()
                .as(ClubsBaseModel.class);
    }

    @Step("Execute successful request for receive a book club with wrong club Id")
    public static ClubsBaseErrorModel wrongClubId(Integer clubId) {
        return given(clubsIdGetRequestSpec)
                .when()
                .get("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdGetResponseClubIdErrorSpec)
                .extract()
                .as(ClubsBaseErrorModel.class);
    }
}
