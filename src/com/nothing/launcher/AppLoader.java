private static String getCategoryName(ApplicationInfo info) {

    // NOTE:
    // Many category constants do NOT exist on older Android versions.
    // So we will use package detection + fallback.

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

    // Entertainment / Media
    if (pkg.contains("video") ||
        pkg.contains("youtube") ||
        pkg.contains("netflix") ||
        pkg.contains("spotify") ||
        pkg.contains("music") ||
        pkg.contains("primevideo")) {
        return "Entertainment";
    }

    // Business / Productivity
    if (pkg.contains("office") ||
        pkg.contains("doc") ||
        pkg.contains("sheet") ||
        pkg.contains("pdf") ||
        pkg.contains("calendar") ||
        pkg.contains("drive")) {
        return "Business";
    }

    // Travel / Maps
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
        pkg.contains("phonepe")) {
        return "Finance";
    }

    // Lifestyle / Health
    if (pkg.contains("health") ||
        pkg.contains("fitness") ||
        pkg.contains("food") ||
        pkg.contains("shopping")) {
        return "Lifestyle";
    }

    // Communication
    if (pkg.contains("message") ||
        pkg.contains("dialer") ||
        pkg.contains("contacts") ||
        pkg.contains("call")) {
        return "Communication";
    }

    // Default
    return "Utilities";
}
