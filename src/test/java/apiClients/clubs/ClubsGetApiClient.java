package apiClients.clubs;

import io.qameta.allure.Step;
import models.clubs.get.ClubsGetResponseSuccessModel;

import static io.restassured.RestAssured.given;
import static specs.clubs.ClubsGetSpec.clubsGetRequestSpec;
import static specs.clubs.ClubsGetSpec.clubsGetResponseSuccessSpec;

public class ClubsGetApiClient {
    @Step("Execute successful request for getting list of clubs")
    public static ClubsGetResponseSuccessModel mainReq() {
        return given(clubsGetRequestSpec)
                .when()
                .get("/clubs/")
                .then()
                .spec(clubsGetResponseSuccessSpec)
                .extract()
                .as(ClubsGetResponseSuccessModel.class);
    }
}
