package apiTests.clubs;

import apiClients.auth.AuthTokenPostApiClient;
import apiClients.clubs.ClubsIdGetApiClient;
import apiClients.clubs.ClubsPostApiClient;
import apiClients.users.UsersRegisterPostApiClient;
import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.clubs.post.ClubsPostRequestModel;
import models.clubs.ClubsBaseModel;
import models.clubs.post.ClubsPostResponseSuccessModel;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;
import testData.clubs.ClubsIdGetTestData;

import static org.assertj.core.api.Assertions.assertThat;
import static testData.clubs.ClubsPostTestData.*;

public class GetClubTests extends TestBase {
    ClubsIdGetTestData clubsIdGetTestData;

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
        clubsIdGetTestData = new ClubsIdGetTestData();
    }

    @Test
    @Description("Positive: successful receive a book club with valid identifier")
    public void successfulReceiveClubWithValidId() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                clubsIdGetTestData.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsPostResponseSuccessModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        ClubsBaseModel receiveClubResp = ClubsIdGetApiClient.mainReq(clubId);
        Integer actualId = receiveClubResp.id();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(createClubResp.bookTitle()).isEqualTo(clubsIdGetTestData.bookTitle);
        assertThat(actualId).isEqualTo(clubId);
        assertThat(createClubResp.bookTitle()).isEqualTo(clubsIdGetTestData.bookTitle);
        assertThat(createClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
        assertThat(createClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
        assertThat(createClubResp.description()).isEqualTo(DESCRIPTION);
        assertThat(createClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
    }

    @Test
    @Description("Positive: successful receive a book club with valid identifier and check all fields")
    public void successfulReceiveClubWithValidIdAndValidData() {

    }

    @Test
    @Description("Negative: check on error via receiving a book club with wrong identifier")
    public void badReceivingClubWithWrongId() {

    }

    @Test
    @Description("Negative: check on error via receiving a book club without authorization")
    public void badReceivingClubWithoutAuth() {

    }
}
