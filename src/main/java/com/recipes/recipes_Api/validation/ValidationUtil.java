package com.recipes.recipes_Api.validation;

public class ValidationUtil {


    public static boolean isValid(String ingredients){
        return ingredients != null && ingredients.matches("^[A-Za-z ,]+$");}
}
