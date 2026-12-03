
package com.rna.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import java.util.List;

public class MainActivity extends Activity {

    LinearLayout root;
    boolean iosMode = false;

    int backgroundColor = Color.rgb(15, 17, 32);
    int accentColor = Color.rgb(145, 100, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private int dp(int value) {
        return (int)(value *
            getResources().getDisplayMetrics().density);
    }

    private TextView makeText(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private GradientDrawable rounded(int color) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(dp(22));
        return shape;
    }

    private void showHome() {

        backgroundColor = iosMode
            ? Color.rgb(20, 24, 38)
            : Color.rgb(15, 17, 32);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(25), dp(18), dp(15));
        root.setBackgroundColor(backgroundColor);

        setContentView(root);

        TextView logo = makeText("✦ RNA LAUNCHER", 23);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setTextColor(accentColor);

        root.addView(logo);

        TextView clock = makeText("9:41", 52);
        clock.setTypeface(null, Typeface.BOLD);
        clock.setPadding(0, dp(35), 0, 0);

        root.addView(clock);

        root.addView(makeText(
            "Your Phone. Your Style.", 14
        ));

        Button switchButton = new Button(this);

        switchButton.setText(
            iosMode ? "ANDROID MODE" : "iOS STYLE MODE"
        );

        root.addView(switchButton);

        switchButton.setOnClickListener(v -> {
            iosMode = !iosMode;
            showHome();
        });

        TextView heading = makeText(
            "YOUR APPLICATIONS", 17
        );

        heading.setPadding(0, dp(20), 0, dp(12));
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

        TextView footer = makeText(
            iosMode
                ? "RNA • iOS Inspired"
                : "RNA • Android Launcher",
            13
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

            String appName =
                info.loadLabel(pm).toString();

            LinearLayout item = new LinearLayout(this);

            item.setOrientation(
                LinearLayout.HORIZONTAL
            );

            item.setGravity(Gravity.CENTER_VERTICAL);
            item.setPadding(
                dp(12), dp(8), dp(12), dp(8)
            );

            item.setBackground(rounded(
                Color.rgb(38, 40, 58)
            ));

            LinearLayout.LayoutParams itemParams =
                new LinearLayout.LayoutParams(
                    -1, dp(62)
                );

            itemParams.setMargins(
                0, dp(5), 0, dp(5)
            );

            ImageView icon = new ImageView(this);

            icon.setImageDrawable(
                info.loadIcon(pm)
            );

            item.addView(icon,
                new LinearLayout.LayoutParams(
                    dp(42), dp(42)
                )
            );

            TextView name = makeText(appName, 16);

            name.setGravity(Gravity.CENTER_VERTICAL);
            name.setPadding(dp(15), 0, 0, 0);

            item.addView(name,
                new LinearLayout.LayoutParams(
                    0, -1, 1
                )
            );

            item.setOnClickListener(v -> {

                Intent launch =
                    pm.getLaunchIntentForPackage(
                        info.activityInfo.packageName
                    );

                if (launch != null) {
                    startActivity(launch);
                }
            });

            apps.addView(item, itemParams);
        }
    }
}
