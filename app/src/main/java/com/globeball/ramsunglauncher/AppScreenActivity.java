package com.globeball.ramsunglauncher;

import android.app.*;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.*;
import android.speech.RecognizerIntent;
import android.webkit.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class AppScreenActivity extends Activity {
    LinearLayout root,body; String app;
    TextView t(String s,int z,int c,boolean b){TextView v=new TextView(this);v.setText(s);v.setTextSize(z);v.setTextColor(c);if(b)v.setTypeface(null,Typeface.BOLD);v.setPadding(10,9,10,9);return v;}
    GradientDrawable panel(){GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffe8f2f6,0xffc5dce7});d.setCornerRadius(14);d.setStroke(1,0xff8eb6c8);return d;}
    @Override public void onCreate(Bundle b){super.onCreate(b);app=getIntent().getStringExtra("app"); if(app==null)app="Apps";build();}
    void build(){
        root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(0xffdce9ef);setContentView(root);
        TextView bar=t("‹     "+app,20,Color.WHITE,true);bar.setBackgroundColor(0xff234e6b);root.addView(bar);bar.setOnClickListener(v->finish());
        body=new LinearLayout(this);body.setOrientation(1);body.setPadding(14,12,14,12);root.addView(body,new LinearLayout.LayoutParams(-1,-1));
        switch(app){
            case "Ramsung Browser": browser(); break;
            case "S Voice": voice(); break;
            case "Phone Preview": preview(); break;
            case "Retro Phone Store": case "Ramsung Store": store(); break;
            case "Settings": settings(); break;
            case "R+ Social": social(); break;
            default: generic();
        }
    }
    void card(String title,String desc){TextView v=t(title+"\n"+desc,16,0xff18364a,true);v.setBackground(panel());LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,5,0,8);body.addView(v,p);}
    void generic(){card(app,"Aplicación recreada de Ramsung Launcher.");if(app.equals("Phone")){card("Teclado","1     2     3\n4     5     6\n7     8     9\n*     0     #");}else if(app.equals("Contacts")){card("Contactos","Añadir contacto   •   Buscar");}else if(app.equals("Messages")){card("Mensajes","Bandeja de entrada\nNo hay conversaciones todavía.");}else if(app.equals("Gallery")){card("Álbumes","Cámara  •  Descargas  •  Favoritos");}else if(app.equals("Music")){card("Música","Canciones   Álbumes   Listas");Button play=new Button(this);play.setText("▶ Reproducir sonido de demostración");body.addView(play);}else if(app.equals("Calculator")){card("0","Calculadora de demostración");}else{card("Inicio","Esta aplicación es una recreación visual. Algunas funciones necesitan servicios reales.");}}
    void store(){card(app,"Catálogo de demostración • Aplicaciones gratuitas");String[] a={"Ramsung Browser","R+ Social","Retro Notes","Classic Music","Weather Jelly"};for(String s:a){Button b=new Button(this);b.setText("⬇  "+s+"     Instalar (demo)");body.addView(b);b.setOnClickListener(v->new AlertDialog.Builder(this).setMessage(s+" está en el catálogo de demostración. No se descarga ningún APK externo.").setPositiveButton("OK",null).show());}Button server=new Button(this);server.setText("＋ Añadir servidor de catálogo");body.addView(server);server.setOnClickListener(v->{EditText e=new EditText(this);e.setHint("https://servidor.example/catalog.json");new AlertDialog.Builder(this).setTitle("Servidor comunitario").setView(e).setNegativeButton("Cancelar",null).setPositiveButton("Guardar", (d,w)->{getSharedPreferences("servers",0).edit().putString("server",e.getText().toString()).apply();Toast.makeText(this,"Dirección guardada localmente",0).show();}).show();});}
    void browser(){EditText url=new EditText(this);url.setSingleLine(true);url.setHint("https://example.com");body.addView(url);Button go=new Button(this);go.setText("Abrir página");body.addView(go);WebView web=new WebView(this);web.getSettings().setJavaScriptEnabled(false);web.getSettings().setDomStorageEnabled(true);body.addView(web,new LinearLayout.LayoutParams(-1,0,1));go.setOnClickListener(v->{String s=url.getText().toString().trim();if(!s.startsWith("http://")&&!s.startsWith("https://"))s="https://"+s;web.loadUrl(s);});card("Motor web","Usa Android System WebView, normalmente basado en Chromium. No incluye un Chromium independiente.");}
    void voice(){card("S Voice","Asistente de voz de demostración. Usa el reconocedor de voz disponible en Android.");Button b=new Button(this);b.setText("🎙 Hablar");body.addView(b);b.setOnClickListener(v->{try{Intent i=new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);i.putExtra(RecognizerIntent.EXTRA_LANGUAGE,"es-MX");startActivityForResult(i,4);}catch(Exception ex){Toast.makeText(this,"No hay reconocimiento de voz disponible",0).show();}});}
    void preview(){card("Ramsung Phone Simulator","Vista conceptual de un teléfono con interfaz TouchWiz mezclada.");LinearLayout frame=new LinearLayout(this);frame.setOrientation(1);frame.setPadding(12,22,12,22);GradientDrawable f=new GradientDrawable();f.setColor(0xff101820);f.setCornerRadius(38);frame.setBackground(f);LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,0,1);fp.setMargins(24,8,24,8);body.addView(frame,fp);TextView screen=t("12:45\n\n☀  Ramsung\n\n☎     ✉     🌐     ▣\n\nTouchWiz Home",22,Color.WHITE,true);screen.setGravity(Gravity.CENTER);GradientDrawable s=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff77b8d0,0xff234b78});s.setCornerRadius(18);screen.setBackground(s);frame.addView(screen,new LinearLayout.LayoutParams(-1,-1));card("LCD Simulation","Marco, pantalla recortada y gradiente LCD ilustrativo. No modifica físicamente la pantalla.");}
    void settings(){card("Ramsung Settings","Personalización del launcher");String[] opts={"Fondo de pantalla","Estilo TouchWiz","Tamaño de iconos","Acerca de Ramsung Launcher"};for(String x:opts){Button b=new Button(this);b.setText(x);body.addView(b);b.setOnClickListener(v->Toast.makeText(this,x+" • próximamente",0).show());}}
    void social(){card("R+ Social","Red social retro independiente (demo). No conecta con Google+ ni recupera sus servidores.");EditText e=new EditText(this);e.setHint("Escribe una publicación");body.addView(e);Button b=new Button(this);b.setText("Publicar localmente");body.addView(b);b.setOnClickListener(v->{if(e.length()>0){card("Tu publicación",e.getText().toString());e.setText("");}});}
}
