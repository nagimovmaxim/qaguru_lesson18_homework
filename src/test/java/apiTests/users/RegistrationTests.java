package apiTests.users;

import apiTests.TestBase;
import jdk.jfr.Description;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponsePwdErrorModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import models.users.register.post.UsersRegisterPostResponseUnameErrorModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;
import static testData.TestDataBase.IP_REGEXP;
import static testData.users.UsersRegisterPostTestData.*;

public class RegistrationTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: check successful registration process")
    public void successfulRegistrationTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        step("Assertions", () -> {
            assertThat(registrationResp.id()).isGreaterThan(0);
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(registrationResp.firstName()).isEqualTo("");
            assertThat(registrationResp.lastName()).isEqualTo("");
            assertThat(registrationResp.email()).isEqualTo("");
            assertThat(registrationResp.remoteAddr()).matches(IP_REGEXP);
        });
    }

    @Test
    @Description("Positive: check successful registration with valid username surrounded by symbols SPACE")
    public void successfulRegistrationWithUnameSurroundedBySymbolsSpaceTest() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usrSurroundedBySpaces, testDataBase.pwd));

        step("Assertions", () -> {
            assertThat(registrationResp.id()).isGreaterThan(0);
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(registrationResp.firstName()).isEqualTo("");
            assertThat(registrationResp.lastName()).isEqualTo("");
            assertThat(registrationResp.email()).isEqualTo("");
            assertThat(registrationResp.remoteAddr()).matches(IP_REGEXP);
        });
    }

    @Test
    @Description("Negative: check registration error on existed user")
    public void wrongRegistrationWithExistingUnameTest() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);

        UsersRegisterPostResponseSuccessModel firstRegistrationResp = apiClient.regUser.mainReq(registrationReq);

        UsersRegisterPostResponseUnameErrorModel secondRegistrationResp = apiClient.regUser.wrongUname(registrationReq);

        String actualError = secondRegistrationResp.username().get(0);

        step("Assertions", () -> {
            assertThat(firstRegistrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(actualError).isEqualTo(EXIST_UNAME_ERROR);
        });
    }

    @Test
    @Description("Negative: check registration error with blank password")
    public void wrongRegistrationWithBlankPasswordTest() {
        UsersRegisterPostResponsePwdErrorModel registrationResp
                = apiClient.regUser.wrongPwd(new UsersRegisterPostRequestModel(testDataBase.usr, ""));

        String actualError = registrationResp.password().get(0);

        step("Assertions", () -> {
            assertThat(actualError).isEqualTo(BLANK_FIELD_ERROR);
        });
    }

    @Test
    @Description("Negative: check registration error with long password")
    public void wrongRegistrationWithLongPasswordTest() {
        UsersRegisterPostResponsePwdErrorModel registrationResp
                = apiClient.regUser.wrongPwd(new UsersRegisterPostRequestModel(testDataBase.usr, LONG_PWD));

        String actualError = registrationResp.password().get(0);

        step("Assertions", () -> {
            assertThat(actualError).isEqualTo(LONG_PWD_ERROR);
        });
    }

    @Test
    @Description("Negative: check registration error with blank username")
    public void wrongRegistrationWithBlankUnameTest() {
        UsersRegisterPostResponseUnameErrorModel registrationResp
                = apiClient.regUser.wrongUname(new UsersRegisterPostRequestModel("", testDataBase.pwd));

        String actualError = registrationResp.username().get(0);

        step("Assertions", () -> {
            assertThat(actualError).isEqualTo(BLANK_FIELD_ERROR);
        });
    }

    @Test
    @Description("Negative: check registration error with long username")
    public void wrongRegistrationWithLongUnameTest() {
        UsersRegisterPostResponseUnameErrorModel registrationResp
                = apiClient.regUser.wrongUname(new UsersRegisterPostRequestModel(LONG_UNAME, testDataBase.pwd));

        String actualError = registrationResp.username().get(0);

        step("Assertions", () -> {
            assertThat(actualError).isEqualTo(LONG_UNAME_ERROR);
        });
    }

    @Test
    @Description("Negative: check registration error with invalid username symbols")
    public void wrongRegistrationWithBadUnameSymbolsTest() {
        UsersRegisterPostResponseUnameErrorModel registrationResp
                = apiClient.regUser.wrongUname(new UsersRegisterPostRequestModel(BAD_UNAME_SYMBOLS, testDataBase.pwd));

        String actualError = registrationResp.username().get(0);

        step("Assertions", () -> {
            assertThat(actualError).isEqualTo(BAD_UNAME_ERROR);
        });
    }

    @Test
    @Description("Negative: check registration error with invalid username symbols SPACE")
    public void wrongRegistrationWithBadUnameSymbolsSpaceTest() {
        UsersRegisterPostResponseUnameErrorModel registrationResp
                = apiClient.regUser.wrongUname(new UsersRegisterPostRequestModel(BAD_UNAME_SYMBOLS_SPACE, testDataBase.pwd));

        String actualError = registrationResp.username().get(0);

        step("Assertions", () -> {
            assertThat(actualError).isEqualTo(BAD_UNAME_ERROR);
        });
    }
}
