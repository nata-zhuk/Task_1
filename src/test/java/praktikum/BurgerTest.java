package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bun;

    @Mock
    private Ingredient sauce;

    @Mock
    private Ingredient filling;

    @BeforeEach
    void setUp() {
        burger = new Burger();
    }

    @Test
    void setBunsShouldSetBun() {
        burger.setBuns(bun);

        assertSame(bun, burger.bun);
    }

    @Test
    void addIngredientShouldAddToList() {
        burger.addIngredient(sauce);

        assertEquals(1, burger.ingredients.size());
        assertSame(sauce, burger.ingredients.get(0));
    }

    @Test
    void removeIngredientShouldRemoveByIndex() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertSame(filling, burger.ingredients.get(0));
    }

    @Test
    void removeIngredientWithInvalidIndexShouldThrowException() {
        burger.addIngredient(sauce);

        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(5));
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    void moveIngredientShouldChangeOrder() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(0, 1);

        assertSame(filling, burger.ingredients.get(0));
        assertSame(sauce, burger.ingredients.get(1));
    }

    @Test
    void moveIngredientWithInvalidIndexShouldThrowException() {
        burger.addIngredient(sauce);

        assertThrows(IndexOutOfBoundsException.class, () -> burger.moveIngredient(0, 5));
    }

    @Test
    void getPriceShouldReturnDoubleBunPriceWithoutIngredients() {
        when(bun.getPrice()).thenReturn(100.0f);
        burger.setBuns(bun);

        assertEquals(200.0f, burger.getPrice(), 0.0001f);
        verify(bun).getPrice();
    }

    @Test
    void getPriceShouldSumBunAndIngredients() {
        when(bun.getPrice()).thenReturn(100.0f);
        when(sauce.getPrice()).thenReturn(30.0f);
        when(filling.getPrice()).thenReturn(50.0f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(280.0f, burger.getPrice(), 0.0001f);
        verify(bun).getPrice();
        verify(sauce).getPrice();
        verify(filling).getPrice();
    }

    @Test
    void getReceiptShouldContainBunIngredientsAndPrice() {
        when(bun.getName()).thenReturn("Краторная булка");
        when(bun.getPrice()).thenReturn(100.0f);

        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("Соус спайси");
        when(sauce.getPrice()).thenReturn(30.0f);

        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("Котлета");
        when(filling.getPrice()).thenReturn(50.0f);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== Краторная булка ====)"));
        assertTrue(receipt.contains("= sauce Соус спайси ="));
        assertTrue(receipt.contains("= filling Котлета ="));
        assertTrue(receipt.contains("Price:"));
        verify(bun, org.mockito.Mockito.times(2)).getName();
    }
}
