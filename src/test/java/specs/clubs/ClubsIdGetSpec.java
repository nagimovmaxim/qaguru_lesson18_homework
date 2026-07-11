package specs.clubs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static specs.SpecBase.baseRequestSpec;

public class ClubsIdGetSpec {
    public static RequestSpecification clubsIdGetRequestSpec = baseRequestSpec;

    public static ResponseSpecification clubsIdGetResponseSuccessSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/id/get/responseSuccess_schema.json"))
            .expectBody("id", greaterThan(0))
            .expectBody("bookTitle", notNullValue())
            .expectBody("bookAuthors", notNullValue())
            .expectBody("publicationYear", greaterThanOrEqualTo(0))
            .expectBody("description", notNullValue())
            .expectBody("telegramChatLink", notNullValue())
            .expectBody("owner", greaterThan(0))
            .expectBody("members", notNullValue())
            .expectBody("reviews", notNullValue())
            .expectBody("created", notNullValue())
            .build();

    public static ResponseSpecification clubsIdGetResponseClubIdErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(404)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/clubsBaseResponseError_schema.json"))
            .expectBody("detail", notNullValue())
            .build();
}
