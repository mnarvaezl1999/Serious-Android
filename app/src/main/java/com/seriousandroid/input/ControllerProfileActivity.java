package com.seriousandroid.input;

import android.app.*;
import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import com.seriousandroid.R;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Capture actual Android events, not an assumed Xbox layout. */
public final class ControllerProfileActivity extends Activity {
    private InputDevice device;
    private ControllerProfile profile;
    private LinearLayout content;
    private ScrollView scroll;
    private String capturing;
    private boolean captureAxis;
    private boolean dirty;
    private TextView prompt;
    private final Set<Integer> neutralAxes = new HashSet<>();
    private static final int EXPORT=71, IMPORT=72;
    @Override public void onCreate(Bundle state) { super.onCreate(state); setTitle(R.string.controller_profiles); chooseDevice(); }
    private void chooseDevice() {
        List<InputDevice> devices=ControllerDevices.connected();
        if(devices.isEmpty()) { new AlertDialog.Builder(this).setMessage(R.string.profile_no_device).setPositiveButton(android.R.string.ok,(d,w)->finish()).show(); return; }
        String[] names=new String[devices.size()]; for(int i=0;i<names.length;i++) names[i]=devices.get(i).getName();
        new AlertDialog.Builder(this).setTitle(R.string.controller_profiles).setItems(names,(d,w)->{device=devices.get(w);profile=ControllerProfile.load(this,device); render();}).setOnCancelListener(d->finish()).show();
    }
    private Button button(String name,Runnable action) { Button b=new Button(this); b.setText(name); b.setAllCaps(false); b.setOnClickListener(v->action.run()); content.addView(b); return b; }
    private void render() {
        int oldScroll=scroll==null?0:scroll.getScrollY();
        capturing=null; neutralAxes.clear(); scroll=new ScrollView(this); content=new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL); content.setPadding(20,12,20,12); scroll.addView(content); setContentView(scroll);
        prompt=new TextView(this); prompt.setText(device.getName()+" — "+getString(R.string.profile_capture_hint)); content.addView(prompt);
        button(getString(R.string.profile_cancel_capture),()->{if(capturing!=null)render();});
        button(getString(R.string.profile_save),this::save);
        heading(R.string.profile_group_move);
        for(String action:ControllerProfile.AXES) binding(action,true);
        for(String action:new String[]{"Jump","Crouch"}) binding(action,false);
        heading(R.string.profile_group_combat);
        for(String action:new String[]{"Fire","Use","Reload","PrevWeapon","NextWeapon","Flip","SeriousBomb","ZoomIn","ZoomOut"}) binding(action,false);
        heading(R.string.profile_group_game);
        for(String action:new String[]{"Computer","Tab","DropMoney","Pause","Console"}) binding(action,false);
        heading(R.string.profile_group_calibration);
        button(getString(R.string.profile_calibration),this::calibrate);
        heading(R.string.profile_group_manage);
        button(getString(R.string.profile_reset),()->{profile=ControllerProfile.defaults();dirty=true;render();});
        button(getString(R.string.profile_export),()->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT).setType("application/json").addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_TITLE,"seriousandroid-controller.json");startActivityForResult(i,EXPORT);});
        button(getString(R.string.profile_import),()->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("*/*").addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,IMPORT);});
        button(getString(R.string.profile_save),this::save);
        button(getString(android.R.string.cancel),this::onBackPressed);
        scroll.post(()->scroll.scrollTo(0,oldScroll));
    }
    private void heading(int title) {
        TextView label=new TextView(this); label.setText(title); label.setTextSize(19);
        label.setPadding(0,24,0,6); content.addView(label);
    }
    private void save() {
        try {profile.save(this,device);dirty=false;toast(getString(R.string.profile_saved));}
        catch(Exception e){toast(e.toString());}
    }
    @Override public void onBackPressed() {
        if(capturing!=null){render();return;}
        if(!dirty){super.onBackPressed();return;}
        new AlertDialog.Builder(this).setMessage(R.string.profile_unsaved)
            .setPositiveButton(android.R.string.ok,(d,w)->finish()).setNegativeButton(android.R.string.cancel,null).show();
    }
    private String friendly(ControllerProfile.Binding b) {
        if(b.key<0&&b.axis<0)return getString(R.string.profile_unassigned);
        String key=b.key<0?"":KeyEvent.keyCodeToString(b.key).replace("KEYCODE_BUTTON_","").replace("KEYCODE_DPAD_","D-pad ").replace("KEYCODE_","");
        String axis="";
        if(b.axis>=0){
            switch(b.axis){
                case MotionEvent.AXIS_X:axis="Left stick X";break;
                case MotionEvent.AXIS_Y:axis="Left stick Y";break;
                case MotionEvent.AXIS_Z:axis="Right stick X";break;
                case MotionEvent.AXIS_RZ:axis="Right stick Y";break;
                case MotionEvent.AXIS_LTRIGGER:axis="L2";break;
                case MotionEvent.AXIS_RTRIGGER:axis="R2";break;
                case MotionEvent.AXIS_HAT_X:axis="D-pad X";break;
                case MotionEvent.AXIS_HAT_Y:axis="D-pad Y";break;
                default:axis=MotionEvent.axisToString(b.axis).replace("AXIS_",getString(R.string.profile_axis)+" ");break;
            }
            if("es".equals(getResources().getConfiguration().getLocales().get(0).getLanguage()))axis=axis.replace("Left stick","Stick izquierdo").replace("Right stick","Stick derecho").replace("D-pad","Cruceta");
            axis+=b.direction<0?" −":" +";
        }
        if("es".equals(getResources().getConfiguration().getLocales().get(0).getLanguage()))key=key.replace("D-pad LEFT","Cruceta ←").replace("D-pad RIGHT","Cruceta →").replace("D-pad UP","Cruceta ↑").replace("D-pad DOWN","Cruceta ↓").replace("BACK","Atrás");
        return key.isEmpty()?axis:axis.isEmpty()?key:key+" / "+axis;
    }
    private void binding(String action,boolean axis) {
        ControllerProfile.Binding b=(axis?profile.axes:profile.buttons).get(action);
        int index=Arrays.asList(ControllerProfile.ACTIONS).indexOf(action);
        if(index<0)index=ControllerProfile.ACTIONS.length+Arrays.asList(ControllerProfile.AXES).indexOf(action);
        final String display=getResources().getStringArray(R.array.profile_action_names)[index];
        Button row=button(display+"\n"+friendly(b),()->{
            capturing=action;captureAxis=axis;neutralAxes.clear();
            prompt.setText(getString(R.string.profile_capture,display));
            toast(getString(R.string.profile_capture,display));
        });
        row.setAllCaps(false); row.setGravity(Gravity.START|Gravity.CENTER_VERTICAL);
        row.setOnLongClickListener(v->{
            String[] options=axis?new String[]{getString(R.string.profile_clear),getString(R.string.profile_invert_axis)}:new String[]{getString(R.string.profile_clear)};
            new AlertDialog.Builder(this).setTitle(display).setItems(options,(d,w)->{
                (axis?profile.axes:profile.buttons).put(action,w==0?new ControllerProfile.Binding(-1,-1,1):new ControllerProfile.Binding(b.key,b.axis,-b.direction));dirty=true;render();
            }).setNegativeButton(android.R.string.cancel,null).show();return true;
        });
    }
    private SeekBar calibrationSlider(LinearLayout panel,int title,int max,int stored,int defaultValue,CheckBox inherit) {
        TextView label=new TextView(this);
        SeekBar slider=new SeekBar(this);slider.setMax(max);slider.setProgress(stored<0?defaultValue:stored);
        label.setText(getString(title)+": "+slider.getProgress()+"%");panel.addView(label);
        inherit.setText(R.string.profile_inherit);inherit.setChecked(stored<0);panel.addView(inherit);
        slider.setEnabled(stored>=0);panel.addView(slider);
        inherit.setOnCheckedChangeListener((v,checked)->slider.setEnabled(!checked));
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar bar,int progress,boolean fromUser){label.setText(getString(title)+": "+progress+"%");}
            public void onStartTrackingTouch(SeekBar bar){} public void onStopTrackingTouch(SeekBar bar){}
        });return slider;
    }
    private void calibrate() {
        LinearLayout panel=new LinearLayout(this);panel.setOrientation(1);panel.setPadding(24,12,24,12);
        CheckBox inheritDead=new CheckBox(this),inheritSens=new CheckBox(this);
        SeekBar dz=calibrationSlider(panel,R.string.controllerDeadZone,95,profile.deadZone,20,inheritDead);
        SeekBar sens=calibrationSlider(panel,R.string.controllerViewSens,200,profile.sensitivity,100,inheritSens);
        new AlertDialog.Builder(this).setTitle(R.string.profile_calibration).setView(panel)
            .setNegativeButton(android.R.string.cancel,null).setPositiveButton(android.R.string.ok,(d,w)->{
                profile.deadZone=inheritDead.isChecked()?-1:dz.getProgress();profile.sensitivity=inheritSens.isChecked()?-1:sens.getProgress();dirty=true;
            }).show();
    }
    private void capture(ControllerProfile.Binding b) { (captureAxis?profile.axes:profile.buttons).put(capturing,b); dirty=true;render(); }
    @Override public boolean dispatchKeyEvent(KeyEvent e) {
        if(capturing!=null && device!=null && e.getDeviceId()==device.getId()) {
            if(!captureAxis && e.getAction()==KeyEvent.ACTION_DOWN && e.getRepeatCount()==0) capture(new ControllerProfile.Binding(e.getKeyCode(),-1,1));
            return true;
        }
        if(capturing!=null && e.getKeyCode()==KeyEvent.KEYCODE_BACK){capturing=null;render();return true;}
        return super.dispatchKeyEvent(e);
    }
    @Override public boolean dispatchGenericMotionEvent(MotionEvent e) {
        if(capturing!=null && device!=null && e.getDeviceId()==device.getId() && e.isFromSource(InputDevice.SOURCE_JOYSTICK)) {
            if("Pause".equals(capturing)||"Console".equals(capturing))return true;
            int best=-1;float magnitude=.65f;int direction=1;
            for(InputDevice.MotionRange r:device.getMotionRanges()) {
                int axis=r.getAxis();float v=ControllerProfile.axisValue(e,axis);
                if(Math.abs(v)<.25f) neutralAxes.add(axis);
                if(neutralAxes.contains(axis)&&Math.abs(v)>magnitude){best=axis;magnitude=Math.abs(v);direction=v<0?-1:1;}
            }
            if(best>=0) capture(new ControllerProfile.Binding(-1,best,direction));return true;
        } return super.dispatchGenericMotionEvent(e);
    }
    @Override protected void onActivityResult(int request,int result,Intent data) {
        super.onActivityResult(request,result,data);if(result!=RESULT_OK||data==null||data.getData()==null||profile==null)return;
        try {
            if(request==EXPORT) {try(OutputStream out=getContentResolver().openOutputStream(data.getData())){if(out==null)throw new IOException("Cannot write");out.write(profile.json().getBytes(StandardCharsets.UTF_8));}}
            else if(request==IMPORT) {try(InputStream in=getContentResolver().openInputStream(data.getData());ByteArrayOutputStream out=new ByteArrayOutputStream()){if(in==null)throw new IOException("Cannot read");byte[] buf=new byte[4096];int n;while((n=in.read(buf))!=-1){if(out.size()+n>65536)throw new IOException("Profile too large");out.write(buf,0,n);}profile=ControllerProfile.parse(new String(out.toByteArray(),StandardCharsets.UTF_8));dirty=true;render();}}
        } catch(Exception e){toast(e.toString());}
    }
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
}
