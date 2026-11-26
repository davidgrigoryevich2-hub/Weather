package kz.weather.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.net.Uri;
import java.io.IOException;
public class MainActivity extends Activity {
 private WebView view;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  view = new WebView(this);
  setContentView(view);
  WebSettings settings = view.getSettings();
  settings.setJavaScriptEnabled(true);
  settings.setDomStorageEnabled(true);
  settings.setAllowFileAccess(false);
  settings.setAllowContentAccess(false);
  view.setWebViewClient(new WebViewClient() {
   @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
    Uri u = r.getUrl();
    if ("https".equals(u.getScheme()) && "appassets.androidplatform.net".equals(u.getHost()) && "/weather.html".equals(u.getPath())) {
     try { return new WebResourceResponse("text/html", "UTF-8", getAssets().open("weather.html")); } catch(IOException e) { return null; }
    }
    return null;
   }
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) { return true; }
  });
  view.loadUrl("https://appassets.androidplatform.net/weather.html");
 }
 @Override public void onBackPressed() { if(view.canGoBack()) view.goBack(); else super.onBackPressed(); }
}
