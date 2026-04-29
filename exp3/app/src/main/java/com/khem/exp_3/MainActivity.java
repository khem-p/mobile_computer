package com.khem.exp_3;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import com.khem.exp_3.R;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;

    int[] images = {
            R.drawable.img1,
            R.drawable.img2
    };

    int currentIndex = 0;
    Handler handler = new Handler();

    Runnable slideshowRunnable = new Runnable() {
        @Override
        public void run() {
            imageView.setImageResource(images[currentIndex]);
            currentIndex++;

            if (currentIndex >= images.length) {
                currentIndex = 0;
            }

            handler.postDelayed(this, 3000); // change image every 3 seconds
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        handler.post(slideshowRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(slideshowRunnable);
    }
}
