package com.joolace.t5jool;
import android.app.Activity;
import android.view.Choreographer;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class PerfOverlay extends TextView implements Choreographer.FrameCallback {
 private long start; private int frames; private boolean running;
 public PerfOverlay(Activity a){super(a);setText("DISPLAY FPS --");setTextSize(12);setTextColor(0xff72ff72);setBackgroundColor(0x99000000);int p=(int)(6*a.getResources().getDisplayMetrics().density);setPadding(p,p,p,p);setClickable(false);setFocusable(false);setElevation(1000);FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(-2,-2,Gravity.TOP|Gravity.LEFT);lp.setMargins(p,p,p,p);a.addContentView(this,lp);}
 protected void onAttachedToWindow(){super.onAttachedToWindow();running=true;start=0;frames=0;Choreographer.getInstance().postFrameCallback(this);}
 protected void onDetachedFromWindow(){running=false;Choreographer.getInstance().removeFrameCallback(this);super.onDetachedFromWindow();}
 public void doFrame(long t){if(!running)return;if(start==0)start=t;frames++;if(t-start>=1000000000L){setText(String.format(java.util.Locale.US,"DISPLAY FPS %.0f",frames*1000000000.0/(t-start)));start=t;frames=0;}Choreographer.getInstance().postFrameCallback(this);}
}