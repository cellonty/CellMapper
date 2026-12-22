package dev.cellmapper.pad;
import android.app.*;import android.os.*;import android.content.*;import android.graphics.Color;import android.view.*;import android.widget.*;import java.util.*;
public class Main extends Activity{
 LinearLayout root; TextView status; String pkg="*";
 public void onCreate(Bundle b){super.onCreate(b); build();}
 TextView tx(String s,int z,int c){return Pad.text(this,s,z,c);}
 void build(){
  root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(Pad.dp(this,20),Pad.dp(this,18),Pad.dp(this,20),Pad.dp(this,12));root.setBackgroundColor(Pad.deep);
  TextView title=tx("CELL",30,Pad.ink); TextView sub=tx("MAPPER  •  8BitDo Ultimate 2C",13,Pad.mint);root.addView(title,new LinearLayout.LayoutParams(-1,Pad.dp(this,42)));root.addView(sub,new LinearLayout.LayoutParams(-1,Pad.dp(this,28)));
  status=tx("Служба отключена",14,Pad.muted);root.addView(status,new LinearLayout.LayoutParams(-1,Pad.dp(this,42)));
  TextView enable=Pad.button(this,"ОТКРЫТЬ ДОСТУП К СЛУЖБЕ",Pad.mint,v->startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS")));root.addView(enable,new LinearLayout.LayoutParams(-1,Pad.dp(this,52)));
  Space sp=new Space(this);root.addView(sp,new LinearLayout.LayoutParams(1,Pad.dp(this,16)));
  TextView h=tx("Профиль по умолчанию",18,Pad.ink);root.addView(h,new LinearLayout.LayoutParams(-1,Pad.dp(this,36)));
  for(int i=0;i<Pad.keys.length && i<18;i++){ final int k=Pad.keys[i]; LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(0,4,0,4); TextView l=tx(Pad.name(k),15,Pad.ink);row.addView(l,new LinearLayout.LayoutParams(0,Pad.dp(this,46),1)); TextView val=tx(current(k),14,Pad.muted);val.setGravity(Gravity.CENTER);val.setBackground(Pad.bg(Pad.panel,Pad.dp(this,12)));row.addView(val,new LinearLayout.LayoutParams(Pad.dp(this,120),Pad.dp(this,42)));val.setOnClickListener(v->edit(k,val));root.addView(row); }
  ScrollView sc=new ScrollView(this); sc.addView(root);setContentView(sc);
 }
 String current(int k){String s=getSharedPreferences("pad",0).getString(Pad.id(pkg,k),null);return s==null?"Не назначено":s;}
 void edit(int k,TextView out){ final EditText in=new EditText(this);in.setHint("x:y (0..1) или keycode");in.setText(getSharedPreferences("pad",0).getString(Pad.id(pkg,k),"")); new AlertDialog.Builder(this).setTitle("Назначение для "+Pad.name(k)).setView(in).setMessage("Точка экрана: 0.50:0.50\nКнопка: код Android KeyEvent").setNegativeButton("Отмена",null).setPositiveButton("Сохранить",(d,w)->{String s=in.getText().toString().trim();if(Bind.parse(s)!=null){getSharedPreferences("pad",0).edit().putString(Pad.id(pkg,k),s).apply();out.setText(s);}else Toast.makeText(this,"Формат не распознан",Toast.LENGTH_SHORT).show();}).show();}
}
