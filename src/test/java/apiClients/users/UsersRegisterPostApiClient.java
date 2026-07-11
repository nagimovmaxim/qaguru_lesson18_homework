package apiClients.users;

import io.qameta.allure.Step;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponsePwdErrorModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import models.users.register.post.UsersRegisterPostResponseUnameErrorModel;

import static io.restassured.RestAssured.given;
import static specs.users.UsersRegisterPostSpec.*;

public class UsersRegisterPostApiClient {
    @Step("Execute successful registration request")
    public static UsersRegisterPostResponseSuccessModel mainReq(UsersRegisterPostRequestModel body) {
        return given(usersRegisterPostRequestSpec)
                .body(body)
                .when()
                .post("/users/register/")
                .then()
                .spec(usersRegisterPostResponseSuccessSpec)
                .extract()
                .as(UsersRegisterPostResponseSuccessModel.class);
    }

    @Step("Execute registration request with wrong username")
    public static UsersRegisterPostResponseUnameErrorModel wrongUname(UsersRegisterPostRequestModel body) {
        return given(usersRegisterPostRequestSpec)
                .body(body)
                .when()
                .post("/users/register/")
                .then()
                .spec(usersRegisterPostResponseUserErrorSpec)
                .extract()
                .as(UsersRegisterPostResponseUnameErrorModel.class);
    }

    @Step("Execute registration request with wrong password")
    public static UsersRegisterPostResponsePwdErrorModel wrongPwd(UsersRegisterPostRequestModel body) {
        return given(usersRegisterPostRequestSpec)
                .body(body)
                .when()
                .post("/users/register/")
                .then()
                .spec(usersRegisterPostResponsePwdErrorSpec)
                .extract()
                .as(UsersRegisterPostResponsePwdErrorModel.class);
    }
}
