package com.scriptingstories.ssocgame;

import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView gameView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        window.setStatusBarColor(android.graphics.Color.rgb(16, 13, 18));
        window.setNavigationBarColor(android.graphics.Color.rgb(16, 13, 18));
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        gameView = new WebView(this);
        gameView.setBackgroundColor(android.graphics.Color.rgb(16, 13, 18));
        WebSettings settings = gameView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        gameView.setWebViewClient(new WebViewClient());
        gameView.setWebChromeClient(new WebChromeClient());
        setContentView(gameView);

        if (savedInstanceState == null) {
            gameView.loadUrl("file:///android_asset/index.html");
        } else {
            gameView.restoreState(savedInstanceState);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        gameView.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override
    public void onBackPressed() {
        // The game handles its own screen navigation; leave the app only from its home screen.
        gameView.evaluateJavascript(
            "document.querySelector('.screen.active')?.id === 'home'",
            value -> {
                if ("true".equals(value)) {
                    superOnBackPressed();
                } else {
                    gameView.evaluateJavascript(
                        "({home:'home',ocs:'home',alex:'ocs',games:'alex',interaction:'games'})[document.querySelector('.screen.active')?.id] || 'home'",
                        target -> gameView.evaluateJavascript(
                            "(()=>{const t=" + target + ";if(t&&t!=='home'){document.querySelectorAll('.screen').forEach(s=>s.classList.toggle('active',s.id===t));window.scrollTo(0,0);}else if(t==='home'){document.querySelectorAll('.screen').forEach(s=>s.classList.toggle('active',s.id==='home'));window.scrollTo(0,0);}})()",
                            null
                        )
                    );
                }
            }
        );
    }

    private void superOnBackPressed() {
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (gameView != null) {
            gameView.destroy();
            gameView = null;
        }
        super.onDestroy();
    }
}
