package com.recipes.recipes_Api;


import com.recipes.recipes_Api.model.Recipe;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

class RecipeTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void testSerialization() throws Exception {
        Recipe recipe = new Recipe();
        recipe.setId(123);
        recipe.setTitle("Mango Ice Cream");

        String json = mapper.writeValueAsString(recipe);
        Assertions.assertTrue(json.contains("\"id\":123"));
        Assertions.assertTrue(json.contains("\"title\":\"Mango Ice Cream\""));
    }

    @Test
    void testDeserialization() throws Exception {
        String json = "{\"id\":123,\"title\":\"Mango Ice Cream\"}";

        Recipe recipe = mapper.readValue(json, Recipe.class);

        Assertions.assertEquals(123, recipe.getId());
        Assertions.assertEquals("Mango Ice Cream", recipe.getTitle());
    }
}

