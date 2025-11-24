package com.recipes.recipes_Api.service;

import com.recipes.recipes_Api.model.requests.ExcludeIngredientsRequest;
import com.recipes.recipes_Api.usecase.GetRecipeInfoUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

public class ExcludeIngredientsService {
    @Autowired
    private GetRecipeInfoUseCase getRecipeInfoUseCase;

    public String excludeIngredients(String id, ExcludeIngredientsRequest request, Environment environment) {
        return getRecipeInfoUseCase.getRecipeInfoWithExcludedIngredients(id, request, environment);
    }

}
