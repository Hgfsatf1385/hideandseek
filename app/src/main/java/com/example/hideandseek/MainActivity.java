package com.example.hideandseek;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int SIZE = 9;
    private static final int MAX_TRIES = 3;

    // جنسیت آدم‌ها (false = مرد، true = زن)
    private final boolean[] isFemale   = {false, true, true, false, false, true, false, true, false, true};

    // اسم‌های ایرانی
    private final String[] maleNames = {
            "آرش", "کیان", "بهرام", "سیاوش", "فرهاد", "کاوه", "بابک", "پویا",
            "داریوش", "نیما", "آرین", "سهراب", "بهزاد", "پدرام", "کامیار", "رستم",
            "کوروش", "مهراب", "ارسلان", "پرهام"
    };
    private final String[] femaleNames = {
            "مهسا", "آیدا", "نازنین", "شیدا", "پریسا", "آزاده", "مینا", "نگار",
            "رها", "گلنار", "شقایق", "یلدا", "بهار", "پرنیا", "آوا", "سپیده",
            "مهتاب", "هستی", "نرگس", "گلاره"
    };

    private final Button[] buttons = new Button[SIZE];
    private final Random random = new Random();

    private TextView status;
    private TextView scoreText;
    private Button nextButton;

    private int hiddenIndex;
    private int personIndex = -1;
    private String currentName = "";
    private int triesLeft;
    private int round = 0;
    private int score = 0;
    private boolean gameOver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(32, 32, 32, 32);

        scoreText = new TextView(this);
        scoreText.setTextSize(18);
        scoreText.setGravity(Gravity.CENTER);
        root.addView(scoreText);

        status = new TextView(this);
        status.setTextSize(22);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 16, 0, 16);
        root.addView(status);

        DisplayMetrics dm = getResources().getDisplayMetrics();
        int cellSize = (dm.widthPixels - 64) / 3;

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(3);
        grid.setRowCount(3);

        for (int i = 0; i < SIZE; i++) {
            final int index = i;
            Button b = new Button(this);
            b.setTextSize(36);
            b.setOnClickListener(v -> onPick(index));

            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = cellSize;
            lp.height = cellSize;
            b.setLayoutParams(lp);

            buttons[i] = b;
            grid.addView(b);
        }
        root.addView(grid);

        nextButton = new Button(this);
        nextButton.setText("راند بعدی");
        nextButton.setOnClickListener(v -> startRound());
        root.addView(nextButton);

        setContentView(root);
        startRound();
    }

    private void startRound() {
        round++;

        // آدم جدید (با راند قبل فرق دارد)
        int newPerson;
        do {
            newPerson = random.nextInt(isFemale.length);
        } while (newPerson == personIndex);
        personIndex = newPerson;

        // اسم ایرانی رندوم مناسب جنسیت (با اسم راند قبل فرق دارد)
        String[] pool = isFemale[personIndex] ? femaleNames : maleNames;
        String newName;
        do {
            newName = pool[random.nextInt(pool.length)];
        } while (newName.equals(currentName));
        currentName = newName;

        hiddenIndex = random.nextInt(SIZE);
        triesLeft = MAX_TRIES;
        gameOver = false;

        for (int i = 0; i < SIZE; i++) {
            buttons[i].setBackground(new Art(i));
            buttons[i].setEnabled(true);
        }

        updateScore();
        showPerson(true);
        status.setText(currentName
                + " قایم شده! پیداش کن\nفرصت باقی‌مانده: " + triesLeft);
    }

    private void onPick(int index) {
        if (gameOver) return;

        if (index == hiddenIndex) {
            buttons[index].setBackground(new Art(100 + personIndex));
            gameOver = true;
            score += triesLeft;
            updateScore();
            status.setText(currentName + " را پیدا کردی!\n+" + triesLeft + " امتیاز");
        } else {
            buttons[index].setBackground(new Art(200));
            buttons[index].setEnabled(false);
            triesLeft--;

            if (triesLeft == 0) {
                gameOver = true;
                buttons[hiddenIndex].setBackground(new Art(100 + personIndex));
                status.setText("باختی! " + currentName + " اینجا قایم شده بود");
            } else {
                status.setText("اینجا نبود!\nفرصت باقی‌مانده: " + triesLeft);
            }
        }
    }

    private void showPerson(boolean visible) {
        Art art = new Art(100 + personIndex);
        int size = Math.round(72 * getResources().getDisplayMetrics().density);
        art.setBounds(0, 0, size, size);
        status.setCompoundDrawables(null, visible ? art : null, null, null);
    }

    private void updateScore() {
        scoreText.setText("راند: " + round + "   |   امتیاز: " + score);
    }
}