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
 @JavascriptInterface public String getRenderer(){int r=T5Settings.load(CustomActivity.this).renderer;return r==2?"vulkan":r==1?"gles":"dxvk";}
 @JavascriptInterface public boolean setRenderer(String value,boolean low){T5Settings c=T5Settings.load(CustomActivity.this);if("vulkan".equals(value))c.renderer=2;else if("gles".equals(value))c.renderer=1;else if("dxvk".equals(value))c.renderer=0;else return false;if(low){c.quality=3;c.effects=2;c.vsync=false;}c.save(CustomActivity.this);return true;}

 @JavascriptInterface public String getRenderResolution(){
  T5Settings cfg=T5Settings.load(CustomActivity.this);
  int h=cfg.renderHeight;
  if(h==0 && cfg.resolution>0 && cfg.resolution<100) h=Math.round(T5Settings.screenSize(CustomActivity.this)[1]*cfg.resolution/100f);
  return h==0?"native":Integer.toString(h);
 }
 @JavascriptInterface public boolean setRenderResolution(String value){
  try{
   T5Settings cfg=T5Settings.load(CustomActivity.this);
   int[] screen=T5Settings.screenSize(CustomActivity.this);
   if("native".equals(value)){cfg.renderHeight=0;cfg.resolution=100;}
   else{
    int h=Integer.parseInt(value);
    boolean supported=false;
    for(int available:T5Settings.renderHeights(CustomActivity.this)) if(available==h) supported=true;
    if(!supported || h>=screen[1]) return false;
    cfg.renderHeight=h;
    cfg.resolution=Math.round(h*100f/screen[1]);
   }
   cfg.save(CustomActivity.this);return true;
  }catch(Exception e){return false;}
 }
 @JavascriptInterface public String getRenderOptions(){
  int[] screen=T5Settings.screenSize(CustomActivity.this);
  int[] heights=T5Settings.renderHeights(CustomActivity.this);
  StringBuilder b=new StringBuilder();
  for(int i=1;i<heights.length;i++){
   int h=heights[i],w=(Math.round(screen[0]*h/(float)screen[1])+1)&~1;
   if(b.length()>0)b.append(';');b.append(h).append(':').append(w);
  }
  return b.toString();
 }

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
