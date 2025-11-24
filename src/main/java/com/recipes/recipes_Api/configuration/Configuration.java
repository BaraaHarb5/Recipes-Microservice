package com.recipes.recipes_Api.configuration;

import com.recipes.recipes_Api.communication.RestCommunication;
import com.recipes.recipes_Api.service.ExcludeIngredientsService;
import com.recipes.recipes_Api.service.GetRecipeInfoService;
import com.recipes.recipes_Api.service.SearchForRecipeService;
import com.recipes.recipes_Api.usecase.GetRecipeInfoUseCase;
import com.recipes.recipes_Api.usecase.GetingredientCaloriesUseCase;
import com.recipes.recipes_Api.usecase.SearchForRecipeUseCase;
import org.springframework.context.annotation.Bean;

@org.springframework.context.annotation.Configuration
public class Configuration {


    @Bean
    public SearchForRecipeService SearchForRecipe() {
        return new SearchForRecipeService();
    }

    @Bean
    public GetRecipeInfoService GetRecipeInfo() {
        return new GetRecipeInfoService();
    }

    @Bean
    public ExcludeIngredientsService ExcludeIngredientsService() {
        return new ExcludeIngredientsService();
    }


    @Bean
    public GetingredientCaloriesUseCase getingredientCaloriesUseCase() {
        return new GetingredientCaloriesUseCase();
    }

    @Bean
    public GetRecipeInfoUseCase getRecipeInfoUseCase() {
        return new GetRecipeInfoUseCase();
    }

    @Bean
    public SearchForRecipeUseCase searchForRecipeUseCase() {
        return new SearchForRecipeUseCase();
    }

    @Bean
    public RestCommunication restCommunication() {
        return new RestCommunication();
    }

}
