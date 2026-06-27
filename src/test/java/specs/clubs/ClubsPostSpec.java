package specs.clubs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static specs.SpecBase.baseRequestSpec;

public class ClubsPostSpec {
    public static RequestSpecification clubsPostRequestSpec = baseRequestSpec;
    public static ResponseSpecification clubsPostResponseSuccessSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(201)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/post/responseSuccess_schema.json"))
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

    public static ResponseSpecification clubsPostResponseBookTitleErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(400)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/post/responseBookTitleError_schema.json"))
            .expectBody("bookTitle", notNullValue())
            .build();

    public static ResponseSpecification clubsPostResponseTgLinkErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(400)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/post/responseTgLinkError_schema.json"))
            .expectBody("telegramChatLink", notNullValue())
            .build();

    public static ResponseSpecification clubsPostResponseBookTitleOnlyErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(400)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/post/responseBookTitleOnlyError_schema.json"))
            .expectBody("bookAuthors", notNullValue())
            .expectBody("publicationYear", notNullValue())
            .expectBody("description", notNullValue())
            .expectBody("telegramChatLink", notNullValue())
            .build();

    public static ResponseSpecification clubsPostResponseNoAuthErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(401)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/post/responseNoAuthError_schema.json"))
            .expectBody("detail", notNullValue())
            .build();
}
