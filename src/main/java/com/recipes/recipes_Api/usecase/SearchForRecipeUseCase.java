package com.recipes.recipes_Api.usecase;

import com.recipes.recipes_Api.communication.RestCommunication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

public class SearchForRecipeUseCase {
    @Autowired
    private RestCommunication restCommunication;

    public String searchForRecipe(String ingredients, Environment environment) {
        String uri = environment.getProperty("config.base.url") + "recipes/findByIngredients?ingredients=" + ingredients + "&number=" + environment.getProperty("config.numberOfRecords") + "&limitLicense=true&ranking=1&ignorePantry=false" + "&apiKey=" + environment.getProperty("config.apiKey");
        ;
        return restCommunication.sendRequest(uri);
    }


}
