package specs.auth;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.notNullValue;
import static specs.SpecBase.baseRequestSpec;

public class AuthTokenPostSpec {
    public static RequestSpecification authTokenPostRequestSpec = baseRequestSpec;

    public static ResponseSpecification authTokenPostResponseSuccessSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(200)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/auth/token/post/responseSuccess_schema.json"))
            .expectBody("access", notNullValue())
            .expectBody("refresh", notNullValue())
            .build();

    public static ResponseSpecification authTokenPostResponseWrongCredSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(401)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/auth/token/post/responseWrongCred_schema.json"))
            .expectBody("detail", notNullValue())
            .build();
}
