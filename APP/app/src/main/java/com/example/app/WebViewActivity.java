package com.example.app;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {
    WebView webView;
    private final String momoReturnUrl = "http://192.168.43.30:3000/api/momo_return";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        setContentView(webView);

        String url = getIntent().getStringExtra("paymentUrl");

        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, android.webkit.WebResourceRequest request) {
                String url = request.getUrl().toString();
                Log.d("WebViewURL", url);

                if (url.contains(momoReturnUrl)) {
                    handleMoMoReturn(url);
                    return true;
                } else if (url.startsWith("momo://")) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Toast.makeText(WebViewActivity.this, "Không tìm thấy ứng dụng MoMo", Toast.LENGTH_SHORT).show();
                    }
                    return true;
                }

                return false;
            }
        });

        webView.loadUrl(url);
    }

    private void handleMoMoReturn(String url) {
        boolean success = url.contains("resultCode=0");
        returnResult(success);
    }

    private void returnResult(boolean success) {
        // Trả kết quả cho CheckOutActivity
        Intent result = new Intent();
        result.putExtra("paymentSuccess", success);
        setResult(RESULT_OK, result);

        if (success) {
            Toast.makeText(this, "Thanh toán thành công!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Thanh toán thất bại hoặc bị huỷ!", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
