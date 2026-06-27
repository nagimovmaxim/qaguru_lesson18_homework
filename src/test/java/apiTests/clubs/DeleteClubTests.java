package apiTests.clubs;

import apiTests.TestBase;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

public class DeleteClubTests extends TestBase {
    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }
    @Test
    @Description("Positive: successful deletion a book club with good identifier")
    public void successfulDeletionClub() {

    }

    @Test
    @Description("Negative: check on error via deleting a book club wich was deleted before")
    public void badDeletionClubWhichWasDeletedBefore() {

    }

    @Test
    @Description("Negative: check on error via getting a deleted book club")
    public void badGettingDeletedClub() {

    }

    @Test
    @Description("Negative: check on error via deleting a book club without authorization")
    public void badDeletionClubWithoutAuth() {

    }
}
