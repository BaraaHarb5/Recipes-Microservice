package com.recipes.recipes_Api.model;

import java.util.List;

public class Nutrition {
    private List<Nutrient> nutrients;
    private List<Property> properties;
    private List<Flavonoid> flavonoids;
    private CaloricBreakdown caloricBreakdown;
    private WeightPerServing weightPerServing;

    public List<Nutrient> getNutrients() {
        return nutrients;
    }

    public void setNutrients(List<Nutrient> nutrients) {
        this.nutrients = nutrients;
    }

    public List<Property> getProperties() {
        return properties;
    }

    public void setProperties(List<Property> properties) {
        this.properties = properties;
    }

    public List<Flavonoid> getFlavonoids() {
        return flavonoids;
    }

    public void setFlavonoids(List<Flavonoid> flavonoids) {
        this.flavonoids = flavonoids;
    }

    public CaloricBreakdown getCaloricBreakdown() {
        return caloricBreakdown;
    }

    public void setCaloricBreakdown(CaloricBreakdown caloricBreakdown) {
        this.caloricBreakdown = caloricBreakdown;
    }

    public WeightPerServing getWeightPerServing() {
        return weightPerServing;
    }

    public void setWeightPerServing(WeightPerServing weightPerServing) {
        this.weightPerServing = weightPerServing;
    }
}
