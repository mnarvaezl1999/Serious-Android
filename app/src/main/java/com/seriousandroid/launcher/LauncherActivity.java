package com.seriousandroid.launcher;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.seriousandroid.GamePaths;
import com.seriousandroid.GameVariant;
import com.seriousandroid.R;
import com.seriousandroid.input.ControllerMonitorActivity;
import java.util.EnumMap;
import java.util.concurrent.atomic.AtomicBoolean;

/** The launcher never loads either engine; game activities live in private processes. */
public final class LauncherActivity extends Activity {
    private static final int IMPORT_TFE = 401, IMPORT_TSE = 402, REPAIR_TFE = 403, REPAIR_TSE = 404, MAIN_TFE = 405, MAIN_TSE = 406;
    private static final AtomicBoolean IMPORTING = new AtomicBoolean(false);
    private final EnumMap<GameVariant, TextView> status = new EnumMap<>(GameVariant.class);
    private final EnumMap<GameVariant, Button> play = new EnumMap<>(GameVariant.class);
    private final java.util.List<Button> dataActions = new java.util.ArrayList<>();
    private final EnumMap<GameVariant, Button> imports = new EnumMap<>(GameVariant.class);

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        content.setPadding(pad, pad, pad, pad);
        scroll.addView(content);
        android.widget.ImageView logo = new android.widget.ImageView(this);
        logo.setImageResource(R.drawable.seriousandroid_logo);
        logo.setContentDescription(getString(R.string.app_name));
        logo.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);
        int logoSize = (int)(100 * getResources().getDisplayMetrics().density);
        LinearLayout.LayoutParams logoParams = new LinearLayout.LayoutParams(logoSize, logoSize);
        logoParams.gravity = android.view.Gravity.CENTER_HORIZONTAL;
        content.addView(logo, logoParams);
        TextView header = new TextView(this);
        header.setText(getString(R.string.app_name) + " " + com.seriousandroid.BuildConfig.VERSION_NAME);
        header.setTextSize(28);
        content.addView(header);
        TextView subtitle = new TextView(this);
        subtitle.setText(R.string.launcher_subtitle);
        content.addView(subtitle);
        for (GameVariant game : GameVariant.values()) {
            try { GamePaths.ensure(this, game); }
            catch (java.io.IOException ignored) { /* Status remains missing until storage is available. */ }
            TextView title = new TextView(this);
            title.setText(game.title);
            title.setTextSize(22);
            title.setPadding(0, pad, 0, 0);
            content.addView(title);
            TextView stateView = new TextView(this);
            content.addView(stateView);
            status.put(game, stateView);
            Button run = new Button(this);
            run.setText(R.string.launcher_play);
            run.setOnClickListener(v -> launch(game));
            content.addView(run);
            play.put(game, run);
            Button importButton = new Button(this);
            importButton.setText(R.string.launcher_import);
            importButton.setOnClickListener(v -> pickFolder(game, false));
            content.addView(importButton);
            imports.put(game, importButton);
            Button manage = new Button(this);
            manage.setText(R.string.data_manage);
            manage.setOnClickListener(v -> dataMenu(game));
            content.addView(manage); dataActions.add(manage);
            Button settings = new Button(this);
            settings.setText(R.string.port_entry);
            settings.setOnClickListener(v -> startActivity(new Intent(this, game.settingsActivity())));
            content.addView(settings); dataActions.add(settings);
        }
        TextView shared = new TextView(this);
        shared.setText(R.string.controllerTitle); shared.setTextSize(20); shared.setPadding(0,pad,0,0); content.addView(shared);
        Button profiles = new Button(this);
        profiles.setText(R.string.controller_profiles);
        profiles.setOnClickListener(v -> startActivity(new Intent(this, com.seriousandroid.input.ControllerProfileActivity.class)));
        content.addView(profiles);
        Button monitor = new Button(this);
        monitor.setText(R.string.input_monitor_title);
        monitor.setOnClickListener(v -> startActivity(new Intent(this, ControllerMonitorActivity.class)));
        content.addView(monitor);
        TextView about = new TextView(this); about.setText(R.string.project_about); about.setTextSize(20); about.setPadding(0,pad,0,0); content.addView(about);
        Button project = new Button(this);
        project.setText(R.string.project_github);
        project.setOnClickListener(v -> com.seriousandroid.ProjectLinks.open(this));
        content.addView(project);
        setContentView(scroll);
    }

    @Override protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        boolean busy = IMPORTING.get();
        for (Button action : dataActions) action.setEnabled(!busy);
        for (GameVariant game : GameVariant.values()) {
            boolean ready = GamePaths.isReady(this, game);
            status.get(game).setText(busy ? getString(R.string.launcher_importing)
                    : ready ? getString(R.string.launcher_ready)
                    : getString(R.string.launcher_missing, game.archiveNames()));
            play.get(game).setEnabled(ready && !busy);
            imports.get(game).setEnabled(!busy);
            imports.get(game).setVisibility(ready ? android.view.View.GONE : android.view.View.VISIBLE);
        }
    }

    private void dataMenu(GameVariant game) {
        if (IMPORTING.get()) return;
        String[] choices = {getString(R.string.launcher_import), getString(R.string.data_verify),
            getString(R.string.data_repair), getString(R.string.data_replace_main, game.archiveNames())};
        new AlertDialog.Builder(this).setTitle(game.title + " — " + getString(R.string.data_manage))
            .setItems(choices, (d,w) -> {
                switch(w) {
                    case 0: pickFolder(game,false); break;
                    case 1: verify(game); break;
                    case 2: new AlertDialog.Builder(this).setMessage(R.string.data_repair_warning)
                        .setNegativeButton(android.R.string.cancel,null).setPositiveButton(android.R.string.ok,(x,y)->pickFolder(game,true)).show(); break;
                    case 3: new AlertDialog.Builder(this).setMessage(getString(R.string.data_replace_main_warning,game.archiveNames()))
                        .setNegativeButton(android.R.string.cancel,null).setPositiveButton(android.R.string.ok,(x,y)->pickMainArchive(game)).show(); break;
                }
            }).setNegativeButton(android.R.string.cancel,null).show();
    }

    private void verify(GameVariant game) {
        if (!IMPORTING.compareAndSet(false, true)) return;
        refresh();
        new Thread(() -> {
            String result;
            try { result = ArchiveAudit.report(getApplicationContext(), game); }
            catch (Exception e) { result = e.toString(); }
            finally { IMPORTING.set(false); }
            final String report = result;
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed()) return;
                refresh();
                new AlertDialog.Builder(this).setTitle(R.string.data_verify).setMessage(report)
                        .setPositiveButton(android.R.string.ok, null)
                        .setNeutralButton(R.string.data_copy_report, (d,w) -> {
                            android.content.ClipboardManager clipboard = (android.content.ClipboardManager)getSystemService(CLIPBOARD_SERVICE);
                            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("GRO audit", report));
                        }).show();
            });
        }, "archive-audit").start();
    }

    private void launch(GameVariant game) {
        if (IMPORTING.get() || !GamePaths.isReady(this, game)) return;
        startActivity(new Intent(this, game.gameActivity()));
    }

    private void pickFolder(GameVariant game, boolean repair) {
        if (IMPORTING.get()) return;
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try {
            startActivityForResult(intent, repair ? (game == GameVariant.TFE ? REPAIR_TFE : REPAIR_TSE) : (game == GameVariant.TFE ? IMPORT_TFE : IMPORT_TSE));
        } catch (android.content.ActivityNotFoundException e) {
            Toast.makeText(this, R.string.launcher_no_picker, Toast.LENGTH_LONG).show();
        }
    }

    private void pickMainArchive(GameVariant game) {
        if (IMPORTING.get()) return;
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try { startActivityForResult(intent, game == GameVariant.TFE ? MAIN_TFE : MAIN_TSE); }
        catch (android.content.ActivityNotFoundException e) {
            Toast.makeText(this, R.string.launcher_no_picker, Toast.LENGTH_LONG).show();
        }
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (result != RESULT_OK || data == null || data.getData() == null
                || (request != IMPORT_TFE && request != IMPORT_TSE && request != REPAIR_TFE && request != REPAIR_TSE && request != MAIN_TFE && request != MAIN_TSE)) return;
        if (!IMPORTING.compareAndSet(false, true)) return;
        final GameVariant game = (request == IMPORT_TFE || request == REPAIR_TFE || request == MAIN_TFE) ? GameVariant.TFE : GameVariant.TSE;
        final Uri folder = data.getData();
        refresh();
        new Thread(() -> {
            String message;
            try {
                int count = (request == MAIN_TFE || request == MAIN_TSE)
                        ? GameImporter.repairMainArchive(getApplicationContext(), game, folder)
                        : GameImporter.importFolder(getApplicationContext(), game, folder, request == REPAIR_TFE || request == REPAIR_TSE);
                message = getString(R.string.data_import_done, count);
            } catch (Exception e) {
                message = getString(R.string.launcher_import_failed, e.getMessage());
            } finally {
                IMPORTING.set(false);
            }
            final String text = message;
            runOnUiThread(() -> {
                if (isDestroyed() || isFinishing()) return;
                refresh();
                new AlertDialog.Builder(this).setMessage(text).setPositiveButton(android.R.string.ok, null).show();
            });
        }, "game-data-import").start();
    }
}
