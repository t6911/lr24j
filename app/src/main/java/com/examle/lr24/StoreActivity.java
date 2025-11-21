package com.examle.lr24;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class StoreActivity extends AppCompatActivity {

    public static final String EXTRA_STOREID = "storeId";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_store);

        // Получить выбранную кофейню из данных интента
        int storeId = (Integer) getIntent().getExtras().get(EXTRA_STOREID);
        Store store = Store.stores[storeId];

        // Заполнение названия кофейни
        TextView name = (TextView) findViewById(R.id.name);
        name.setText(store.getName());

        // Заполнение описания кофейни
        TextView description = (TextView) findViewById(R.id.description);
        description.setText(store.getDescription());

        // Заполнение изображения кофейни
        ImageView photo = (ImageView) findViewById(R.id.photo);
        photo.setImageResource(store.getImageResourceId());
        photo.setContentDescription(store.getName());
    }
}