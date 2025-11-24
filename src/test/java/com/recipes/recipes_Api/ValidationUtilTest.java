package com.recipes.recipes_Api;

import com.recipes.recipes_Api.model.requests.ExcludeIngredientsRequest;
import com.recipes.recipes_Api.validation.ValidationUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

class ValidationUtilTest {

    @Test
    void testIsValidExcludeIngredientsRequest_valid() {
       String req="tomato,potato";

        boolean result = ValidationUtil.isValid(req);
        Assertions.assertTrue(result);
    }

    @Test
    void testIsValidExcludeIngredientsRequest_nullRequest() {
        boolean result = ValidationUtil.isValid(null);
        Assertions.assertFalse(result);
    }

    @Test
    void testIsValidExcludeIngredientsRequest_emptyList() {
        String req="";

        boolean result = ValidationUtil.isValid(req);
        Assertions.assertFalse(result);
    }

}
