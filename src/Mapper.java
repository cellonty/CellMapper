package dev.cellmapper.pad;
import android.accessibilityservice.*;import android.view.*;import android.graphics.Path;import android.os.*;import android.content.*;import java.util.*;
public class Mapper extends AccessibilityService{
 public boolean onKeyEvent(KeyEvent e){if(!Pad.accepts(e))return false; if(e.getAction()!=KeyEvent.ACTION_DOWN)return true; String pkg="*";Bind b=Pad.get(this,pkg,e.getKeyCode()); if(b==null)return false; if(b.key>0){InputMethod im=null; return false;} if(b.x>=0){Path p=new Path();p.moveTo(b.x*getResources().getDisplayMetrics().widthPixels,b.y*getResources().getDisplayMetrics().heightPixels);GestureDescription g=new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(p,0,40)).build();dispatchGesture(g,null,null);return true;} return false;}
 public void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent e){} public void onInterrupt(){}
}
