package apiClients.clubs;

import io.qameta.allure.Step;
import models.clubs.ClubsBaseErrorModel;

import static io.restassured.RestAssured.given;
import static specs.clubs.ClubsIdDeleteSpec.*;

public class ClubsIdDeleteApiClient {
    @Step("Execute successful request for deleting a book club with valid identifier")
    public static Integer mainReq(Integer clubId, String accessToken) {
        return given(clubsIdDeleteRequestSpec)
                .auth().oauth2(accessToken)
                .when()
                .delete("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdDeleteResponseSuccessSpec)
                .extract()
                .statusCode();
    }

    @Step("Execute request for check on error via delete a book club with wrong club identifier")
    public static ClubsBaseErrorModel wrongClubId(Integer clubId, String accessToken) {
        return given(clubsIdDeleteRequestSpec)
                .auth().oauth2(accessToken)
                .when()
                .delete("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdDeleteResponseClubIdErrorSpec)
                .extract()
                .as(ClubsBaseErrorModel.class);
    }

    @Step("Execute request for check on error via delete a book club with of another user")
    public static ClubsBaseErrorModel permissionError(Integer clubId, String accessToken) {
        return given(clubsIdDeleteRequestSpec)
                .auth().oauth2(accessToken)
                .when()
                .delete("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdDeleteResponsePermissionErrorSpec)
                .extract()
                .as(ClubsBaseErrorModel.class);
    }

    @Step("Execute request for check on error via delete a book club without authorization")
    public static ClubsBaseErrorModel reqWithoutAuth(Integer clubId) {
        return given(clubsIdDeleteRequestSpec)
                .when()
                .delete("/clubs/" + clubId + "/")
                .then()
                .spec(clubsIdDeleteResponseNoAuthErrorSpec)
                .extract()
                .as(ClubsBaseErrorModel.class);
    }
}
