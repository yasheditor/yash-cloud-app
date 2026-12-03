package com.yash.cloud;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.ViewGroup;
import android.graphics.Color;
import android.content.SharedPreferences;
import android.view.Gravity;

public class MainActivity extends Activity {
    private SharedPreferences prefs;
    private LinearLayout root;
    private WebView webView;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("yash", MODE_PRIVATE);
        showConnectScreen();
    }

    private void showConnectScreen() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 48, 28, 24);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("YASH");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(30, 90, 170));
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, 90));

        TextView help = new TextView(this);
        help.setText("Apne cloud server ka HTTPS dashboard URL paste karein. Pehle bot server deploy hona chahiye.");
        help.setTextSize(16);
        help.setTextColor(Color.DKGRAY);
        root.addView(help, new LinearLayout.LayoutParams(-1, -2));

        EditText url = new EditText(this);
        url.setSingleLine(true);
        url.setHint("https://your-server.example.com");
        url.setText(prefs.getString("url", ""));
        root.addView(url, new LinearLayout.LayoutParams(-1, -2));

        Button connect = new Button(this);
        connect.setText("CONNECT TO MY SERVER");
        root.addView(connect, new LinearLayout.LayoutParams(-1, -2));
        connect.setOnClickListener(v -> {
            String value = url.getText().toString().trim();
            if (!value.startsWith("https://")) {
                url.setError("HTTPS URL use karein");
                return;
            }
            prefs.edit().putString("url", value).apply();
            showDashboard(value);
        });
        setContentView(root);
    }

    private void showDashboard(String url) {
        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());
        webView.loadUrl(url);
        setContentView(webView);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else showConnectScreen();
    }
}
