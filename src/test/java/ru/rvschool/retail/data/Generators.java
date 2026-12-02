package ru.rvschool.retail.data;

import java.util.Locale;
import net.datafaker.Faker;
import ru.rvschool.retail.models.CartItem;

/** Тестовые данные. Каждый тест работает со своей корзиной и своими товарами. */
public final class Generators {

    private static final Faker FAKER = new Faker(new Locale("ru"));

    private Generators() {
    }

    public static String newCustomerId() {
        return "autotest-" + FAKER.internet().uuid();
    }

    public static CartItem randomCartItem(int quantity) {
        return new CartItem(
                "autotest-" + FAKER.bothify("????-####").toLowerCase(),
                quantity,
                FAKER.number().numberBetween(10, 500));
    }

    /** Новый товар магазин добавляет в корзину по одной штуке – количество меняют запросом PATCH. */
    public static CartItem randomCartItem() {
        return randomCartItem(1);
    }

    public static String unknownProductId() {
        return "no-such-product-" + FAKER.numerify("####");
    }
}
