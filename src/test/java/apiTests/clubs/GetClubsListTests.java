package apiTests.clubs;

import apiClients.clubs.ClubsGetApiClient;
import apiTests.TestBase;
import jdk.jfr.Description;
import models.clubs.ClubsBaseModel;
import models.clubs.get.ClubsGetResponseSuccessModel;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class GetClubsListTests extends TestBase {

    @Test
    @Description("Positive: check that clubs list receive with good structure and resp code ")
    public void successfulGetClubsWithValidStructure() {
        ClubsGetResponseSuccessModel getClubsResp = ClubsGetApiClient.mainReq();

        assertThat(getClubsResp).isNotNull();
        assertThat(getClubsResp.count()).isGreaterThanOrEqualTo(0);
        assertThat(getClubsResp.results()).isNotNull();
    }

    @Test
    @Description("Positive: check that club list elem count equal to result size")
    public void successfulCheckClubsCountMatchesResultsSize() {
        ClubsGetResponseSuccessModel getClubsResp = ClubsGetApiClient.mainReq();

        assertThat(getClubsResp.results()).hasSize(getClubsResp.count());
    }

    @Test
    @Description("Positive: check that all received clubs have required structure")
    public void successfulCheckEachClubRequiredFields() {
        ClubsGetResponseSuccessModel getClubsResp = ClubsGetApiClient.mainReq();

        for (ClubsBaseModel club : getClubsResp.results()) {
            assertThat(club.id()).isNotNull().isPositive();
            assertThat(club.bookTitle()).isNotNull();
            assertThat(club.bookAuthors()).isNotNull();
            assertThat(club.publicationYear()).isNotNull();
            assertThat(club.description()).isNotNull();
            assertThat(club.telegramChatLink()).isNotNull();
            assertThat(club.owner()).isNotNull().isPositive();
            assertThat(club.members()).isNotNull();
            assertThat(club.reviews()).isNotNull();
            assertThat(club.created()).isNotNull();
        }
    }

    @Test
    @Description("Positive: check that response has count field and array of book clubs")
    public void getClubsPaginationFieldsPresent() {
        ClubsGetResponseSuccessModel getClubsResp = ClubsGetApiClient.mainReq();

        assertThat(getClubsResp.count()).isNotNull();
        assertThat(getClubsResp.results()).isNotNull();
    }
}
