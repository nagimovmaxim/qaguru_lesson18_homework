package apiClients.auth;

import io.qameta.allure.Step;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.auth.token.post.AuthTokenPostResponseSuccessModel;
import models.auth.token.post.AuthTokenPostResponseWrongCredModel;

import static io.restassured.RestAssured.given;
import static specs.auth.AuthTokenPostSpec.*;

public class AuthTokenPostApiClient {
    @Step("Execute successful request for receive authorization token")
    public static AuthTokenPostResponseSuccessModel mainReq(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseSuccessSpec)
                .extract()
                .as(AuthTokenPostResponseSuccessModel.class);
    }

    @Step("Execute successful request for receive authorization token and return refreshToken")
    public static String receiveRefreshToken(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseSuccessSpec)
                .extract()
                .path("refresh");
    }

    @Step("Execute successful request for receive authorization token and return accessToken")
    public static String receiveAccessToken(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseSuccessSpec)
                .extract()
                .path("access");
    }

    @Step("Execute request for receive authorization token with wrong credentials")
    public static AuthTokenPostResponseWrongCredModel wrongCreds(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseWrongCredSpec)
                .extract()
                .as(AuthTokenPostResponseWrongCredModel.class);
    }
}
