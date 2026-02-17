package com.test.petstore.utils;

import com.test.petstore.models.Category;
import com.test.petstore.models.Pet;
import com.test.petstore.models.Tag;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class TestData {

    public static long generatePetId() {
        return System.currentTimeMillis()
                + ThreadLocalRandom.current().nextInt(100, 999);
    }

    public static Pet createPet(long id, String name, String status) {
        Pet pet = new Pet();
        pet.id = id;
        pet.name = name;
        pet.status = status;
        pet.category = new Category(1, "dogs");
        pet.photoUrls = List.of("https://example.com/photo.jpg");
        pet.tags = List.of(new Tag(1, "friendly"));
        return pet;
    }
}
