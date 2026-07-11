package specs.clubs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matchers;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.notNullValue;
import static specs.SpecBase.baseRequestSpec;

public class ClubsIdDeleteSpec {
    public static RequestSpecification clubsIdDeleteRequestSpec = baseRequestSpec;

    public static ResponseSpecification clubsIdDeleteResponseSuccessSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(204)
            .expectBody(Matchers.emptyOrNullString())
            .build();

    public static ResponseSpecification clubsIdDeleteResponseClubIdErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(404)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/clubsBaseResponseError_schema.json"))
            .expectBody("detail", notNullValue())
            .build();

    public static ResponseSpecification clubsIdDeleteResponsePermissionErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(403)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/clubsBaseResponseError_schema.json"))
            .expectBody("detail", notNullValue())
            .build();

    public static ResponseSpecification clubsIdDeleteResponseNoAuthErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(401)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/clubs/clubsBaseResponseError_schema.json"))
            .expectBody("detail", notNullValue())
            .build();
}
