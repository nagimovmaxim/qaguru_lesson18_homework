package apiTests.clubs;

import apiClients.auth.AuthTokenPostApiClient;
import apiClients.clubs.ClubsIdDeleteApiClient;
import apiClients.clubs.ClubsPostApiClient;
import apiClients.users.UsersRegisterPostApiClient;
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
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        Integer deleteClubRespCode = ClubsIdDeleteApiClient.mainReq(clubId, accessToken);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(GOOD_RESP_CODE).isEqualTo(deleteClubRespCode);
    }

    @Test
    @Description("Negative: check on error via deleting a book club wich was deleted before")
    public void badDeletionClubWhichWasDeletedBefore() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        Integer deleteClubRespCode = ClubsIdDeleteApiClient.mainReq(clubId, accessToken);

        ClubsBaseErrorModel secondDeleteClubResp = ClubsIdDeleteApiClient.wrongClubId(clubId, accessToken);
        String actualError = secondDeleteClubResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(GOOD_RESP_CODE).isEqualTo(deleteClubRespCode);
        assertThat(CLUB_ID_ERROR).isEqualTo(actualError);
    }

    @Test
    @Description("Negative: check on error via delete book club of another user")
    public void badDeletionClubOfAnotherUser() {
        UsersRegisterPostRequestModel firstRegistrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel firstRegistrationResp = UsersRegisterPostApiClient.mainReq(firstRegistrationReq);

        UsersRegisterPostRequestModel secondRegistrationReq = new UsersRegisterPostRequestModel(testDataBase.usrChanged, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel secondRegistrationResp = UsersRegisterPostApiClient.mainReq(secondRegistrationReq);

        AuthTokenPostRequestModel firstLoginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String firstAccessToken = AuthTokenPostApiClient.receiveAccessToken(firstLoginReq);

        AuthTokenPostRequestModel secondLoginReq = new AuthTokenPostRequestModel(testDataBase.usrChanged, testDataBase.pwd);
        String secondAccessToken = AuthTokenPostApiClient.receiveAccessToken(secondLoginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, firstAccessToken);
        Integer clubId = createClubResp.id();

        ClubsBaseErrorModel secondDeleteClubResp = ClubsIdDeleteApiClient.permissionError(clubId, secondAccessToken);
        String actualError = secondDeleteClubResp.detail();

        assertThat(firstRegistrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(secondRegistrationResp.username()).isEqualTo(testDataBase.usrChanged);
        assertThat(PERMISSION_ERROR).isEqualTo(actualError);
    }

    @Test
    @Description("Negative: check on error via deleting a book club without authorization")
    public void badDeletionClubWithoutAuth() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        ClubsBaseErrorModel deleteClubResp = ClubsIdDeleteApiClient.reqWithoutAuth(clubId);
        String actualError = deleteClubResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(AUTH_ERROR).isEqualTo(actualError);
    }
}
