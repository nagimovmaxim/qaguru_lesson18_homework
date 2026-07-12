package apiTests.clubs;

import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.clubs.ClubsBaseErrorModel;
import models.clubs.ClubsBaseModel;
import models.clubs.post.ClubsPostRequestModel;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;
import static testData.clubs.ClubsIdDeleteTestData.*;

public class DeleteClubTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: successful deletion a book club with good identifier")
    public void successfulDeletionClub() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        Integer clubId = createClubResp.id();

        Integer deleteClubRespCode = apiClient.delClub.mainReq(clubId, accessToken);

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(GOOD_RESP_CODE).isEqualTo(deleteClubRespCode);
        });
    }

    @Test
    @Description("Negative: check on error via deleting a book club wich was deleted before")
    public void badDeletionClubWhichWasDeletedBefore() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        Integer clubId = createClubResp.id();

        Integer deleteClubRespCode = apiClient.delClub.mainReq(clubId, accessToken);

        ClubsBaseErrorModel secondDeleteClubResp = apiClient.delClub.wrongClubId(clubId, accessToken);

        String actualError = secondDeleteClubResp.detail();

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(GOOD_RESP_CODE).isEqualTo(deleteClubRespCode);
            assertThat(CLUB_ID_ERROR).isEqualTo(actualError);
        });
    }

    @Test
    @Description("Negative: check on error via delete book club of another user")
    public void badDeletionClubOfAnotherUser() {
        UsersRegisterPostResponseSuccessModel firstRegistrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        UsersRegisterPostResponseSuccessModel secondRegistrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usrChanged, testDataBase.pwd));

        String firstAccessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String secondAccessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usrChanged, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), firstAccessToken);

        Integer clubId = createClubResp.id();

        ClubsBaseErrorModel secondDeleteClubResp = apiClient.delClub.permissionError(clubId, secondAccessToken);

        String actualError = secondDeleteClubResp.detail();

        step("Assertions", () -> {
            assertThat(firstRegistrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(secondRegistrationResp.username()).isEqualTo(testDataBase.usrChanged);
            assertThat(PERMISSION_ERROR).isEqualTo(actualError);
        });
    }

    @Test
    @Description("Negative: check on error via deleting a book club without authorization")
    public void badDeletionClubWithoutAuth() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        Integer clubId = createClubResp.id();

        ClubsBaseErrorModel deleteClubResp = apiClient.delClub.reqWithoutAuth(clubId);

        String actualError = deleteClubResp.detail();

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(AUTH_ERROR).isEqualTo(actualError);
        });
    }
}
