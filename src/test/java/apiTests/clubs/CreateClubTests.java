package apiTests.clubs;

import apiClients.auth.AuthTokenPostApiClient;
import apiClients.clubs.ClubsPostApiClient;
import apiClients.users.UsersRegisterPostApiClient;
import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.clubs.post.*;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;
import testData.clubs.ClubsPostTestData;

import static org.assertj.core.api.Assertions.assertThat;
import static testData.clubs.ClubsPostTestData.*;

public class CreateClubTests extends TestBase {
    ClubsPostTestData clubsPostTestData;

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
        clubsPostTestData = new ClubsPostTestData();
    }

    @Test
    @Description("Positive: successful create a book club with valid data")
    public void successfulCreateClubWithValidData() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                clubsPostTestData.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsPostResponseSuccessModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(createClubResp.bookTitle()).isEqualTo(clubsPostTestData.bookTitle);
        assertThat(createClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
        assertThat(createClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
        assertThat(createClubResp.description()).isEqualTo(DESCRIPTION);
        assertThat(createClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
    }

    @Test
    @Description("Negative: check on error via create a book club with the same book title")
    public void badCreationClubWithSameBookTitle() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel firstCreateClubReq = new ClubsPostRequestModel(
                clubsPostTestData.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsPostResponseSuccessModel firstCreateClubResp = ClubsPostApiClient.mainReq(firstCreateClubReq, accessToken);

        ClubsPostRequestModel secondCreateClubReq = new ClubsPostRequestModel(
                clubsPostTestData.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsPostResponseBookTitleErrorModel secondCreateClubResp = ClubsPostApiClient.wrongBookTitle(secondCreateClubReq, accessToken);
        String actualError = secondCreateClubResp.bookTitle().get(0);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(firstCreateClubResp.bookTitle()).isEqualTo(clubsPostTestData.bookTitle);
        assertThat(firstCreateClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
        assertThat(firstCreateClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
        assertThat(firstCreateClubResp.description()).isEqualTo(DESCRIPTION);
        assertThat(firstCreateClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
        assertThat(actualError).isEqualTo(SAME_BOOK_TITLE_ERROR);
    }


    @Test
    @Description("Negative: check on error via create a book club with wrong telegram link")
    public void badCreationClubWithWrongTgLink() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                clubsPostTestData.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, BAD_TELEGRAM_CHAT_LINK);
        ClubsPostResponseTgLinkErrorModel createClubResp = ClubsPostApiClient.wrongTgLink(createClubReq, accessToken);
        String actualError = createClubResp.telegramChatLink().get(0);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualError).isEqualTo(BAD_TELEGRAM_CHAT_LINK_ERROR);
    }

    @Test
    @Description("Negative: check on error via create a book club without required fields")
    public void badCreationClubWithoutRequiredFields() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestBookTitleOnlyModel createClubReq = new ClubsPostRequestBookTitleOnlyModel(clubsPostTestData.bookTitle);
        ClubsPostResponseBookTitleOnlyErrorModel createClubResp = ClubsPostApiClient.reqWithBookTitleOnly(createClubReq, accessToken);
        String actualErrorBookAuthors = createClubResp.bookAuthors().get(0);
        String actualErrorPublicationYear = createClubResp.publicationYear().get(0);
        String actualErrorDescription = createClubResp.description().get(0);
        String actualErrorTelegramChatLink = createClubResp.telegramChatLink().get(0);

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualErrorBookAuthors).isEqualTo(NEED_FIELD_ERROR);
        assertThat(actualErrorPublicationYear).isEqualTo(NEED_FIELD_ERROR);
        assertThat(actualErrorDescription).isEqualTo(NEED_FIELD_ERROR);
        assertThat(actualErrorTelegramChatLink).isEqualTo(NEED_FIELD_ERROR);
    }

    @Test
    @Description("Negative: check on error via create a book club without authorization")
    public void badCreationClubWithoutAuth() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                clubsPostTestData.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsPostResponseNoAuthErrorModel createClubResp = ClubsPostApiClient.reqWithoutAuth(createClubReq);
        String actualError = createClubResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(actualError).isEqualTo(NO_AUTH_ERROR);
    }
}
