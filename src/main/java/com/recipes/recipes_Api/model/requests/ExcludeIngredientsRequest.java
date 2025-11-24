package com.recipes.recipes_Api.model.requests;
import java.util.ArrayList;
import java.util.List;

public class ExcludeIngredientsRequest {

    private ArrayList<String> excludedIngredients;

    public ArrayList<String> getExcludedIngredients() {
        return excludedIngredients;
    }

    public void setExcludedIngredients(ArrayList<String> excludedIngredients) {
        this.excludedIngredients = excludedIngredients;
    }
}

