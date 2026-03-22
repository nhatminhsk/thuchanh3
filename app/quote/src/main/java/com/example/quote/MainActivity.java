package com.example.quote;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public TextView tvQuote; // Để public để Thread có thể truy cập

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuote = findViewById(R.id.tvQuote);

        // Gọi Thread để lấy dữ liệu ngay khi ứng dụng khởi động
        QuoteThread thread = new QuoteThread(this);
        thread.start();
    }
}