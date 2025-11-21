package com.examle.lr24;

public class Food {
    private String name;
    private String description;
    private int imageResourceId;

    public static final Food[] foods = {
            new Food("Круассан", "Свежий французский круассан с масляной начинкой", R.drawable.ic_launcher_foreground),
            new Food("Чизкейк", "Нежный чизкейк Нью-Йорк с ягодным соусом", R.drawable.ic_launcher_foreground),
            new Food("Тирамису", "Классический итальянский десерт с кофе и маскарпоне", R.drawable.ic_launcher_foreground)
    };

    private Food(String name, String description, int imageResourceId) {
        this.name = name;
        this.description = description;
        this.imageResourceId = imageResourceId;
    }

    public String getDescription() { return description; }
    public String getName() { return name; }
    public int getImageResourceId() { return imageResourceId; }
    public String toString() { return this.name; }
}