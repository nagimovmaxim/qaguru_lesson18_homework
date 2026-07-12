package apiTests.auth;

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

import static io.qameta.allure.Allure.step;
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
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String refreshToken
                = apiClient.login.receiveRefreshToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        apiClient.logout.mainReq(new AuthLogoutPostRequestModel(refreshToken));

        step("Assertions", () -> {
        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        });
    }

    @Test
    @Description("Positive: check successful logout process with good token surrounded by spaces")
    public void goodTokenSurroundedBySpacesLogoutTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String refreshToken
                = apiClient.login.receiveRefreshToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        apiClient.logout.mainReq(new AuthLogoutPostRequestModel(" " + refreshToken + " "));

            step("Assertions", () -> {
        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            });
    }

    @Test
    @Description("Negative: check error on logout process with wrong token")
    public void wrongTokenLogoutTest() {
        AuthLogoutPostResponseErrorModel logoutResp
                = apiClient.logout.wrongToken(new AuthLogoutPostRequestModel(BAD_REFRESH_TOKEN));

        String actualDetailError = logoutResp.detail();
        String actualCodeError = logoutResp.code();

                step("Assertions", () -> {
        assertThat(actualDetailError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_DETAIL);
        assertThat(actualCodeError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_CODE);
                });
    }

    @Test
    @Description("Negative: check error on logout process with previous token after relogging")
    public void wrongPreviousTokenLogoutTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String firstRefreshToken
                = apiClient.login.receiveRefreshToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String secondRefreshToken
                = apiClient.login.receiveRefreshToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        AuthLogoutPostResponseErrorModel response
                = apiClient.logout.wrongToken(new AuthLogoutPostRequestModel(firstRefreshToken));

        String actualDetailError = response.detail();
        String actualCodeError = response.code();

                    step("Assertions", () -> {
        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(firstRefreshToken).isNotEqualTo(secondRefreshToken);
        assertThat(actualDetailError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_DETAIL);
        assertThat(actualCodeError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_CODE);
                    });
    }

    @Test
    @Description("Negative: check error on logout process with access token")
    public void errorAccessTokenLogoutTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        AuthLogoutPostResponseErrorModel logoutResp
                = apiClient.logout.wrongToken(new AuthLogoutPostRequestModel(accessToken));

        String actualDetailError = logoutResp.detail();
        String actualCodeError = logoutResp.code();

                        step("Assertions", () -> {
        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualDetailError).isEqualTo(BAD_TYPE_ACCESS_TOKEN_ERROR_DETAIL);
        assertThat(actualCodeError).isEqualTo(BAD_REFRESH_TOKEN_ERROR_CODE);
                        });
    }
}
