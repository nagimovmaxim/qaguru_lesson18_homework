package apiTests.clubs;

import apiClients.auth.AuthTokenPostApiClient;
import apiClients.clubs.ClubsIdDeleteApiClient;
import apiClients.clubs.ClubsIdGetApiClient;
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
import static testData.clubs.ClubsIdGetTestData.*;

public class GetClubTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: successful receive a book club with valid identifier")
    public void successfulReceiveClubWithValidId() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        ClubsBaseModel receiveClubResp = ClubsIdGetApiClient.mainReq(clubId);
        Integer actualId = receiveClubResp.id();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualId).isEqualTo(clubId);
    }

    @Test
    @Description("Positive: successful receive a book club with valid identifier and check all fields")
    public void successfulReceiveClubWithValidIdAndValidData() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        ClubsBaseModel receiveClubResp = ClubsIdGetApiClient.mainReq(clubId);
        Integer actualId = receiveClubResp.id();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualId).isEqualTo(clubId);
        assertThat(createClubResp.bookTitle()).isEqualTo(testDataBase.bookTitle);
        assertThat(createClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
        assertThat(createClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
        assertThat(createClubResp.description()).isEqualTo(DESCRIPTION);
        assertThat(createClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
    }

    @Test
    @Description("Negative: check on error via receiving a book club with wrong identifier")
    public void badReceivingClubWithWrongId() {
        Integer errorClubId = WRONG_CLUB_ID;

        ClubsBaseErrorModel receiveClubResp = ClubsIdGetApiClient.wrongClubId(errorClubId);
        String actualError = receiveClubResp.detail();

        assertThat(actualError).isEqualTo(CLUB_ID_ERROR);
    }

    @Test
    @Description("Negative: check on error via receiving a deleted book club")
    public void badReceivingDeletedClub() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        Integer deleteClubRespCode = ClubsIdDeleteApiClient.mainReq(clubId, accessToken);

        ClubsBaseErrorModel receiveClubResp = ClubsIdGetApiClient.wrongClubId(clubId);
        String actualError = receiveClubResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(GOOD_DELETION_RESP_CODE).isEqualTo(deleteClubRespCode);
        assertThat(actualError).isEqualTo(CLUB_ID_ERROR);

    }
}
