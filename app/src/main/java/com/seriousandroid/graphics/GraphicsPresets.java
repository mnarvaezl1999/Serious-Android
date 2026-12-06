package com.seriousandroid.graphics;

import android.content.Context;
import android.content.SharedPreferences;
import com.seriousandroid.R;
import org.json.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class GraphicsPresets {
    private GraphicsPresets() {}
    public static final class Preset {
        public final String id, scale; public final int fps,normal,animation,effect,flare;
        Preset(JSONObject o) throws JSONException {
            id=o.getString("id");scale=o.getString("scale");fps=o.getInt("fps");normal=o.getInt("normalTexture");animation=o.getInt("animationTexture");effect=o.getInt("effectTexture");flare=o.getInt("lensFlare");
            if(!Arrays.asList("Full","ThreeQuarter","Half","Quarter").contains(scale)||!(fps==30||fps==60)||normal<6||normal>9||animation<5||animation>8||effect<5||effect>8||flare<0||flare>3)throw new JSONException("Invalid graphics preset");
        }
        public String label(Context c){int name;
            switch(id){case "performance":name=R.string.gfx_performance;break;case "balanced":name=R.string.gfx_balanced;break;case "quality":name=R.string.gfx_quality;break;case "stable30":name=R.string.gfx_stable30;break;default:name=R.string.gfx_low;}
            int percent=scale.equals("Full")?100:scale.equals("ThreeQuarter")?75:scale.equals("Half")?50:25;
            return c.getString(name)+" — "+percent+"% / "+fps+" FPS";
        }
        public void apply(SharedPreferences p){p.edit().putString("scale_FactorSet",scale).putInt("port_fps_limit",fps).putString("port_preset",id).putString("port_pending_preset",id).commit();}
        public String command(){return "ApplyPortGraphics("+normal+","+animation+","+effect+","+flare+");";}
    }
    public static List<Preset> load(Context c) throws IOException,JSONException {
        try(InputStream in=c.getAssets().open("graphics/presets.json");ByteArrayOutputStream out=new ByteArrayOutputStream()){
            byte[] b=new byte[4096];int n;while((n=in.read(b))!=-1)out.write(b,0,n);
            JSONObject root=new JSONObject(new String(out.toByteArray(),StandardCharsets.UTF_8));if(root.getInt("version")!=1)throw new JSONException("Unsupported preset version");
            JSONArray array=root.getJSONArray("presets");List<Preset> list=new ArrayList<>();for(int i=0;i<array.length();i++)list.add(new Preset(array.getJSONObject(i)));return list;
        }
    }
    public static Preset find(Context c,String id) throws IOException,JSONException {for(Preset p:load(c))if(p.id.equals(id))return p;return null;}
}
