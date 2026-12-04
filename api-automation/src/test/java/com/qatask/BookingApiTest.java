
package com.qatask;

import org.testng.annotations.Test;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BookingApiTest {

    @Test
    public void getBookingIds() {

        given()
            .baseUri("https://restful-booker.herokuapp.com")

        .when()
            .get("/booking")

        .then()
            .statusCode(200)
            .contentType("application/json");
    }

    @Test
    public void createBooking() {

        String requestBody = """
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

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")
            .body(requestBody)

        .when()
            .post("/booking")

        .then()
            .statusCode(200)
            .body("bookingid", org.hamcrest.Matchers.notNullValue())
            .body("booking.firstname", org.hamcrest.Matchers.equalTo("John"))
            .body("booking.lastname", org.hamcrest.Matchers.equalTo("Smith"));
    }

    @Test
    public void createAndGetBooking() {

        String requestBody = """
            {
                "firstname": "David",
                "lastname": "Perera",
                "totalprice": 200,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-12-10",
                    "checkout": "2026-12-15"
                },
                "additionalneeds": "Lunch"
            }
            """;

        Response response =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(requestBody)

            .when()
                .post("/booking");

        response.then().statusCode(200);

        int bookingId = response.jsonPath().getInt("bookingid");

        given()
            .baseUri("https://restful-booker.herokuapp.com")

        .when()
            .get("/booking/" + bookingId)

        .then()
            .statusCode(200)
            .body("firstname", org.hamcrest.Matchers.equalTo("David"))
            .body("lastname", org.hamcrest.Matchers.equalTo("Perera"));
    }

    @Test
    public void updateBooking() {

        String createBody = """
            {
                "firstname": "David",
                "lastname": "Perera",
                "totalprice": 200,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-12-10",
                    "checkout": "2026-12-15"
                },
                "additionalneeds": "Lunch"
            }
            """;

        Response createResponse =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(createBody)

            .when()
                .post("/booking");

        createResponse.then().statusCode(200);

        int bookingId = createResponse.jsonPath().getInt("bookingid");

        Response authResponse =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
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

        String token = authResponse.jsonPath().getString("token");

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
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")
            .cookie("token", token)
            .body(updateBody)

        .when()
            .put("/booking/" + bookingId)

        .then()
            .statusCode(200)
            .body("firstname", org.hamcrest.Matchers.equalTo("Kasun"))
            .body("lastname", org.hamcrest.Matchers.equalTo("Silva"))
            .body("totalprice", org.hamcrest.Matchers.equalTo(300));
    }


    @Test
    public void partialUpdateBooking() {

        String createBody = """
            {
                "firstname": "Kasun",
                "lastname": "Silva",
                "totalprice": 300,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-12-10",
                    "checkout": "2026-12-15"
                },
                "additionalneeds": "Dinner"
            }
            """;

        Response createResponse =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(createBody)

            .when()
                .post("/booking");

        createResponse.then().statusCode(200);

        int bookingId = createResponse.jsonPath().getInt("bookingid");

        Response authResponse =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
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

        String token = authResponse.jsonPath().getString("token");

        String patchBody = """
            {
                "firstname": "Nimal"
            }
            """;

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")
            .cookie("token", token)
            .body(patchBody)

        .when()
            .patch("/booking/" + bookingId)

        .then()
            .statusCode(200)
            .body("firstname", org.hamcrest.Matchers.equalTo("Nimal"));

        given()
            .baseUri("https://restful-booker.herokuapp.com")

        .when()
            .get("/booking/" + bookingId)

        .then()
            .statusCode(200)
            .body("firstname", org.hamcrest.Matchers.equalTo("Nimal"))
            .body("lastname", org.hamcrest.Matchers.equalTo("Silva"))
            .body("totalprice", org.hamcrest.Matchers.equalTo(300));
    }


    @Test
    public void deleteBooking() {

        String createBody = """
            {
                "firstname": "Delete",
                "lastname": "Test",
                "totalprice": 100,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-12-10",
                    "checkout": "2026-12-15"
                },
                "additionalneeds": "Breakfast"
            }
            """;

        Response createResponse =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(createBody)

            .when()
                .post("/booking");

        createResponse.then().statusCode(200);

        int bookingId = createResponse.jsonPath().getInt("bookingid");

        Response authResponse =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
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

        String token = authResponse.jsonPath().getString("token");

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .cookie("token", token)

        .when()
            .delete("/booking/" + bookingId)

        .then()
            .statusCode(201);

        given()
            .baseUri("https://restful-booker.herokuapp.com")

        .when()
            .get("/booking/" + bookingId)

        .then()
            .statusCode(404);
    }


    @Test
    public void invalidAuthentication() {

        String createBody = """
            {
                "firstname": "Test",
                "lastname": "User",
                "totalprice": 100,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-12-10",
                    "checkout": "2026-12-15"
                },
                "additionalneeds": "Breakfast"
            }
            """;

        Response response =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(createBody)

            .when()
                .post("/booking");

        response.then().statusCode(200);

        int bookingId = response.jsonPath().getInt("bookingid");

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")
            .cookie("token", "invalid_token_123")
            .body(createBody)

        .when()
            .put("/booking/" + bookingId)

        .then()
            .statusCode(403);
    }


    @Test
    public void invalidBookingId() {

        Response authResponse =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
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

        String token = authResponse.jsonPath().getString("token");

        String updateBody = """
            {
                "firstname": "Test",
                "lastname": "User",
                "totalprice": 100,
                "depositpaid": true,
                "bookingdates": {
                    "checkin": "2026-12-10",
                    "checkout": "2026-12-15"
                },
                "additionalneeds": "Breakfast"
            }
            """;

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")
            .cookie("token", token)
            .body(updateBody)

        .when()
            .put("/booking/99999999")

        .then()
            .statusCode(405);
    }


}
