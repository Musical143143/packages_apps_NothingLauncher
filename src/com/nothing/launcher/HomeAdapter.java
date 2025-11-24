package com.nothing.launcher;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class HomeAdapter extends BaseAdapter {

    private final Context mContext;
    private final List<AppItem> apps;

    public HomeAdapter(Context ctx, List<AppItem> list) {
        mContext = ctx;
        apps = list;
    }

    @Override
    public int getCount() {
        return apps.size();
    }

    @Override
    public Object getItem(int position) {
        return apps.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        ImageView icon;
        TextView label;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder h;
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext)
                    .inflate(R.layout.item_home_icon, parent, false);
            h = new ViewHolder();
            h.icon = convertView.findViewById(R.id.app_icon);
            h.label = convertView.findViewById(R.id.app_label);
            convertView.setTag(h);
        } else {
            h = (ViewHolder) convertView.getTag();
        }

        AppItem item = apps.get(position);
        h.icon.setImageDrawable(item.icon);
        h.label.setText(item.label);

        convertView.setOnClickListener(v -> launchApp(item));

        return convertView;
    }

    private void launchApp(AppItem app) {
        PackageManager pm = mContext.getPackageManager();
        Intent launch = pm.getLaunchIntentForPackage(app.packageName);
        if (launch != null) {
            launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            mContext.startActivity(launch);
        }
    }
}
