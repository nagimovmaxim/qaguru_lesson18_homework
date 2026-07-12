package apiTests.clubs;

import apiTests.TestBase;
import jdk.jfr.Description;
import models.auth.token.post.AuthTokenPostRequestModel;
import models.clubs.ClubsBaseModel;
import models.clubs.post.*;
import models.users.register.post.UsersRegisterPostRequestModel;
import models.users.register.post.UsersRegisterPostResponseSuccessModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;
import static testData.clubs.ClubsPostTestData.*;

public class CreateClubTests extends TestBase {

    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }

    @Test
    @Description("Positive: successful create a book club with valid data")
    public void successfulCreateClubWithValidData() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel createClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(createClubResp.bookTitle()).isEqualTo(testDataBase.bookTitle);
            assertThat(createClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
            assertThat(createClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
            assertThat(createClubResp.description()).isEqualTo(DESCRIPTION);
            assertThat(createClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
        });
    }

    @Test
    @Description("Negative: check on error via create a book club with the same book title")
    public void badCreationClubWithSameBookTitle() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsBaseModel firstCreateClubResp = apiClient.addClub.mainReq(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        ClubsPostResponseBookTitleErrorModel secondCreateClubResp = apiClient.addClub.wrongBookTitle(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK), accessToken);

        String actualError = secondCreateClubResp.bookTitle().get(0);

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(firstCreateClubResp.bookTitle()).isEqualTo(testDataBase.bookTitle);
            assertThat(firstCreateClubResp.bookAuthors()).isEqualTo(BOOK_AUTHORS);
            assertThat(firstCreateClubResp.publicationYear()).isEqualTo(PUBLICATION_YEAR);
            assertThat(firstCreateClubResp.description()).isEqualTo(DESCRIPTION);
            assertThat(firstCreateClubResp.telegramChatLink()).matches(TELEGRAM_CHAT_LINK);
            assertThat(actualError).isEqualTo(SAME_BOOK_TITLE_ERROR);
        });
    }


    @Test
    @Description("Negative: check on error via create a book club with wrong telegram link")
    public void badCreationClubWithWrongTgLink() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsPostResponseTgLinkErrorModel createClubResp = apiClient.addClub.wrongTgLink(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, BAD_TELEGRAM_CHAT_LINK), accessToken);

        String actualError = createClubResp.telegramChatLink().get(0);

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(actualError).isEqualTo(BAD_TELEGRAM_CHAT_LINK_ERROR);
        });
    }

    @Test
    @Description("Negative: check on error via create a book club without required fields")
    public void badCreationClubWithoutRequiredFields() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        String accessToken
                = apiClient.login.receiveAccessToken(new AuthTokenPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsPostResponseBookTitleOnlyErrorModel createClubResp
                = apiClient.addClub.reqWithBookTitleOnly(new ClubsPostRequestBookTitleOnlyModel(testDataBase.bookTitle), accessToken);

        String actualErrorBookAuthors = createClubResp.bookAuthors().get(0);
        String actualErrorPublicationYear = createClubResp.publicationYear().get(0);
        String actualErrorDescription = createClubResp.description().get(0);
        String actualErrorTelegramChatLink = createClubResp.telegramChatLink().get(0);

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(actualErrorBookAuthors).isEqualTo(NEED_FIELD_ERROR);
            assertThat(actualErrorPublicationYear).isEqualTo(NEED_FIELD_ERROR);
            assertThat(actualErrorDescription).isEqualTo(NEED_FIELD_ERROR);
            assertThat(actualErrorTelegramChatLink).isEqualTo(NEED_FIELD_ERROR);
        });
    }

    @Test
    @Description("Negative: check on error via create a book club without authorization")
    public void badCreationClubWithoutAuth() {
        UsersRegisterPostResponseSuccessModel registrationResp
                = apiClient.regUser.mainReq(new UsersRegisterPostRequestModel(testDataBase.usr, testDataBase.pwd));

        ClubsPostResponseNoAuthErrorModel createClubResp = apiClient.addClub.reqWithoutAuth(new ClubsPostRequestModel(
                testDataBase.bookTitle, BOOK_AUTHORS, PUBLICATION_YEAR, DESCRIPTION, TELEGRAM_CHAT_LINK));

        String actualError = createClubResp.detail();

        step("Assertions", () -> {
            assertThat(registrationResp.username()).isEqualTo(testDataBase.usr);
            assertThat(actualError).isEqualTo(NO_AUTH_ERROR);
        });
    }
}
