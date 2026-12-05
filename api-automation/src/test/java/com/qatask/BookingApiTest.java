
package com.qatask;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BookingApiTest {

    private int bookingId;
    private boolean bookingDeleted;

    @BeforeMethod
    public void setUp() {
        bookingId = 0;
        bookingDeleted = false;
    }

    @AfterMethod
    public void cleanUpBooking() {

        if (bookingId > 0 && !bookingDeleted) {

            String token = getAuthToken();

            Response deleteResponse =
                given()
                    .baseUri(ApiConfig.BASE_URL)
                    .cookie("token", token)

                .when()
                    .delete("/booking/" + bookingId);

            deleteResponse.then().statusCode(201);

            bookingDeleted = true;
        }
    }

    // Reusable booking request body
    private String createBookingRequest() {
        return """
            {
                "firstname": "John",
                "lastname": "Smith",
                "totalprice": 150,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-12-10",
                    "checkout": "2026-12-15"
                },
                "additionalneeds": "Breakfast"
            }
            """;
    }

    // Reusable authentication method
    private String getAuthToken() {

        Response authResponse =
            given()
                .baseUri(ApiConfig.BASE_URL)
                .contentType("application/json")
                .body("""
                    {
                        "username": "admin",
                        "password": "password123"
                    }
                    """)

            .when()
                .post("/auth");

        authResponse.then().statusCode(200);

        return authResponse.jsonPath().getString("token");
    }

    // Reusable method to create a booking
    private int createBookingRecord() {

        Response response =
            given()
                .baseUri(ApiConfig.BASE_URL)
                .contentType("application/json")
                .body(createBookingRequest())

            .when()
                .post("/booking");

        response.then().statusCode(200);

        int createdBookingId =
            response.jsonPath().getInt("bookingid");

        bookingId = createdBookingId;

        return createdBookingId;
    }

    @Test
    public void getBookingIds() {

        given()
            .baseUri(ApiConfig.BASE_URL)

        .when()
            .get("/booking")

        .then()
            .statusCode(200)
            .contentType("application/json")
            .body("size()", greaterThan(0));
    }

    @Test
    public void createBooking() {

        Response response =
            given()
                .baseUri(ApiConfig.BASE_URL)
                .contentType("application/json")
                .body(createBookingRequest())

            .when()
                .post("/booking");

        response.then().statusCode(200);

        bookingId = response.jsonPath().getInt("bookingid");

        response.then()
            .contentType("application/json")
            .body("bookingid", notNullValue())
            .body("booking.firstname", equalTo("John"))
            .body("booking.lastname", equalTo("Smith"))
            .body("booking.totalprice", equalTo(150))
            .body("booking.depositpaid", equalTo(true))
            .body("booking.bookingdates.checkin", equalTo("2026-12-10"))
            .body("booking.bookingdates.checkout", equalTo("2026-12-15"))
            .body("booking.additionalneeds", equalTo("Breakfast"));
    }

    @Test
    public void createAndGetBooking() {

        int createdBookingId = createBookingRecord();

        given()
            .baseUri(ApiConfig.BASE_URL)

        .when()
            .get("/booking/" + createdBookingId)

        .then()
            .statusCode(200)
            .body("firstname", equalTo("John"))
            .body("lastname", equalTo("Smith"));
    }

    @Test
    public void updateBooking() {

        int createdBookingId = createBookingRecord();

        String token = getAuthToken();

        String updateBody = """
            {
                "firstname": "Kasun",
                "lastname": "Silva",
                "totalprice": 300,
                "depositpaid": false,
                "bookingdates": {
                    "checkin": "2026-12-12",
                    "checkout": "2026-12-18"
                },
                "additionalneeds": "Dinner"
            }
            """;

        given()
            .baseUri(ApiConfig.BASE_URL)
            .contentType("application/json")
            .cookie("token", token)
            .body(updateBody)

        .when()
            .put("/booking/" + createdBookingId)

        .then()
            .statusCode(200)
            .body("firstname", equalTo("Kasun"))
            .body("lastname", equalTo("Silva"))
            .body("totalprice", equalTo(300));
    }

    @Test
    public void partialUpdateBooking() {

        int createdBookingId = createBookingRecord();

        String token = getAuthToken();

        String patchBody = """
            {
                "firstname": "Nimal"
            }
            """;

        given()
            .baseUri(ApiConfig.BASE_URL)
            .contentType("application/json")
            .cookie("token", token)
            .body(patchBody)

        .when()
            .patch("/booking/" + createdBookingId)

        .then()
            .statusCode(200)
            .body("firstname", equalTo("Nimal"));

        given()
            .baseUri(ApiConfig.BASE_URL)

        .when()
            .get("/booking/" + createdBookingId)

        .then()
            .statusCode(200)
            .body("firstname", equalTo("Nimal"))
            .body("lastname", equalTo("Smith"))
            .body("totalprice", equalTo(150));
    }

    @Test
    public void deleteBooking() {

        int createdBookingId = createBookingRecord();

        String token = getAuthToken();

        given()
            .baseUri(ApiConfig.BASE_URL)
            .cookie("token", token)

        .when()
            .delete("/booking/" + createdBookingId)

        .then()
            .statusCode(201);

        bookingDeleted = true;

        given()
            .baseUri(ApiConfig.BASE_URL)

        .when()
            .get("/booking/" + createdBookingId)

        .then()
            .statusCode(404);
    }

    @Test
    public void invalidAuthentication() {

        int createdBookingId = createBookingRecord();

        given()
            .baseUri(ApiConfig.BASE_URL)
            .contentType("application/json")
            .cookie("token", "invalid_token_123")
            .body(createBookingRequest())

        .when()
            .put("/booking/" + createdBookingId)

        .then()
            .statusCode(403);
    }

    @Test
    public void invalidBookingId() {

        String token = getAuthToken();

        given()
            .baseUri(ApiConfig.BASE_URL)
            .contentType("application/json")
            .cookie("token", token)
            .body(createBookingRequest())

        .when()
            .put("/booking/99999999")

        .then()
            .statusCode(405);
    }
}
