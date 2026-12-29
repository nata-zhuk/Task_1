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
    void shouldReturnName(String expectedName, float price) {
        Bun bun = new Bun(expectedName, price);

        assertEquals(expectedName, bun.getName());
    }

    @ParameterizedTest
    @CsvSource({
            "Краторная булка, 100.0",
            "Флюоресцентная булка, 200.0",
            "Пустая булка, 0.0"
    })
    void shouldReturnPrice(String name, float expectedPrice) {
        Bun bun = new Bun(name, expectedPrice);

        assertEquals(expectedPrice, bun.getPrice(), 0.0001f);
    }
}