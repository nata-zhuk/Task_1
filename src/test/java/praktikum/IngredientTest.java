package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IngredientTest {

    @ParameterizedTest
    @CsvSource({
            "SAUCE, Соус спайси, 50.0",
            "FILLING, Котлета, 150.0"
    })
    void shouldReturnType(IngredientType expectedType, String name, float price) {
        Ingredient ingredient = new Ingredient(expectedType, name, price);

        assertEquals(expectedType, ingredient.getType());
    }

    @ParameterizedTest
    @CsvSource({
            "SAUCE, Соус спайси, 50.0",
            "FILLING, Котлета, 150.0"
    })
    void shouldReturnName(IngredientType type, String expectedName, float price) {
        Ingredient ingredient = new Ingredient(type, expectedName, price);

        assertEquals(expectedName, ingredient.getName());
    }

    @ParameterizedTest
    @CsvSource({
            "SAUCE, Соус спайси, 50.0",
            "FILLING, Котлета, 150.0"
    })
    void shouldReturnPrice(IngredientType type, String name, float expectedPrice) {
        Ingredient ingredient = new Ingredient(type, name, expectedPrice);

        assertEquals(expectedPrice, ingredient.getPrice(), 0.0001f);
    }
}