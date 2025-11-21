package com.examle.lr24;

public class Store {
    private String name;
    private String description;
    private int imageResourceId;

    public static final Store[] stores = {
            new Store("Центральная кофейня", "ул. Главная, 15. Ежедневно с 8:00 до 22:00", R.drawable.ic_launcher_foreground),
            new Store("Кофейня у парка", "ул. Парковая, 7. Ежедневно с 9:00 до 21:00", R.drawable.ic_launcher_foreground),
            new Store("Кофейня в бизнес-центре", "ул. Деловая, 25. Пн-Пт с 7:00 до 20:00", R.drawable.ic_launcher_foreground)
    };

    private Store(String name, String description, int imageResourceId) {
        this.name = name;
        this.description = description;
        this.imageResourceId = imageResourceId;
    }

    public String getDescription() { return description; }
    public String getName() { return name; }
    public int getImageResourceId() { return imageResourceId; }
    public String toString() { return this.name; }
}