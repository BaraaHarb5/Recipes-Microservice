package com.recipes.recipes_Api.controller;

import com.recipes.recipes_Api.service.ExcludeIngredientsService;
import com.recipes.recipes_Api.service.GetRecipeInfoService;
import com.recipes.recipes_Api.service.SearchForRecipeService;
import com.recipes.recipes_Api.model.requests.ExcludeIngredientsRequest;
import com.recipes.recipes_Api.validation.ValidationUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(value = "/api/recipes")
public class RecipesController {

    @Autowired
    private SearchForRecipeService searchForRecipe;
    @Autowired
    private GetRecipeInfoService getRecipeInfo;
    @Autowired
    private ExcludeIngredientsService excludeIngredientsService;

    @Autowired
    Environment environment;

    @GetMapping(produces = {"application/hal+json"}, value = "/search")
    @ResponseStatus(HttpStatus.OK)
    @CrossOrigin
    @Cacheable
    public String getRecipesByIngredients(@RequestParam Map<String, Object> ingredients) {
        System.out.println("Start the getRecipesByIngredients End Point ");
        String ingredientsList = (String) ingredients.get("query");
        ValidationUtil.isValid(ingredientsList);
        if (ValidationUtil.isValid(ingredientsList)) {
            return searchForRecipe.searchForRecipe(ingredientsList, environment);
        } else {
          throw new RuntimeException(HttpStatus.BAD_REQUEST+": Wrong input by the user");
        }
    }


    @GetMapping(value = "/{id}")
    @CrossOrigin
    @Cacheable(value = "recipes", key = "#id")
    public String getRecipeInfo(@PathVariable String id) {
        System.out.println("Start the getRecipeInfo End Point ");
        return getRecipeInfo.searchForRecipe(id, environment);
    }

    @CrossOrigin
    @Cacheable(value = "recipes", key = "#id")
    @PostMapping(value = "/{id}/exclude")
    public String excludeIngredients(@PathVariable String id, @RequestBody ExcludeIngredientsRequest request) {
        System.out.println("Start the excludeIngredients End Point ");
        return excludeIngredientsService.excludeIngredients(id, request, environment);
    }
}
