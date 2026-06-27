package specs.users;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.filter.log.LogDetail.ALL;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.notNullValue;
import static specs.SpecBase.baseRequestSpec;

public class UsersRegisterPostSpec {
    public static RequestSpecification usersRegisterPostRequestSpec = baseRequestSpec;

    public static ResponseSpecification usersRegisterPostResponseSuccessSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(201)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/users/register/post/responseSuccess_schema.json"))
            .expectBody("id", notNullValue())
            .expectBody("username", notNullValue())
            .expectBody("remoteAddr", notNullValue())
            .build();

    public static ResponseSpecification usersRegisterPostResponseUserErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(400)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/users/register/post/responseUnameError_schema.json"))
            .expectBody("username", notNullValue())
            .build();

    public static ResponseSpecification usersRegisterPostResponsePwdErrorSpec = new ResponseSpecBuilder()
            .log(ALL)
            .expectStatusCode(400)
            .expectBody(matchesJsonSchemaInClasspath(
                    "schemas/users/register/post/responsePwdError_schema.json"))
            .expectBody("password", notNullValue())
            .build();
}
