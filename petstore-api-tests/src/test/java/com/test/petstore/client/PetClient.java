package com.test.petstore.client;

import com.test.petstore.config.TestConfig;
import com.test.petstore.models.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetClient {

    public Response createPet(Pet pet) {
        return given()
                .baseUri(TestConfig.BASE_URL)
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .post("/pet");
    }

    public Response getPetById(Object petId) {
        return given()
                .baseUri(TestConfig.BASE_URL)
                .when()
                .get("/pet/" + petId);
    }

    public Response updatePet(Pet pet) {
        return given()
                .baseUri(TestConfig.BASE_URL)
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .put("/pet");
    }

    public Response deletePet(Object petId) {
        return given()
                .baseUri(TestConfig.BASE_URL)
                .when()
                .delete("/pet/" + petId);
    }
}
