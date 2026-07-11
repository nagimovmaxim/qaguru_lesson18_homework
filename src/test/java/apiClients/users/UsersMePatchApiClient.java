package apiClients.users;

import io.qameta.allure.Step;
import models.users.me.patch.UsersMePatchRequestModel;
import models.users.me.patch.UsersMePatchResponseEmailErrorModel;
import models.users.me.patch.UsersMePatchResponseSuccessModel;
import models.users.me.patch.UsersMePatchResponseTokenErrorModel;

import static io.restassured.RestAssured.given;
import static specs.users.UsersMePatchSpec.*;

public class UsersMePatchApiClient {
    @Step("Execute successful request for editing user data")
    public static UsersMePatchResponseSuccessModel mainReq(UsersMePatchRequestModel body, String accessToken) {
        return given(usersMePatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/users/me/")
                .then()
                .spec(usersMePatchResponseSuccessSpec)
                .extract()
                .as(UsersMePatchResponseSuccessModel.class);
    }

    @Step("Execute request for editing user data with wrong email")
    public static UsersMePatchResponseEmailErrorModel wrongEmail(UsersMePatchRequestModel body, String accessToken) {
        return given(usersMePatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/users/me/")
                .then()
                .spec(usersMePatchResponseEmailErrorSpec)
                .extract()
                .as(UsersMePatchResponseEmailErrorModel.class);
    }

    @Step("Execute request for editing user data with wrong token")
    public static UsersMePatchResponseTokenErrorModel wrongToken(UsersMePatchRequestModel body, String accessToken) {
        return given(usersMePatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/users/me/")
                .then()
                .spec(usersMePatchResponseTokenErrorSpec)
                .extract()
                .as(UsersMePatchResponseTokenErrorModel.class);
    }
}
