package com.recipes.recipes_Api.usecase;

import com.recipes.recipes_Api.communication.RestCommunication;
import com.recipes.recipes_Api.model.Ingredient;
import com.recipes.recipes_Api.model.Nutrient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import tools.jackson.databind.ObjectMapper;

public class GetingredientCaloriesUseCase {
    @Autowired
    private RestCommunication restCommunication;

    public double getingredientCalories(int id, double amount, Environment environment) {
        String uri = environment.getProperty("config.base.url") + "/food/ingredients/" + id + "/information?amount=" + amount + "&apiKey=" + environment.getProperty("config.apiKey");
        ;
        String response = restCommunication.sendRequest(uri);

        ObjectMapper mapper = new ObjectMapper();
        Ingredient ingredient = mapper.readValue(response, Ingredient.class);
        for (Nutrient nutrient : ingredient.getNutrition().getNutrients()) {
            if (nutrient.getName().equalsIgnoreCase("Calories")) {
                return nutrient.getAmount();
            }
        }
        return 0;
    }


}
