package com.t5recomp;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) { super.onCreate(state);
 LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setGravity(Gravity.CENTER); root.setBackgroundColor(Color.rgb(15,15,15));
 TextView title=new TextView(this); title.setText("ProjectT5Recomp"); title.setTextColor(0xffff6a00); title.setTextSize(30); root.addView(title);
 TextView status=new TextView(this); status.setText("T5Recomp\nEngine belum terintegrasi"); status.setTextColor(Color.WHITE); status.setGravity(Gravity.CENTER); status.setPadding(0,24,0,0); root.addView(status); setContentView(root); }
}
