package dev.cellmapper.pad;

final class Bind {
    final int key;
    final float x,y;
    Bind(int k,float a,float b){key=k;x=a;y=b;}
    static Bind parse(String s){
        if(s==null)return null;
        try{
            String[] p=s.split(":");
            if(p.length==1){int k=Integer.parseInt(s);return k>0?new Bind(k,0,0):null;}
            if(p.length!=2)return null;
            float a=Float.parseFloat(p[0]),b=Float.parseFloat(p[1]);
            return a>=0&&a<=1&&b>=0&&b<=1?new Bind(0,a,b):null;
        }catch(NumberFormatException e){return null;}
    }
    static String point(float x,float y,int w,int h){
        return clamp(x/Math.max(1,w))+":"+clamp(y/Math.max(1,h));
    }
    static float clamp(float a){return Math.max(0,Math.min(1,a));}
}
