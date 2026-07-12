package apiTests;

import apiClients.ApiClient;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import testData.TestDataBase;

public class TestBase {
    public TestDataBase testDataBase;
    protected static final ApiClient apiClient = new ApiClient();

    @BeforeAll
    public static void setUp() {
        RestAssured.baseURI = "https://book-club.qa.guru";
    }
}
