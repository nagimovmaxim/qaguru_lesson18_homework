package apiTests.users;

import apiClients.auth.AuthLogoutPostApiClient;
import apiClients.auth.AuthTokenPostApiClient;
import apiClients.users.UsersMePatchApiClient;
import apiClients.users.UsersRegisterPostApiClient;
import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.logout.post.AuthLogoutPostRequestModel;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.users.UsersBaseTokenMessageModel;
import models.users.me.patch.UsersMePatchRequestModel;
import models.users.me.patch.UsersMePatchResponseEmailErrorModel;
import models.users.me.patch.UsersMePatchResponseSuccessModel;
import models.users.me.patch.UsersMePatchResponseTokenErrorModel;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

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
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        UsersMePatchRequestModel changeUserReq = new UsersMePatchRequestModel(
                testDataBase.usrChanged, FIRSTNAME_STATIC, LASTNAME_STATIC, EMAIL_STATIC);
        UsersMePatchResponseSuccessModel changeUserResp = UsersMePatchApiClient.mainReq(changeUserReq, accessToken);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(changeUserResp.id()).isGreaterThan(0);
        assertThat(changeUserResp.username()).isEqualTo(testDataBase.usrChanged);
        assertThat(changeUserResp.firstName()).isEqualTo(FIRSTNAME_STATIC);
        assertThat(changeUserResp.lastName()).isEqualTo(LASTNAME_STATIC);
        assertThat(changeUserResp.email()).isEqualTo(EMAIL_STATIC);
        assertThat(changeUserResp.remoteAddr()).matches(IP_REGEXP);
    }

    @Test
    @Description("Negative: check error on edition process with bad email")
    public void badEmailEditionTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        UsersMePatchRequestModel changeUserReq = new UsersMePatchRequestModel(
                testDataBase.usrChanged, FIRSTNAME_STATIC, LASTNAME_STATIC, BAD_EMAIL_STATIC);
        UsersMePatchResponseEmailErrorModel changeUserResp = UsersMePatchApiClient.wrongEmail(changeUserReq, accessToken);
        String actualError = changeUserResp.email().get(0);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualError).isEqualTo(BAD_EMAIL_ERROR);
    }

    @Test
    @Description("Negative: check error on edition process with token which was logouted")
    public void badLogoutTokenEditionTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);
        String refreshToken = AuthTokenPostApiClient.receiveRefreshToken(loginReq);

        AuthLogoutPostRequestModel logoutReq = new AuthLogoutPostRequestModel(refreshToken);
        AuthLogoutPostApiClient.mainReq(logoutReq);

        UsersMePatchRequestModel changeUserReq = new UsersMePatchRequestModel(
                testDataBase.usrChanged, FIRSTNAME_STATIC, LASTNAME_STATIC, EMAIL_STATIC);
        UsersMePatchResponseTokenErrorModel changeUserResp = UsersMePatchApiClient.wrongToken(changeUserReq, accessToken);
        String actualErrorDetail = changeUserResp.detail();
        String actualErrorCode = changeUserResp.code();
        String actualErrorTokenClass = "not init";
        String actualErrorTokenType = "not init";
        String actualErrorMessage = "not init";
        for (UsersBaseTokenMessageModel tokenMessage : changeUserResp.messages()) {
            actualErrorTokenClass = tokenMessage.tokenClass();
            actualErrorTokenType = tokenMessage.tokenType();
            actualErrorMessage = tokenMessage.message();
        }

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualErrorDetail).isEqualTo(BAD_TOKEN_ERROR_DETAIL_MESSAGE);
        assertThat(actualErrorCode).isEqualTo(BAD_TOKEN_ERROR_CODE_MESSAGE);
        assertThat(actualErrorTokenClass).isEqualTo(BAD_TOKEN_ERROR_TOKENCLASS_MESSAGE);
        assertThat(actualErrorTokenType).isEqualTo(BAD_TOKEN_ERROR_TOKENTYPE_MESSAGE);
        assertThat(actualErrorMessage).isEqualTo(BAD_TOKEN_ERROR_MESSAGE);
    }

}
