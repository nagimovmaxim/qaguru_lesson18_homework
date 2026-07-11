package apiClients.clubs;

import io.qameta.allure.Step;
import models.clubs.ClubsBaseModel;
import models.clubs.post.*;

import static io.restassured.RestAssured.given;
import static specs.clubs.ClubsPostSpec.*;

public class ClubsPostApiClient {
    @Step("Execute successful request for create a book club with valid data")
    public static ClubsBaseModel mainReq(ClubsPostRequestModel body, String accessToken) {
        return given(clubsPostRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .post("/clubs/")
                .then()
                .spec(clubsPostResponseSuccessSpec)
                .extract()
                .as(ClubsBaseModel.class);
    }

    @Step("Execute request for check on error via create a book club with the same book title")
    public static ClubsPostResponseBookTitleErrorModel wrongBookTitle(ClubsPostRequestModel body, String accessToken) {
        return given(clubsPostRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .post("/clubs/")
                .then()
                .spec(clubsPostResponseBookTitleErrorSpec)
                .extract()
                .as(ClubsPostResponseBookTitleErrorModel.class);
    }

    @Step("Execute request for check on error via create a book club with wrong telegram link")
    public static ClubsPostResponseTgLinkErrorModel wrongTgLink(ClubsPostRequestModel body, String accessToken) {
        return given(clubsPostRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .post("/clubs/")
                .then()
                .spec(clubsPostResponseTgLinkErrorSpec)
                .extract()
                .as(ClubsPostResponseTgLinkErrorModel.class);
    }

    @Step("Execute request for check on error error via create a book club without required fields")
    public static ClubsPostResponseBookTitleOnlyErrorModel reqWithBookTitleOnly(ClubsPostRequestBookTitleOnlyModel body, String accessToken) {
        return given(clubsPostRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .post("/clubs/")
                .then()
                .spec(clubsPostResponseBookTitleOnlyErrorSpec)
                .extract()
                .as(ClubsPostResponseBookTitleOnlyErrorModel.class);
    }

    @Step("Execute request for check on error via create a book club without authorization")
    public static ClubsPostResponseNoAuthErrorModel reqWithoutAuth(ClubsPostRequestModel body) {
        return given(clubsPostRequestSpec)
                .body(body)
                .when()
                .post("/clubs/")
                .then()
                .spec(clubsPostResponseNoAuthErrorSpec)
                .extract()
                .as(ClubsPostResponseNoAuthErrorModel.class);
    }
}
