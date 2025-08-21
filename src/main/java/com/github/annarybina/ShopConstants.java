package com.github.annarybina;

public final class ShopConstants {
    // Избегание магических чисел
    public static final double TAX_RATE = 0.20;
    public static final int MAX_QUANTITY = 10;
    public static final int MIN_QUANTITY = 1;

    // DRY - повторно используемые сообщения
    public static final String ENTER_ID = "Введите ID товара: ";
    public static final String ENTER_QUANTITY = "Введите количество (1-10): ";
    public static final String INVALID_NUMBER = "❌ Введите число!";

    private ShopConstants() {} // Нельзя создавать экземпляры
}
