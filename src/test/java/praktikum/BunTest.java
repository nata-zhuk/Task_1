package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BunTest {

    @ParameterizedTest
    @CsvSource({
            "Краторная булка, 100.0",
            "Флюоресцентная булка, 200.0",
            "Пустая булка, 0.0"
    })
    void shouldReturnNameAndPrice(String expectedName, float expectedPrice) {
        Bun bun = new Bun(expectedName, expectedPrice);

        assertEquals(expectedName, bun.getName());
        assertEquals(expectedPrice, bun.getPrice(), 0.0001f);
    }
}
