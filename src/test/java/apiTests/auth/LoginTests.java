package apiTests.auth;

import apiClients.auth.AuthTokenPostApiClient;
import apiClients.users.UsersMePatchApiClient;
import apiClients.users.UsersRegisterPostApiClient;
import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.auth.token.post.AuthTokenPostResponseSuccessModel;
import models.auth.token.post.AuthTokenPostResponseWrongCredModel;
import models.users.me.patch.UsersMePatchRequestModel;
import models.users.me.patch.UsersMePatchResponseSuccessModel;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

import static org.assertj.core.api.Assertions.assertThat;
import static testData.TestDataBase.IP_REGEXP;
import static testData.TestDataBase.TOKEN_PREFIX;
import static testData.auth.AuthTokenPostTestData.*;
import static testData.users.UsersMePatchTestData.*;

public class LoginTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: check successful login")
    public void successfulLoginTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        AuthTokenPostResponseSuccessModel loginResponse = AuthTokenPostApiClient.mainReq(loginReq);

        String actualAccess = loginResponse.access();
        String actualRefresh = loginResponse.refresh();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualAccess).startsWith(TOKEN_PREFIX);
        assertThat(actualRefresh).startsWith(TOKEN_PREFIX);
        assertThat(actualAccess).isNotEqualTo(actualRefresh);
    }

    @Test
    @Description("Negative: check error on login with wrong password")
    public void wrongPwdLoginTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, BAD_PWD);
        AuthTokenPostResponseWrongCredModel loginResp = AuthTokenPostApiClient.wrongCreds(loginReq);

        String actualDetailError = loginResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualDetailError).isEqualTo(BAD_CREDS_ERROR);
    }

    @Test
    @Description("Negative: check error on login with wrong username")
    public void wrongUnameLoginTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(BAD_UNAME, testDataBase.pwd);
        AuthTokenPostResponseWrongCredModel loginResp = AuthTokenPostApiClient.wrongCreds(loginReq);

        String actualDetailError = loginResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualDetailError).isEqualTo(BAD_CREDS_ERROR);
    }

    @Test
    @Description("Negative: check error on login with previous username after changing")
    public void wrongPreviousUnameLoginTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel firstLoginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(firstLoginReq);

        UsersMePatchRequestModel changeUserReq = new UsersMePatchRequestModel(
                testDataBase.usrChanged, FIRSTNAME_STATIC, LASTNAME_STATIC, EMAIL_STATIC);
        UsersMePatchResponseSuccessModel changeUserResp = UsersMePatchApiClient.mainReq(changeUserReq, accessToken);

        AuthTokenPostRequestModel secondLoginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        AuthTokenPostResponseWrongCredModel secondLoginResp = AuthTokenPostApiClient.wrongCreds(secondLoginReq);

        String actualDetailError = secondLoginResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(changeUserResp.id()).isGreaterThan(0);
        assertThat(changeUserResp.username()).isEqualTo(testDataBase.usrChanged);
        assertThat(changeUserResp.firstName()).isEqualTo(FIRSTNAME_STATIC);
        assertThat(changeUserResp.lastName()).isEqualTo(LASTNAME_STATIC);
        assertThat(changeUserResp.email()).isEqualTo(EMAIL_STATIC);
        assertThat(changeUserResp.remoteAddr()).matches(IP_REGEXP);
        assertThat(actualDetailError).isEqualTo(BAD_CREDS_ERROR);
    }
}
