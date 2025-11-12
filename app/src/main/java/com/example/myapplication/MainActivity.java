package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим контейнер для звезд
        LinearLayout starsContainer = findViewById(R.id.starsContainer);

        // Добавляем 5 звездочек программно
        for (int i = 0; i < 5; i++) {
            ImageView star = new ImageView(this);
            star.setImageResource(R.drawable.ic_star);

            // Устанавливаем размеры звезд
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    getResources().getDimensionPixelSize(R.dimen.star_size),
                    getResources().getDimensionPixelSize(R.dimen.star_size)
            );
            params.setMargins(8, 0, 8, 0);
            star.setLayoutParams(params);

            // Красим первые 4 звезды в золотой цвет
            if (i < 4) {
                star.setColorFilter(ContextCompat.getColor(this, R.color.gold));
            }

            starsContainer.addView(star);
        }
    }
}



