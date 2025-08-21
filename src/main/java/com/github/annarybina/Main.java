package com.github.annarybina;

import java.util.*;

public class Main {
    private static final List<Product> products = new ArrayList<>();
    private static final Cart cart = new Cart();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Создаем тестовые товары
        createSampleProducts();

        System.out.println("🛍️  Добро пожаловать в простой магазин!");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = getIntInput("Выберите вариант: ");

            switch (choice) {
                case 1 -> showProducts();
                case 2 -> addToCart();
                case 3 -> showCart();
                case 4 -> checkout();
                case 5 -> running = false;
                default -> System.out.println("❌ Неверный выбор!");
            }

            System.out.println("\n⏎ Нажмите Enter чтобы продолжить...");
            scanner.nextLine();
        }

        System.out.println("👋 До свидания!");
    }

    private static void createSampleProducts() {
        products.add(new Product("Телефон", 15000, "Samsung"));
        products.add(new Product("Ноутбук", 50000, "Lenovo"));
        products.add(new Product("Наушники", 3000, "Sony"));
        products.add(new Product("Мышь", 1500, "Logitech"));
    }

    private static void printMenu() {
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
        System.out.println("1. 📋 Показать товары");
        System.out.println("2. 🛒 Добавить в корзину");
        System.out.println("3. 👀 Посмотреть корзину");
        System.out.println("4. 💰 Оформить заказ");
        System.out.println("5. 🚪 Выйти");
    }

    private static void showProducts() {
        System.out.println("\n=== ТОВАРЫ ===");
        for (Product product : products) {
            System.out.println(product);
        }
    }

    private static void addToCart() {
        showProducts();
        long productId = getLongInput(ShopConstants.ENTER_ID);
        int quantity = getIntInput(ShopConstants.ENTER_QUANTITY);

        // Проверка количества (избегание магических чисел)
        if (quantity < ShopConstants.MIN_QUANTITY || quantity > ShopConstants.MAX_QUANTITY) {
            System.out.println("❌ Количество должно быть от " +
                    ShopConstants.MIN_QUANTITY + " до " + ShopConstants.MAX_QUANTITY);
            return;
        }

        // Ищем товар
        for (Product product : products) {
            if (product.getId() == productId) {
                cart.addItem(productId, quantity);
                System.out.println("✅ Добавлено: " + product.getName() + " x " + quantity);
                return;
            }
        }

        System.out.println("❌ Товар не найден!");
    }

    private static void showCart() {
        System.out.println("\n=== КОРЗИНА ===");

        if (cart.isEmpty()) {
            System.out.println("🛒 Корзина пуста!");
            return;
        }

        double total = 0;
        for (Map.Entry<Long, Integer> entry : cart.getItems().entrySet()) {
            long productId = entry.getKey();
            int quantity = entry.getValue();

            for (Product product : products) {
                if (product.getId() == productId) {
                    double itemTotal = product.getPrice() * quantity;
                    System.out.println("📦 " + product.getName() + " x " + quantity + " = " + itemTotal + " руб.");
                    total += itemTotal;
                    break;
                }
            }
        }

        // Используем константу для налога
        double tax = total * ShopConstants.TAX_RATE;
        System.out.println("📊 Налог: " + tax + " руб.");
        System.out.println("💰 Итого: " + (total + tax) + " руб.");
    }

    private static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("❌ Корзина пуста!");
            return;
        }

        showCart();
        System.out.println("\n🎉 Заказ оформлен! Спасибо!");
        cart.clear();
    }

    // Вспомогательные методы (можно вынести в отдельный класс при расширении)
    private static int getIntInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println(ShopConstants.INVALID_NUMBER);
            scanner.next();
            System.out.print(message);
        }
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
    }

    private static long getLongInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextLong()) {
            System.out.println(ShopConstants.INVALID_NUMBER);
            scanner.next();
            System.out.print(message);
        }
        long input = scanner.nextLong();
        scanner.nextLine();
        return input;
    }
}