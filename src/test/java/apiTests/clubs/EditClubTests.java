package apiTests.clubs;

import apiTests.TestBase;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testData.TestDataBase;

public class EditClubTests extends TestBase {
    @BeforeEach
    public void prepareTestData() {
        testDataBase = new TestDataBase();
    }
    @Test
    @Description("Positive: successful edit a book club with all fileds")
    public void successfulEditClubWithAllFields() {

    }

    @Test
    @Description("Positive: successful edit a book club with one filed")
    public void successfulEditClubWithOneField() {

    }

    @Test
    @Description("Negative: check on error via editing a book club with bad Identifier")
    public void badEditionClubWithWrongId() {

    }

    @Test
    @Description("Negative: check on error via editing a book club without authorization")
    public void badEditionClubWithoutAuth() {

    }
}
