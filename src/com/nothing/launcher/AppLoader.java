package com.nothing.launcher;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AppLoader {

    // Load all installed apps
    public static List<AppItem> loadAllApps(Context ctx) {
        PackageManager pm = ctx.getPackageManager();
        List<ApplicationInfo> infos =
                pm.getInstalledApplications(PackageManager.GET_META_DATA);

        List<AppItem> list = new ArrayList<>();

        for (ApplicationInfo info : infos) {
            String label = info.loadLabel(pm).toString();
            list.add(new AppItem(label, info.packageName, info.loadIcon(pm)));
        }

        return list;
    }

    // Pick X apps for home or dock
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

    // Load categories for drawer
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

    // Category detection (safe for all ROMs)
    private static String getCategoryName(ApplicationInfo info) {

        String pkg = info.packageName.toLowerCase();

        // Social
        if (pkg.contains("instagram") ||
            pkg.contains("whatsapp") ||
            pkg.contains("facebook") ||
            pkg.contains("snapchat") ||
            pkg.contains("telegram")) {
            return "Social";
        }

        // Games
        if (pkg.contains("game") ||
            pkg.contains("pubg") ||
            pkg.contains("freefire") ||
            pkg.contains("ludo") ||
            pkg.contains("coc") ||
            pkg.contains("fortnite")) {
            return "Games";
        }

        // Entertainment
        if (pkg.contains("youtube") ||
            pkg.contains("netflix") ||
            pkg.contains("spotify") ||
            pkg.contains("hotstar") ||
            pkg.contains("music") ||
            pkg.contains("video")) {
            return "Entertainment";
        }

        // Business
        if (pkg.contains("office") ||
            pkg.contains("doc") ||
            pkg.contains("pdf") ||
            pkg.contains("drive") ||
            pkg.contains("calendar") ||
            pkg.contains("sheet")) {
            return "Business";
        }

        // Travel
        if (pkg.contains("maps") ||
            pkg.contains("ola") ||
            pkg.contains("uber") ||
            pkg.contains("train") ||
            pkg.contains("bus")) {
            return "Travel";
        }

        // Finance
        if (pkg.contains("bank") ||
            pkg.contains("paytm") ||
            pkg.contains("gpay") ||
            pkg.contains("phonepe") ||
            pkg.contains("upi")) {
            return "Finance";
        }

        // Lifestyle
        if (pkg.contains("health") ||
            pkg.contains("fitness") ||
            pkg.contains("food") ||
            pkg.contains("shopping") ||
            pkg.contains("beauty")) {
            return "Lifestyle";
        }

        // Communication
        if (pkg.contains("message") ||
            pkg.contains("dialer") ||
            pkg.contains("contacts") ||
            pkg.contains("call") ||
            pkg.contains("sms")) {
            return "Communication";
        }

        // Default
        return "Utilities";
    }

    // Suggested apps (simple)
    public static List<AppItem> getSuggestedApps(Context ctx) {
        List<AppItem> apps = loadAllApps(ctx);
        List<AppItem> out = new ArrayList<>();

        int count = 0;

        for (AppItem app : apps) {
            if (count >= 6) break;
            out.add(app);
            count++;
        }

        return out;
    }

} 
