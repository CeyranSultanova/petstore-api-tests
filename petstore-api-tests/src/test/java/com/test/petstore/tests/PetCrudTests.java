package com.test.petstore.tests;

import com.test.petstore.client.PetClient;
import com.test.petstore.models.Pet;
import com.test.petstore.utils.TestData;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PetCrudTests {

    static PetClient petClient;
    static long petId;

    @BeforeAll
    static void setup() {
        petClient = new PetClient();
        petId = TestData.generatePetId();
    }

    @Test
    @Order(1)
    void createPet_positive() {
        Pet pet = TestData.createPet(petId, "JuniorPet", "available");

        Response response = petClient.createPet(pet);

        assertEquals(200, response.statusCode());
        assertEquals("JuniorPet", response.jsonPath().getString("name"));
    }

    @Test
    @Order(2)
    void getPet_positive() {
        Response response = petClient.getPetById(petId);

        assertEquals(200, response.statusCode());
        assertEquals(petId, response.jsonPath().getLong("id"));
    }

    @Test
    @Order(3)
    void updatePet_positive() {
        Pet updatedPet = TestData.createPet(petId, "UpdatedPet", "sold");

        Response response = petClient.updatePet(updatedPet);

        assertEquals(200, response.statusCode());
        assertEquals("UpdatedPet", response.jsonPath().getString("name"));
        assertEquals("sold", response.jsonPath().getString("status"));
    }

    @Test
    @Order(4)
    void deletePet_positive() {
        Response response = petClient.deletePet(petId);

        assertTrue(response.statusCode() == 200 || response.statusCode() == 404);
    }

    // ---------- NEGATIVE TESTS ----------

    @Test
    void getPet_negative_notFound() {
        Response response = petClient.getPetById(999999999);

        assertEquals(404, response.statusCode());
    }

    @Test
    void getPet_negative_invalidId() {
        Response response = petClient.getPetById("abc");

        assertEquals(400, response.statusCode());
    }
}
