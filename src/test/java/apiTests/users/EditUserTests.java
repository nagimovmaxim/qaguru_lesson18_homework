package apiTests.users;

import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.logout.post.AuthLogoutPostRequestModel;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.users.me.patch.UsersMePatchRequestModel;
import models.users.me.patch.UsersMePatchResponseEmailErrorModel;
import models.users.me.patch.UsersMePatchResponseSuccessModel;
import models.users.me.patch.UsersMePatchResponseTokenErrorModel;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;
import static testData.TestDataBase.IP_REGEXP;
import static testData.users.UsersMePatchTestData.*;

public class EditUserTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: check successful uname edition process")
    public void successfulUnameEditionTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        UsersMePatchResponseSuccessModel changeUserResp = apiClient.editUser.mainReq(new UsersMePatchRequestModel(
                testDataBase.usrChanged, FIRSTNAME_STATIC, LASTNAME_STATIC, EMAIL_STATIC), accessToken);

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(changeUserResp.id()).isGreaterThan(0);
            assertThat(changeUserResp.username()).isEqualTo(testDataBase.usrChanged);
            assertThat(changeUserResp.firstName()).isEqualTo(FIRSTNAME_STATIC);
            assertThat(changeUserResp.lastName()).isEqualTo(LASTNAME_STATIC);
            assertThat(changeUserResp.email()).isEqualTo(EMAIL_STATIC);
            assertThat(changeUserResp.remoteAddr()).matches(IP_REGEXP);
        });
    }

    @Test
    @Description("Negative: check error on edition process with bad email")
    public void badEmailEditionTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        UsersMePatchResponseEmailErrorModel changeUserResp = apiClient.editUser.wrongEmail(new UsersMePatchRequestModel(
                testDataBase.usrChanged, FIRSTNAME_STATIC, LASTNAME_STATIC, BAD_EMAIL_STATIC), accessToken);

        String actualError = changeUserResp.email().get(0);

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(actualError).isEqualTo(BAD_EMAIL_ERROR);
        });

    }

    @Test
    @Description("Negative: check error on edition process with token which was logouted")
    public void badLogoutTokenEditionTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);

        String accessToken = apiClient.login.receiveAccessToken(loginReq);

        String refreshToken = apiClient.login.receiveRefreshToken(loginReq);

        apiClient.logout.mainReq(new AuthLogoutPostRequestModel(refreshToken));

        UsersMePatchResponseTokenErrorModel changeUserResp = apiClient.editUser.wrongToken(new UsersMePatchRequestModel(
                testDataBase.usrChanged, FIRSTNAME_STATIC, LASTNAME_STATIC, EMAIL_STATIC), accessToken);

        String actualErrorDetail = changeUserResp.detail();
        String actualErrorCode = changeUserResp.code();
        String actualErrorTokenClass = changeUserResp.messages().get(0).tokenClass();
        String actualErrorTokenType = changeUserResp.messages().get(0).tokenType();
        String actualErrorMessage = changeUserResp.messages().get(0).message();

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(actualErrorDetail).isEqualTo(BAD_TOKEN_ERROR_DETAIL_MESSAGE);
            assertThat(actualErrorCode).isEqualTo(BAD_TOKEN_ERROR_CODE_MESSAGE);
            assertThat(actualErrorTokenClass).isEqualTo(BAD_TOKEN_ERROR_TOKENCLASS_MESSAGE);
            assertThat(actualErrorTokenType).isEqualTo(BAD_TOKEN_ERROR_TOKENTYPE_MESSAGE);
            assertThat(actualErrorMessage).isEqualTo(BAD_TOKEN_ERROR_MESSAGE);
        });
    }

}
