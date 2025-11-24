package com.recipes.recipes_Api.service;

import com.recipes.recipes_Api.usecase.SearchForRecipeUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

public class SearchForRecipeService {

    @Autowired
    private SearchForRecipeUseCase searchForRecipeUseCase;

    public String searchForRecipe(String ingredients, Environment environment) {
        return searchForRecipeUseCase.searchForRecipe(ingredients, environment);
    }

}
