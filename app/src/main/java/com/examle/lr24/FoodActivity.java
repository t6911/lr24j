package com.examle.lr24;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class FoodActivity extends AppCompatActivity {

    public static final String EXTRA_FOODID = "foodId";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food);

        // Получить выбранную еду из данных интента
        int foodId = (Integer) getIntent().getExtras().get(EXTRA_FOODID);
        Food food = Food.foods[foodId];

        // Заполнение названия еды
        TextView name = (TextView) findViewById(R.id.name);
        name.setText(food.getName());

        // Заполнение описания еды
        TextView description = (TextView) findViewById(R.id.description);
        description.setText(food.getDescription());

        // Заполнение изображения еды
        ImageView photo = (ImageView) findViewById(R.id.photo);
        photo.setImageResource(food.getImageResourceId());
        photo.setContentDescription(food.getName());
    }
}