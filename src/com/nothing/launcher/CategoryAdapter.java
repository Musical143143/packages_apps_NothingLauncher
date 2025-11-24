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

import java.util.ArrayList;
import java.util.List;

public class CategoryAdapter extends BaseAdapter {

    private final Context mContext;
    private final List<AppCategory> originalCategories;
    private List<AppCategory> filteredCategories;

    public CategoryAdapter(Context ctx, List<AppCategory> categories) {
        mContext = ctx;
        originalCategories = categories;
        filteredCategories = new ArrayList<>(categories);
    }

    @Override
    public int getCount() {
        return filteredCategories.size();
    }

    @Override
    public Object getItem(int position) {
        return filteredCategories.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    private static class ViewHolder {
        TextView title;
        ImageView big1, big2, small1, small2, small3, small4;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder h;
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext)
                    .inflate(R.layout.item_category_card, parent, false);
            h = new ViewHolder();
            h.title  = convertView.findViewById(R.id.category_title);
            h.big1   = convertView.findViewById(R.id.big_icon_1);
            h.big2   = convertView.findViewById(R.id.big_icon_2);
            h.small1 = convertView.findViewById(R.id.small_icon_1);
            h.small2 = convertView.findViewById(R.id.small_icon_2);
            h.small3 = convertView.findViewById(R.id.small_icon_3);
            h.small4 = convertView.findViewById(R.id.small_icon_4);
            convertView.setTag(h);
        } else {
            h = (ViewHolder) convertView.getTag();
        }

        AppCategory cat = filteredCategories.get(position);
        h.title.setText(cat.name);

        ImageView[] all = { h.big1, h.big2, h.small1, h.small2, h.small3, h.small4 };
        for (ImageView iv : all) {
            iv.setVisibility(View.INVISIBLE);
            iv.setOnClickListener(null);
        }

        int index = 0;
        for (final AppItem app : cat.apps) {
            if (index >= all.length) break;
            ImageView target = all[index];
            target.setVisibility(View.VISIBLE);
            target.setImageDrawable(app.icon);
            target.setOnClickListener(v -> launchApp(app));
            index++;
        }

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

    public void filter(String query) {
        query = query == null ? "" : query.trim().toLowerCase();
        if (query.isEmpty()) {
            filteredCategories = new ArrayList<>(originalCategories);
        } else {
            List<AppCategory> out = new ArrayList<>();
            for (AppCategory cat : originalCategories) {
                List<AppItem> matches = new ArrayList<>();
                for (AppItem app : cat.apps) {
                    if (app.label.toLowerCase().contains(query)) {
                        matches.add(app);
                    }
                }
                if (!matches.isEmpty()) {
                    out.add(new AppCategory(cat.name, matches));
                }
            }
            filteredCategories = out;
        }
        notifyDataSetChanged();
    }
}
