package com.example.game;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    private boolean Started = false;
    private boolean Finished = false;
    private int finishLineX; // Позиция финишной черты

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Скрываем action bar
        try {
            Objects.requireNonNull(this.getSupportActionBar()).hide();
        } catch (NullPointerException ignored) {}

        EdgeToEdge.enable(this);

        // Инициализация после установки контента
        TextView text = findViewById(R.id.txt_result);
        if (text != null) {
            text.setVisibility(View.GONE);
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Получаем позицию финишной черты после того, как View отрисованы
        ImageView finish = findViewById(R.id.finish);
        if (finish != null) {
            finish.post(() -> {
                // Получаем координату X финишной черты (левый край)
                finishLineX = finish.getLeft();
            });
        }
    }

    @SuppressLint("SetTextI18n")
    public void Start(View view) {
        Button button = findViewById(R.id.start_btn);
        if (button == null) return;

        if (!Finished) {
            if (!Started) {
                button.setText("Pause");
                Started = true;
            } else {
                button.setText("Старт");
                Started = false;
            }
        } else {
            // Перезапуск активности
            Intent intent = new Intent(MainActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        }
    }

    public void Drive1(View view) {
        Button button = findViewById(R.id.ehat_btn_p1);
        View car = findViewById(R.id.player1);
        TextView text = findViewById(R.id.txt_result);
        ImageView finish = findViewById(R.id.finish);

        if (button == null || car == null || text == null || finish == null) return;

        if (Started && !Finished) {
            // Обновляем позицию финиша
            finishLineX = finish.getLeft();

            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) car.getLayoutParams();

            // Получаем правый край машины (левая позиция + ширина машины)
            int carRight = margin.leftMargin + car.getWidth();

            // Проверяем, достигла ли машина финиша (правый край машины >= левый край финиша)
            if (carRight >= finishLineX) {
                text.setVisibility(View.VISIBLE);
                text.setText("Победа 1 игрока");
                button.setText("Заново");
                Finished = true;
                Started = false;
                return;
            }

            // Двигаем машину
            margin.leftMargin += 40;
            car.requestLayout();

            // Проверяем снова после движения
            carRight = margin.leftMargin + car.getWidth();
            if (carRight >= finishLineX) {
                text.setVisibility(View.VISIBLE);
                text.setText("Победа 1 игрока");
                button.setText("Заново");
                Finished = true;
                Started = false;
            }
        }
    }

    public void Drive2(View view) {
        Button button = findViewById(R.id.ehat_btn_p2);
        View car = findViewById(R.id.player2);
        TextView text = findViewById(R.id.txt_result);
        ImageView finish = findViewById(R.id.finish);

        if (button == null || car == null || text == null || finish == null) return;

        if (Started && !Finished) {
            // Обновляем позицию финиша
            finishLineX = finish.getLeft();

            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) car.getLayoutParams();

            // Получаем правый край машины
            int carRight = margin.leftMargin + car.getWidth();

            // Проверяем, достигла ли машина финиша
            if (carRight >= finishLineX) {
                text.setVisibility(View.VISIBLE);
                text.setText("Победа 2 игрока");
                button.setText("Заново");
                Finished = true;
                Started = false;
                return;
            }

            // Двигаем машину
            margin.leftMargin += 40;
            car.requestLayout();

            // Проверяем снова после движения
            carRight = margin.leftMargin + car.getWidth();
            if (carRight >= finishLineX) {
                text.setVisibility(View.VISIBLE);
                text.setText("Победа 2 игрока");
                button.setText("Заново");
                Finished = true;
                Started = false;
            }
        }
    }
}