package com.seriousandroid.input;

import android.content.Context;
import android.view.*;
import java.util.*;

/** One active physical controller; combine its digital and analog bindings before sending edges. */
public final class InputProcessor {
    public interface Sink { void action(String action,boolean down); void axes(float moveX,float moveY,float lookX,float lookY); }
    private final Context context; private final Sink sink;
    private ControllerProfile profile; private int active=-1;
    private final Set<Integer> keys=new HashSet<>();
    private final Set<String> analog=new HashSet<>(), sent=new HashSet<>();
    public InputProcessor(Context context,Sink sink){this.context=context;this.sink=sink;}
    private void select(InputDevice d){if(active==d.getId()&&profile!=null)return;clear();active=d.getId();profile=ControllerProfile.load(context,d);}
    public void clear(){for(String action:sent)sink.action(action,false);sent.clear();keys.clear();analog.clear();sink.axes(0,0,0,0);active=-1;profile=null;}
    public void disconnected(int id){if(active==id)clear();}
    public boolean key(KeyEvent event){
        InputDevice d=event.getDevice(); if(!ControllerDevices.isController(d))return false;
        int k=event.getKeyCode(); if(event.getAction()!=KeyEvent.ACTION_DOWN&&event.getAction()!=KeyEvent.ACTION_UP)return false;
        // Ignore releases from another controller rather than switching active device.
        if(event.getAction()==KeyEvent.ACTION_UP && active!=d.getId())return true;
        select(d); boolean mapped=false;
        for(ControllerProfile.Binding b:profile.buttons.values()) if(b.key==k){mapped=true;break;}
        if(mapped){if(event.getAction()==KeyEvent.ACTION_DOWN){if(event.getRepeatCount()==0)keys.add(k);}else keys.remove(k);publish();return true;}
        return KeyEvent.isGamepadButton(k)||k==KeyEvent.KEYCODE_DPAD_LEFT||k==KeyEvent.KEYCODE_DPAD_RIGHT||k==KeyEvent.KEYCODE_DPAD_UP||k==KeyEvent.KEYCODE_DPAD_DOWN;
    }
    public boolean motion(MotionEvent event,float defaultDeadZone,float defaultSensitivity){
        InputDevice d=event.getDevice();if(!ControllerDevices.isController(d)||!event.isFromSource(InputDevice.SOURCE_JOYSTICK)||event.getActionMasked()!=MotionEvent.ACTION_MOVE)return false;
        // A centered event from a different controller must not steal the active player.
        if(active!=-1 && active!=d.getId()) {boolean moved=false; for(InputDevice.MotionRange r:d.getMotionRanges()) if(Math.abs(ControllerProfile.axisValue(event,r.getAxis()))>.25f){moved=true;break;} if(!moved)return true;}
        select(d);float dz=profile.deadZone<0?defaultDeadZone:profile.deadZone/100f;dz=Math.max(0,Math.min(.95f,dz));
        float sensitivity=profile.sensitivity<0?defaultSensitivity:profile.sensitivity/100f;
        sink.axes(axis(event,"MoveX",dz),axis(event,"MoveY",dz),axis(event,"LookX",dz)*sensitivity,axis(event,"LookY",dz)*sensitivity);
        for(Map.Entry<String,ControllerProfile.Binding> e:profile.buttons.entrySet()){
            ControllerProfile.Binding b=e.getValue();if(b.axis<0)continue;
            float v=ControllerProfile.axisValue(event,b.axis)*b.direction;
            if(v>(analog.contains(e.getKey())?.40f:.60f))analog.add(e.getKey());else analog.remove(e.getKey());
        }publish();return true;
    }
    private float axis(MotionEvent e,String action,float dz){ControllerProfile.Binding b=profile.axes.get(action);float v=ControllerProfile.axisValue(e,b.axis)*b.direction;return Math.abs(v)<=dz?0:Math.copySign((Math.abs(v)-dz)/(1-dz),v);}
    private void publish(){for(Map.Entry<String,ControllerProfile.Binding> e:profile.buttons.entrySet()){
        String action=e.getKey(); boolean down=keys.contains(e.getValue().key)||analog.contains(action);
        if(down!=sent.contains(action)){if(down)sent.add(action);else sent.remove(action);sink.action(action,down);}
    }}
    public static boolean matchesKey(Context c,KeyEvent event,String action){InputDevice d=event.getDevice();if(!ControllerDevices.isController(d))return false;return ControllerProfile.load(c,d).buttons.get(action).key==event.getKeyCode();}
}
