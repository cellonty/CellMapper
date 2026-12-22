package dev.cellmapper.pad;
import android.view.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.widget.*;
import java.util.*;

class Pad {
    static final int ink=0xfff5f4ff,muted=0xffb1b2cb,mint=0xff63ebcc,lilac=0xffbeabff,panel=0xff1b1d31,deep=0xff101120;
    static final int[] keys={96,97,99,100,102,103,104,105,106,107,108,109,19,20,21,22,98,101,188,189,190,191,192,193,194,195,196,197,198,199,200,201,202,203};
    static final String[] labels={"A","B","X","Y","LB","RB","LT","RT","L3","R3","Start","Select","↑","↓","←","→","C","Z"};
    static String name(int k){for(int i=0;i<keys.length;i++)if(keys[i]==k)return i<labels.length?labels[i]:"#"+(i-17);return "?";}
    static boolean game(int s){return (s&InputDevice.SOURCE_GAMEPAD)==InputDevice.SOURCE_GAMEPAD||(s&InputDevice.SOURCE_JOYSTICK)==InputDevice.SOURCE_JOYSTICK;}
    static boolean accepts(KeyEvent e){return !name(e.getKeyCode()).equals("?")&&(game(e.getSource())||e.getDevice()!=null&&game(e.getDevice().getSources()));}
    static SharedPreferences prefs(Context c){return c.getSharedPreferences("pad",0);}
    static String id(String pkg,int k){return pkg+"/"+k;}
    static Bind get(Context c,String pkg,int k){return Bind.parse(prefs(c).getString(id(pkg,k),null));}
    static int dp(Context c,int n){return Math.round(c.getResources().getDisplayMetrics().density*n);}
    static GradientDrawable bg(int color,int r){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(r);return d;}
    static TextView text(Context c,String s,int size,int color){TextView t=new TextView(c);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER_VERTICAL);t.setTypeface(Typeface.create("sans-serif-medium",0));return t;}
    static TextView button(Context c,String s,int color,View.OnClickListener f){
        TextView t=text(c,s,15,color==mint||color==lilac?deep:ink);t.setGravity(Gravity.CENTER);t.setMinHeight(dp(c,48));int p=dp(c,14);t.setPadding(p,6,p,6);
        t.setBackground(new RippleDrawable(android.content.res.ColorStateList.valueOf(0x33ffffff),bg(color,p),null));t.setOnClickListener(f);return t;
    }
}
