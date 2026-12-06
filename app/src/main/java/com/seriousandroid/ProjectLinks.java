package com.seriousandroid;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

/** Canonical project URL for Android UI. */
public final class ProjectLinks {
    public static final String GITHUB = "https://github.com/mnarvaezl1999/Serious-Android";
    private ProjectLinks() {}
    public static void open(Context context) {
        try {
            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB)));
        } catch (android.content.ActivityNotFoundException e) {
            android.content.ClipboardManager clipboard = (android.content.ClipboardManager)
                    context.getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                clipboard.setPrimaryClip(android.content.ClipData.newPlainText("SeriousAndroid", GITHUB));
                Toast.makeText(context, R.string.project_link_copied, Toast.LENGTH_LONG).show();
            } else Toast.makeText(context, GITHUB, Toast.LENGTH_LONG).show();
        }
    }
}
