
package com.rna.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import java.util.List;

public class MainActivity extends Activity {

    LinearLayout root;
    boolean iosMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private int dp(int value) {
        return (int)(value * getResources()
            .getDisplayMetrics().density);
    }

    private TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private void showHome() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(25), dp(18), dp(15));
        root.setBackgroundColor(Color.rgb(14, 15, 28));

        setContentView(root);

        TextView logo = text("RNA LAUNCHER", 25);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setTextColor(Color.rgb(180, 145, 255));
        root.addView(logo);

        TextView clock = text("9:41", 48);
        clock.setPadding(0, dp(35), 0, 0);
        root.addView(clock);

        root.addView(text("Your Phone. Your Style.", 14));

        Button switchButton = new Button(this);
        switchButton.setText(
            iosMode ? "Switch to Android" : "Switch to iOS Style"
        );

        root.addView(switchButton);

        switchButton.setOnClickListener(v -> {
            iosMode = !iosMode;
            showHome();
        });

        TextView heading = text("YOUR APPLICATIONS", 18);
        heading.setPadding(0, dp(25), 0, dp(15));
        root.addView(heading);

        ScrollView scroll = new ScrollView(this);

        LinearLayout apps = new LinearLayout(this);
        apps.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(apps);
        root.addView(scroll,
            new LinearLayout.LayoutParams(
                -1, 0, 1
            )
        );

        loadApps(apps);

        TextView footer = text(
            iosMode ? "RNA • iOS Inspired Mode" :
            "RNA • Android Mode", 13
        );

        root.addView(footer);
    }

    private void loadApps(LinearLayout apps) {

        PackageManager pm = getPackageManager();

        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        List<ResolveInfo> installed =
            pm.queryIntentActivities(intent, 0);

        for (ResolveInfo info : installed) {

            String appName = info.loadLabel(pm).toString();

            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.HORIZONTAL);
            item.setGravity(Gravity.CENTER_VERTICAL);
            item.setPadding(dp(10), dp(8), dp(10), dp(8));

            ImageView icon = new ImageView(this);
            icon.setImageDrawable(info.loadIcon(pm));

            item.addView(icon,
                new LinearLayout.LayoutParams(dp(42), dp(42))
            );

            TextView name = text(appName, 17);
            name.setGravity(Gravity.CENTER_VERTICAL);
            name.setPadding(dp(15), 0, 0, 0);

            item.addView(name,
                new LinearLayout.LayoutParams(0, dp(48), 1)
            );

            item.setOnClickListener(v -> {
                Intent launch = pm.getLaunchIntentForPackage(
                    info.activityInfo.packageName
                );

                if (launch != null) {
                    startActivity(launch);
                }
            });

            apps.addView(item);
        }
    }
}
