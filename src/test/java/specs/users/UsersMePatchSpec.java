package specs.users;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.notNullValue;
import static specs.SpecBase.baseRequestSpec;

public class UsersMePatchSpec {
    public static RequestSpecification usersMePatchRequestSpec = baseRequestSpec;

    public static ResponseSpecification usersMePatchResponseSuccessSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/users/me/patch/responseSuccess_schema.json"))
            .expectBody("id", notNullValue())
            .expectBody("username", notNullValue())
            .expectBody("remoteAddr", notNullValue())
            .build();

    public static ResponseSpecification usersMePatchResponseEmailErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(400)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/users/me/patch/responseEmailError_schema.json"))
            .expectBody("email", notNullValue())
            .build();

    public static ResponseSpecification usersMePatchResponseTokenErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(401)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/users/me/patch/responseTokenError_schema.json"))
            .expectBody("detail", notNullValue())
            .expectBody("code", notNullValue())
            .expectBody("messages", notNullValue())
            .build();
}
