package praktikum;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IngredientTypeTest {

    @Test
    void shouldContainOnlyTwoValues() {
        assertEquals(2, IngredientType.values().length);
    }

    @Test
    void shouldContainSauce() {
        assertTrue(Arrays.asList(IngredientType.values()).contains(IngredientType.SAUCE));
    }

    @Test
    void shouldContainFilling() {
        assertTrue(Arrays.asList(IngredientType.values()).contains(IngredientType.FILLING));
    }
}