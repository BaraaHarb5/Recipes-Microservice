package com.recipes.recipes_Api.model;

import java.util.List;

public class InstructionStep {
    private int number;
    private String step;
    private List<StepIngredient> ingredients;
    private List<StepEquipment> equipment;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getStep() {
        return step;
    }

    public void setStep(String step) {
        this.step = step;
    }

    public List<StepIngredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<StepIngredient> ingredients) {
        this.ingredients = ingredients;
    }

    public List<StepEquipment> getEquipment() {
        return equipment;
    }

    public void setEquipment(List<StepEquipment> equipment) {
        this.equipment = equipment;
    }
}
