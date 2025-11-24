package com.recipes.recipes_Api.usecase;

import com.recipes.recipes_Api.communication.RestCommunication;
import com.recipes.recipes_Api.model.ExtendedIngredient;
import com.recipes.recipes_Api.model.Recipe;
import com.recipes.recipes_Api.model.requests.ExcludeIngredientsRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public class GetRecipeInfoUseCase {
    @Autowired
    private RestCommunication restCommunication;
    @Autowired
    private GetingredientCaloriesUseCase getingredientCaloriesUseCase;

    private ObjectMapper mapper = new ObjectMapper();

    public String getRecipeInfo(String id, Environment environment) {
        double totalCalories = 0;
        String uri = environment.getProperty("config.base.url") + "recipes/" + id + "/information?includeNutrition=" + environment.getProperty("config.includeNutrition") + "&apiKey=" + environment.getProperty("config.apiKey");
        ;
        String response = restCommunication.sendRequest(uri);
        Recipe recipe = mapper.readValue(response, Recipe.class);
        for (ExtendedIngredient extendedIngredient : recipe.getExtendedIngredients()) {
            totalCalories += getingredientCaloriesUseCase.getingredientCalories(extendedIngredient.getId(), extendedIngredient.getAmount(), environment);
        }
        System.out.println("*********************" + totalCalories + "********************************");
        recipe.setTotalCalories(totalCalories);

        String finalResponse = mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(recipe);
        return finalResponse;
    }

    public String getRecipeInfoWithExcludedIngredients(String id, ExcludeIngredientsRequest request, Environment environment) {
        double totalCalories = 0;
        String uri = environment.getProperty("config.base.url") + "recipes/" + id + "/information?includeNutrition=" + environment.getProperty("config.includeNutrition") + "&apiKey=" + environment.getProperty("config.apiKey");
        String response = restCommunication.sendRequest(uri);
        Recipe recipe = mapper.readValue(response, Recipe.class);
        ArrayList<String> excludedIngredients = request.getExcludedIngredients();
         totalCalories = recipe.getExtendedIngredients().stream()
                .filter(ing -> !excludedIngredients.contains(ing.getName()))
                .mapToDouble(ing -> getingredientCaloriesUseCase.getingredientCalories(
                        ing.getId(),
                        ing.getAmount(),
                        environment
                ))
                .sum();
        recipe.setTotalCalories(totalCalories);
        System.out.println("****" + totalCalories);
        String finalResponse = mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(recipe);
        return finalResponse;
    }


}
