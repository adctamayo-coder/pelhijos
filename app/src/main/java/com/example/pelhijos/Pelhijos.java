package com.example.pelhijos;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.graphics.Color;
import android.webkit.WebView;

public class Pelhijos extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.pelhijos);

        WebView webView = findViewById(R.id.webview_mascotas);
        webView.setBackgroundColor(Color.parseColor("#FF03DAC5"));
        webView.loadUrl("file:///android_asset/perrito-y-gatito.html");

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.pelhijos_nav), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}