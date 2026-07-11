package apiTests.clubs;

import apiClients.auth.AuthTokenPostApiClient;
import apiClients.clubs.ClubsIdPatchApiClient;
import apiClients.clubs.ClubsPostApiClient;
import apiClients.users.UsersRegisterPostApiClient;
import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.clubs.ClubsBaseErrorModel;
import models.clubs.ClubsBaseModel;
import models.clubs.id.patch.ClubsIdPatchRequestBookTitleOnlydModel;
import models.clubs.id.patch.ClubsIdPatchRequestModel;
import models.clubs.post.ClubsPostRequestModel;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

import static org.assertj.core.api.Assertions.assertThat;
import static testData.clubs.ClubsIdPatchTestData.*;

public class EditClubTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: successful edit a book club with all fileds")
    public void successfulEditClubWithAllFields() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        ClubsIdPatchRequestModel editClubReq = new ClubsIdPatchRequestModel(
                testDataBase.bookTitleChanged, BOOK_AUTHORS_CHANGED, PUBLICATION_YEAR_CHANGED,
                DESCRIPTION_CHANGED, TELEGRAM_CHAT_LINK_CHANGED);
        ClubsBaseModel editClubResp = ClubsIdPatchApiClient.mainReq(clubId, editClubReq, accessToken);
        Integer editClubId = editClubResp.id();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(createClubResp.bookTitle()).isEqualTo(testDataBase.bookTitle);
        assertThat(createClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
        assertThat(createClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
        assertThat(createClubResp.description()).isEqualTo(DESCRIPTION);
        assertThat(createClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
        assertThat(editClubResp.bookTitle()).isEqualTo(testDataBase.bookTitleChanged);
        assertThat(editClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS_CHANGED);
        assertThat(editClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR_CHANGED);
        assertThat(editClubResp.description()).isEqualTo(DESCRIPTION_CHANGED);
        assertThat(editClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK_CHANGED);
        assertThat(clubId).isEqualTo(editClubId);
    }

    @Test
    @Description("Positive: successful edit a book club with one filed")
    public void successfulEditClubWithOneField() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        ClubsIdPatchRequestBookTitleOnlydModel editClubReq = new ClubsIdPatchRequestBookTitleOnlydModel(testDataBase.bookTitleChanged);
        ClubsBaseModel editClubResp = ClubsIdPatchApiClient.goodReqWithTitleBookOnly(clubId, editClubReq, accessToken);
        Integer editClubId = editClubResp.id();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(createClubResp.bookTitle()).isEqualTo(testDataBase.bookTitle);
        assertThat(createClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
        assertThat(createClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
        assertThat(createClubResp.description()).isEqualTo(DESCRIPTION);
        assertThat(createClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
        assertThat(editClubResp.bookTitle()).isEqualTo(testDataBase.bookTitleChanged);
        assertThat(clubId).isEqualTo(editClubId);
    }

    @Test
    @Description("Negative: check on error via editing a book club with bad Identifier")
    public void badEditionClubWithWrongId() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsIdPatchRequestModel editClubReq = new ClubsIdPatchRequestModel(
                testDataBase.bookTitleChanged, BOOK_AUTHORS_CHANGED, PUBLICATION_YEAR_CHANGED,
                DESCRIPTION_CHANGED, TELEGRAM_CHAT_LINK_CHANGED);
        ClubsBaseErrorModel editClubResp = ClubsIdPatchApiClient.wrongClubId(WRONG_CLUB_ID, editClubReq, accessToken);
        String actualError = editClubResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(WRONG_CLUB_ID_ERROR).isEqualTo(actualError);
    }

    @Test
    @Description("Negative: check on error via editing a book club without authorization")
    public void badEditionClubWithoutAuth() {
        UsersRegisterPostRequestModel registrationReq = new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd);
        UsersRegisterPostResponseSuccessModel registrationResp = UsersRegisterPostApiClient.mainReq(registrationReq);

        AuthTokenPostRequestModel loginReq = new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd);
        String accessToken = AuthTokenPostApiClient.receiveAccessToken(loginReq);

        ClubsPostRequestModel createClubReq = new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK);
        ClubsBaseModel createClubResp = ClubsPostApiClient.mainReq(createClubReq, accessToken);
        Integer clubId = createClubResp.id();

        ClubsIdPatchRequestModel editClubReq = new ClubsIdPatchRequestModel(
                testDataBase.bookTitleChanged, BOOK_AUTHORS_CHANGED, PUBLICATION_YEAR_CHANGED,
                DESCRIPTION_CHANGED, TELEGRAM_CHAT_LINK_CHANGED);
        ClubsBaseErrorModel editClubResp = ClubsIdPatchApiClient.wrongNoAuthReq(clubId, editClubReq);
        String actualError = editClubResp.detail();

        assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
        assertThat(NO_AUTH_ERROR).isEqualTo(actualError);
    }
}
