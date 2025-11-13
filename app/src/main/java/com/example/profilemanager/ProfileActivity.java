package com.example.profilemanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class ProfileActivity extends AppCompatActivity {

    int[] flagIds = {
            R.drawable.flag_01,
            R.drawable.flag_02,
            R.drawable.flag_03,
            R.drawable.flag_04,
            R.drawable.flag_05,
            R.drawable.flag_06,
            R.drawable.flag_07,
            R.drawable.flag_08,
            R.drawable.flag_09
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        setupClicks();
    }

    private void setupClicks() {
        int[] imgViews = {
                R.id.flag1, R.id.flag2, R.id.flag3,
                R.id.flag4, R.id.flag5, R.id.flag6,
                R.id.flag7, R.id.flag8, R.id.flag9
        };

        for (int i = 0; i < imgViews.length; i++) {
            ImageView iv = findViewById(imgViews[i]);
            int finalI = i;
            iv.setOnClickListener(v -> returnFlag(finalI));
        }
    }

    private void returnFlag(int index) {
        Intent data = new Intent();
        data.putExtra("selectedFlag", flagIds[index]);
        setResult(RESULT_OK, data);
        finish();
    }
}
