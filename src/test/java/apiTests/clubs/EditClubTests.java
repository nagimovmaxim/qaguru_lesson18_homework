package apiTests.clubs;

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

import static io.qameta.allure.Allure.step;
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
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        Integer clubId = createClubResp.id();

        ClubsBaseModel editClubResp = apiClient.editClub.mainReq(clubId, new ClubsIdPatchRequestModel(
                testDataBase.bookTitleChanged, BOOK_AUTHORS_CHANGED, PUBLICATION_YEAR_CHANGED,
                DESCRIPTION_CHANGED, TELEGRAM_CHAT_LINK_CHANGED), accessToken);

        Integer editClubId = editClubResp.id();

        step("Assertions", () -> {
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
        });
    }

    @Test
    @Description("Positive: successful edit a book club with one filed")
    public void successfulEditClubWithOneField() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        Integer clubId = createClubResp.id();

        ClubsBaseModel editClubResp = apiClient.editClub.goodReqWithTitleBookOnly(clubId,
                new ClubsIdPatchRequestBookTitleOnlydModel(testDataBase.bookTitleChanged), accessToken);

        Integer editClubId = editClubResp.id();

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(createClubResp.bookTitle()).isEqualTo(testDataBase.bookTitle);
            assertThat(createClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
            assertThat(createClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
            assertThat(createClubResp.description()).isEqualTo(DESCRIPTION);
            assertThat(createClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
            assertThat(editClubResp.bookTitle()).isEqualTo(testDataBase.bookTitleChanged);
            assertThat(clubId).isEqualTo(editClubId);
        });
    }

    @Test
    @Description("Negative: check on error via editing a book club with bad Identifier")
    public void badEditionClubWithWrongId() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseErrorModel editClubResp = apiClient.editClub.wrongClubId(WRONG_CLUB_ID, new ClubsIdPatchRequestModel(
                testDataBase.bookTitleChanged, BOOK_AUTHORS_CHANGED, PUBLICATION_YEAR_CHANGED,
                DESCRIPTION_CHANGED, TELEGRAM_CHAT_LINK_CHANGED), accessToken);

        String actualError = editClubResp.detail();

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(WRONG_CLUB_ID_ERROR).isEqualTo(actualError);
        });
    }

    @Test
    @Description("Negative: check on error via editing a book club without authorization")
    public void badEditionClubWithoutAuth() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        Integer clubId = createClubResp.id();

        ClubsBaseErrorModel editClubResp = apiClient.editClub.wrongNoAuthReq(clubId, new ClubsIdPatchRequestModel(
                testDataBase.bookTitleChanged, BOOK_AUTHORS_CHANGED, PUBLICATION_YEAR_CHANGED,
                DESCRIPTION_CHANGED, TELEGRAM_CHAT_LINK_CHANGED));

        String actualError = editClubResp.detail();

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(NO_AUTH_ERROR).isEqualTo(actualError);
        });
    }
}
