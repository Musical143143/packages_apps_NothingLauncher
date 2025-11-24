package com.nothing.launcher;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AppLoader {

    public static List<AppItem> loadAllApps(Context ctx) {
        PackageManager pm = ctx.getPackageManager();
        List<ApplicationInfo> infos =
                pm.getInstalledApplications(PackageManager.GET_META_DATA);

        List<AppItem> list = new ArrayList<>();
        for (ApplicationInfo info : infos) {
            // Skip some system stuff if you want; now keep all
            String label = info.loadLabel(pm).toString();
            list.add(new AppItem(label, info.packageName, info.loadIcon(pm)));
        }
        return list;
    }

    public static List<AppItem> pickHomeApps(List<AppItem> all, int maxCount) {
        List<AppItem> out = new ArrayList<>();
        int count = 0;
        for (AppItem item : all) {
            if (count >= maxCount) break;
            out.add(item);
            count++;
        }
        return out;
    }

    public static List<AppCategory> loadCategories(Context ctx) {
        PackageManager pm = ctx.getPackageManager();
        List<ApplicationInfo> infos =
                pm.getInstalledApplications(PackageManager.GET_META_DATA);

        Map<String, List<AppItem>> map = new LinkedHashMap<>();

        for (ApplicationInfo info : infos) {
            String categoryName = getCategoryName(info);

            List<AppItem> list = map.get(categoryName);
            if (list == null) {
                list = new ArrayList<>();
                map.put(categoryName, list);
            }

            String label = info.loadLabel(pm).toString();
            list.add(new AppItem(label, info.packageName, info.loadIcon(pm)));
        }

        List<AppCategory> result = new ArrayList<>();
        for (Map.Entry<String, List<AppItem>> e : map.entrySet()) {
            result.add(new AppCategory(e.getKey(), e.getValue()));
        }
        return result;
    }

    private static String getCategoryName(ApplicationInfo info) {
        switch (info.category) {
            case ApplicationInfo.CATEGORY_SOCIAL:
                return "Social";
            case ApplicationInfo.CATEGORY_GAME:
                return "Games";
            case ApplicationInfo.CATEGORY_PRODUCTIVITY:
                return "Business";
            case ApplicationInfo.CATEGORY_MAPS:
                return "Travel";
            case ApplicationInfo.CATEGORY_VIDEO:
            case ApplicationInfo.CATEGORY_AUDIO:
                return "Entertainment";
            case ApplicationInfo.CATEGORY_IMAGE:
                return "Multimedia Tools";
            case ApplicationInfo.CATEGORY_NEWS:
                return "News";
            case ApplicationInfo.CATEGORY_FINANCE:
                return "Finance";
            case ApplicationInfo.CATEGORY_HEALTH:
                return "Lifestyle";
            case ApplicationInfo.CATEGORY_COMMUNICATION:
                return "Communication";
            case ApplicationInfo.CATEGORY_UNDEFINED:
            default:
                return "Utilities";
        }
    }
}
