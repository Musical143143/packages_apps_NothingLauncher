package com.nothing.launcher;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class LauncherActivity extends Activity {

    private GridView homeGrid;
    private GridView dockGrid;
    private HomeAdapter homeAdapter;
    private HomeAdapter dockAdapter;
    private TextView clockView, dateView;
    private ImageView drawerHandle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_launcher);

        clockView = findViewById(R.id.clock_view);
        dateView = findViewById(R.id.date_view);
        homeGrid = findViewById(R.id.home_grid);
        dockGrid = findViewById(R.id.dock_grid);
        drawerHandle = findViewById(R.id.drawer_handle);

        updateTime();

        List<AppItem> allApps = AppLoader.loadAllApps(this);
        List<AppItem> homeApps = AppLoader.pickHomeApps(allApps, 16); // top 16 for home grid
        List<AppItem> dockApps = AppLoader.pickHomeApps(allApps, 4);  // first 4 for dock

        homeAdapter = new HomeAdapter(this, homeApps);
        dockAdapter = new HomeAdapter(this, dockApps);

        homeGrid.setAdapter(homeAdapter);
        dockGrid.setAdapter(dockAdapter);

        drawerHandle.setOnClickListener(v -> {
            Intent i = new Intent(LauncherActivity.this, DrawerActivity.class);
            startActivity(i);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        // Tap on empty home (background) to refresh time/icons if needed
        View root = findViewById(R.id.home_root);
        root.setOnClickListener(v -> updateTime());
    }

    private void updateTime() {
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEE, dd MMM", Locale.getDefault());
        Date now = new Date();
        clockView.setText(timeFormat.format(now));
        dateView.setText(dateFormat.format(now));
    }
}
