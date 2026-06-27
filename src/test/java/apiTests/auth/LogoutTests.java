package apiTests.auth;

import apiClients.auth.AuthLogoutPostApiClient;
import apiClients.auth.AuthTokenPostApiClient;
import apiClients.users.UsersRegisterPostApiClient;
import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.logout.post.AuthLogoutPostRequestModel;
import models.auth.logout.post.AuthLogoutPostResponseErrorModel;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

import static org.assertj.core.api.Assertions.assertThat;
import static testData.auth.AuthLogoutPostTestData.*;

public class LogoutTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: check successful logout process")
    public void successfulLogoutTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String refreshToken = AuthTokenPostApiClient.receiveRefreshToken(loginReq);

        AuthLogoutPostRequestModel logoutReq = new AuthLogoutPostRequestModel(refreshToken);
        AuthLogoutPostApiClient.mainReq(logoutReq);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
    }

    @Test
    @Description("Positive: check successful logout process with good token surrounded by spaces")
    public void goodTokenSurroundedBySpacesLogoutTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String refreshToken = AuthTokenPostApiClient.receiveRefreshToken(loginReq);

        AuthLogoutPostRequestModel logoutReq = new AuthLogoutPostRequestModel(" " + refreshToken + " ");
        AuthLogoutPostApiClient.mainReq(logoutReq);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
    }

    @Test
    @Description("Negative: check error on logout process with wrong token")
    public void wrongTokenLogoutTest() {
        AuthLogoutPostRequestModel logoutReq = new AuthLogoutPostRequestModel(BAD_REFRESH_TOKEN);
        AuthLogoutPostResponseErrorModel logoutResp = AuthLogoutPostApiClient.wrongToken(logoutReq);

        String actualDetailError = logoutResp.detail();
        String actualCodeError = logoutResp.code();

        assertThat(actualDetailError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_DETAIL);
        assertThat(actualCodeError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_CODE);
    }

    @Test
    @Description("Negative: check error on logout process with previous token after relogging")
    public void wrongPreviousTokenLogoutTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel firstLoginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String firstRefreshToken = AuthTokenPostApiClient.receiveRefreshToken(firstLoginReq);

        AuthTokenPostRequestModel secondLoginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String secondRefreshToken = AuthTokenPostApiClient.receiveRefreshToken(secondLoginReq);

        AuthLogoutPostRequestModel logoutResp = new AuthLogoutPostRequestModel(firstRefreshToken);
        AuthLogoutPostResponseErrorModel response = AuthLogoutPostApiClient.wrongToken(logoutResp);

        String actualDetailError = response.detail();
        String actualCodeError = response.code();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(firstRefreshToken).isNotEqualTo(secondRefreshToken);
        assertThat(actualDetailError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_DETAIL);
        assertThat(actualCodeError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_CODE);
    }

    @Test
    @Description("Negative: check error on logout process with access token")
    public void errorAccessTokenLogoutTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        AuthLogoutPostRequestModel logoutReq = new AuthLogoutPostRequestModel(accessToken);
        AuthLogoutPostResponseErrorModel logoutResp = AuthLogoutPostApiClient.wrongToken(logoutReq);

        String actualDetailError = logoutResp.detail();
        String actualCodeError = logoutResp.code();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualDetailError).isEqualTo(BAD_TYPE_ACCESS_TOKEN_ERROR_DETAIL);
        assertThat(actualCodeError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_CODE);
    }
}
