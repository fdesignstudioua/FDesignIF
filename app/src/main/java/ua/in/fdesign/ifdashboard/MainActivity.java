package ua.in.fdesign.ifdashboard;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.InputStream;
public class MainActivity extends Activity {
 private WebView browser;
 private static final String HOST="appassets.androidplatform.net";
 @Override public void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  getWindow().setStatusBarColor(0xff17191c);
  getWindow().setNavigationBarColor(0xff111315);
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
  browser=new WebView(this);
  browser.setBackgroundColor(0xff17191c);
  browser.setOverScrollMode(View.OVER_SCROLL_NEVER);
  WebSettings s=browser.getSettings();
  s.setJavaScriptEnabled(true);
  s.setDomStorageEnabled(true);
  s.setSupportZoom(false);
  s.setBuiltInZoomControls(false);
  s.setDisplayZoomControls(false);
  s.setDefaultTextEncodingName("UTF-8");
  s.setAllowFileAccess(false);
  s.setAllowContentAccess(false);
  s.setMediaPlaybackRequiresUserGesture(false);
  s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
  browser.setWebChromeClient(new WebChromeClient());
  browser.setWebViewClient(new WebViewClient(){
   @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest req){
    Uri uri=req.getUrl();
    if(!HOST.equals(uri.getHost()))return super.shouldInterceptRequest(v,req);
    String file=uri.getPath();
    if(file==null||file.contains(".."))return new WebResourceResponse("text/plain","UTF-8",null);
    if(file.startsWith("/"))file=file.substring(1);
    if(file.isEmpty())file="index.html";
    String mime=file.endsWith(".html")?"text/html":file.endsWith(".webp")?"image/webp":file.endsWith(".js")?"application/javascript":"application/octet-stream";
    try{InputStream stream=getAssets().open(file);return new WebResourceResponse(mime,"UTF-8",stream);}
    catch(Exception ex){return new WebResourceResponse("text/plain","UTF-8",null);}
   }
   @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest req){
    Uri uri=req.getUrl();
    if(HOST.equals(uri.getHost()))return false;
    if(!req.isForMainFrame())return false;
    try{startActivity(new Intent(Intent.ACTION_VIEW,uri));}catch(Exception ignored){}
    return true;
   }
  });
  setContentView(browser);
  browser.loadUrl("https://"+HOST+"/index.html");
 }
 @Override public void onBackPressed(){
  browser.evaluateJavascript("(function(){const d=document.getElementById('dlg');if(d&&d.open){d.close();return 'closed';}return 'back';})()",v->{
   if(!"\"closed\"".equals(v))browser.evaluateJavascript("if(typeof mobileSetPage==='function')mobileSetPage(0)",null);
  });
 }
 @Override public void onDestroy(){if(browser!=null)browser.destroy();super.onDestroy();}
}