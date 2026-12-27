package com.melodix.app;
import android.app.Activity; import android.content.Intent; import android.net.Uri; import android.os.Bundle; import android.webkit.*; import android.view.View; import androidx.webkit.WebViewAssetLoader;
public class MainActivity extends Activity {
 private WebView webView; private ValueCallback<Uri[]> fileCallback; private static final int FILE_CHOOSER_REQUEST=4102;
 @Override protected void onCreate(Bundle state){ super.onCreate(state);
  getWindow().setStatusBarColor(android.graphics.Color.rgb(246,243,237)); getWindow().setNavigationBarColor(android.graphics.Color.rgb(246,243,237));
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR|View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
  webView=new WebView(this); webView.setBackgroundColor(android.graphics.Color.rgb(246,243,237)); WebSettings s=webView.getSettings();
  s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setDatabaseEnabled(true); s.setAllowFileAccess(true); s.setAllowContentAccess(true); s.setMediaPlaybackRequiresUserGesture(false); s.setSupportZoom(false); s.setBuiltInZoomControls(false); s.setDisplayZoomControls(false); s.setLoadsImagesAutomatically(true); s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
  final WebViewAssetLoader loader=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
  webView.setWebViewClient(new WebViewClient(){
   @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){ return loader.shouldInterceptRequest(r.getUrl()); }
   @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){ if(!r.isForMainFrame()||"appassets.androidplatform.net".equals(r.getUrl().getHost()))return false; try{startActivity(new Intent(Intent.ACTION_VIEW,r.getUrl()));}catch(Exception e){} return true; }
  }); webView.setWebChromeClient(new WebChromeClient(){
   @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams params){ if(fileCallback!=null)fileCallback.onReceiveValue(null); fileCallback=cb; try{startActivityForResult(params.createIntent(),FILE_CHOOSER_REQUEST);return true;}catch(Exception e){fileCallback=null;return false;} }
  }); setContentView(webView); if(state==null)webView.loadUrl("https://appassets.androidplatform.net/assets/public/index.html"); else webView.restoreState(state);
 }
 @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==FILE_CHOOSER_REQUEST&&fileCallback!=null){fileCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result,data));fileCallback=null;}}
 @Override protected void onSaveInstanceState(Bundle out){if(webView!=null)webView.saveState(out);super.onSaveInstanceState(out);}
 @Override public void onBackPressed(){if(webView!=null&&webView.canGoBack())webView.goBack();else super.onBackPressed();}
 @Override protected void onDestroy(){if(webView!=null){webView.stopLoading();webView.destroy();webView=null;}super.onDestroy();}
}
