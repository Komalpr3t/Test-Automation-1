import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.BeforeClass;
import org.junit.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class RestAssuredTests {

    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Test 1: GET all posts — verify status 200 and non-empty list
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    public void test_GetAllPosts_Returns200AndNonEmptyList() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .body("[0].id", notNullValue())
                .body("[0].title", notNullValue());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Test 2: GET single post by ID — verify correct post is returned
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    public void test_GetPostById_ReturnsCorrectPost() {
        int postId = 1;

        given()
                .pathParam("id", postId)
                .when()
                .get("/posts/{id}")
                .then()
                .statusCode(200)
                .body("id", equalTo(postId))
                .body("userId", notNullValue())
                .body("title", not(emptyOrNullString()))
                .body("body", not(emptyOrNullString()));
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Test 3: POST create a new post — verify 201 and response body
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    public void test_CreatePost_Returns201WithCreatedData() {
        String requestBody = "{"
                + "\"title\": \"My New Post\","
                + "\"body\": \"This is the post body.\","
                + "\"userId\": 1"
                + "}";

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo("My New Post"))
                .body("body", equalTo("This is the post body."))
                .body("userId", equalTo(1));
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Test 4: GET non-existent resource — verify 404 is returned
    // ─────────────────────────────────────────────────────────────────────────
    @Test
    public void test_GetNonExistentPost_Returns404() {
        given()
                .pathParam("id", 99999)
                .when()
                .get("/posts/{id}")
                .then()
                .statusCode(404);
    }
}