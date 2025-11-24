package com.recipes.recipes_Api.service;

import com.recipes.recipes_Api.usecase.GetRecipeInfoUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

public class GetRecipeInfoService {

    @Autowired
    private GetRecipeInfoUseCase getRecipeInfoUseCase;

    public String searchForRecipe(String ingredients, Environment environment) {
        return getRecipeInfoUseCase.getRecipeInfo(ingredients, environment);
    }

}
