package com.globeball.ramsunglauncher;

import android.app.*;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    LinearLayout root, icons;
    boolean drawer=false;
    final String[] names={"Phone","Contacts","Messages","Retro Phone Store","Ramsung Store","Ramsung Browser","S Voice","Gallery","Music","Calendar","Calculator","Settings","R+ Social","Phone Preview"};
    final String[] keys={"Phone","Contacts","Messages","Retro Phone Store","Ramsung Store","Ramsung Browser","S Voice","Gallery","Music","Calendar","Calculator","Settings","R+ Social","Phone Preview"};
    final String[] glyphs={"☎","♟","✉","▶","▣","🌐","🎙","▧","♫","▦","＋","⚙","＋","▣"};
    @Override public void onCreate(Bundle b){super.onCreate(b); showHome();}
    GradientDrawable bg(int color,int stroke){GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{color, darken(color)});d.setCornerRadius(18);d.setStroke(1,stroke);return d;}
    int darken(int c){return Color.rgb((int)(Color.red(c)*.78),(int)(Color.green(c)*.78),(int)(Color.blue(c)*.78));}
    TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
    void showHome(){
        root=new LinearLayout(this);root.setOrientation(1);
        root.setPadding(18,18,18,12);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff77b8d0,0xff234b78,0xff152b49}));
        setContentView(root);
        LinearLayout status=new LinearLayout(this);status.setGravity(Gravity.CENTER_VERTICAL);status.addView(text("RANSUNG",12,Color.WHITE,true));status.addView(new View(this),new LinearLayout.LayoutParams(0,1,1));status.addView(text("●  Wi-Fi   ▰  "+new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date()),12,Color.WHITE,false));root.addView(status);
        TextView clock=text(new SimpleDateFormat("h:mm",Locale.getDefault()).format(new Date()),48,Color.WHITE,false);clock.setGravity(Gravity.CENTER);root.addView(clock,new LinearLayout.LayoutParams(-1,0,1));
        TextView date=text(new SimpleDateFormat("EEEE, d MMMM",Locale.getDefault()).format(new Date()),15,Color.WHITE,false);date.setGravity(Gravity.CENTER);root.addView(date);
        TextView search=text("  Google  •  Search",16,0xff34495e,false);search.setGravity(Gravity.CENTER_VERTICAL);search.setBackground(bg(0xffedf4f6,0xffb8d7e3));LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,48);sp.setMargins(0,18,0,14);root.addView(search,sp);
        icons=new LinearLayout(this);icons.setOrientation(1);root.addView(icons,new LinearLayout.LayoutParams(-1,0,1));populate(false);
        Button drawerBtn=new Button(this);drawerBtn.setText(drawer?"HOME":"APPS  ⠿");drawerBtn.setTextColor(Color.WHITE);drawerBtn.setBackground(bg(0xff254e70,0xff9bcde0));root.addView(drawerBtn,new LinearLayout.LayoutParams(-1,48));drawerBtn.setOnClickListener(v->{drawer=!drawer;populate(drawer);drawerBtn.setText(drawer?"HOME":"APPS  ⠿");});
        TextView hint=text("TouchWiz-inspired • 2.0 / 3.0 / Nature UX",10,0xffe4f5ff,false);hint.setGravity(Gravity.CENTER);root.addView(hint);
    }
    void populate(boolean all){
        icons.removeAllViews();
        int count=all?names.length:4;
        for(int row=0;row<(count+3)/4;row++){
            LinearLayout line=new LinearLayout(this);line.setGravity(Gravity.CENTER);icons.addView(line,new LinearLayout.LayoutParams(-1,0,1));
            for(int col=0;col<4;col++){int i=row*4+col;if(i>=count)break;
                LinearLayout item=new LinearLayout(this);item.setOrientation(1);item.setGravity(Gravity.CENTER);
                TextView ic=text(glyphs[i],27,Color.WHITE,true);ic.setGravity(Gravity.CENTER);ic.setBackground(bg(0xff3d7696,0xffa8d8e8));
                item.addView(ic,new LinearLayout.LayoutParams(54,54));
                TextView label=text(names[i],10,Color.WHITE,true);label.setGravity(Gravity.CENTER);label.setMaxLines(2);
                LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(3,5,3,0);item.addView(label,lp);
                line.addView(item,new LinearLayout.LayoutParams(0,-2,1));final String key=keys[i];item.setOnClickListener(v->open(key));
            }
        }
    }
    void open(String key){Intent i=new Intent(this,AppScreenActivity.class);i.putExtra("app",key);startActivity(i);}
}
