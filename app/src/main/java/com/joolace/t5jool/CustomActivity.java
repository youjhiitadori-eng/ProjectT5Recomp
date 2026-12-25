package com.joolace.t5jool;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
public class CustomActivity extends Activity {
 WebView web;
 public void onCreate(Bundle b){super.onCreate(b);setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512);web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.addJavascriptInterface(new Bridge(),"T5Native");setContentView(web);web.loadUrl("file:///android_asset/index.html");}
 class Bridge {
 @JavascriptInterface public boolean getFpsOverlay(){return getSharedPreferences("t5_ui",0).getBoolean("fps",true);}
 @JavascriptInterface public void setFpsOverlay(boolean enabled){getSharedPreferences("t5_ui",0).edit().putBoolean("fps",enabled).apply();}
 @JavascriptInterface public void launch(String mode,String map){runOnUiThread(()->{Intent i=new Intent(CustomActivity.this,LauncherActivity.class);i.putExtra("t5_custom_mode",mode);i.putExtra("t5_custom_map",map);startActivity(i);});}
 @JavascriptInterface public void settings(){runOnUiThread(()->web.loadUrl("file:///android_asset/settings.html"));}
 @JavascriptInterface public void home(){runOnUiThread(()->web.loadUrl("file:///android_asset/index.html"));}
 @JavascriptInterface public void chooseFiles(){runOnUiThread(()->{Intent i=new Intent(CustomActivity.this,LauncherActivity.class);i.putExtra("t5_choose_files",true);startActivity(i);});}
 @JavascriptInterface public void engineSettings(){runOnUiThread(()->startActivity(new Intent(CustomActivity.this,LauncherActivity.class)));}
 }
 public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
 protected void onDestroy(){web.destroy();super.onDestroy();}
}
