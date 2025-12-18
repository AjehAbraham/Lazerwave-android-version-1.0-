package com.Lazerwave.myApp;

import android.content.Context;
import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Configuration;


public class ThemeManager {
    private static int currentTheme = -1;
    public static boolean CurrentStatus;
    public static void setTheme(Activity activity) {
        SharedPreferences sharedPreferences = activity.getSharedPreferences("Theme", Context.MODE_PRIVATE);
        String themeMode = sharedPreferences.getString("Mode", "System_Default");
        int theme = getTheme(themeMode, activity);

        activity.setTheme(theme);
        currentTheme = theme;
    }

    public static boolean shouldRecreate(Activity activity) {
        SharedPreferences sharedPreferences = activity.getSharedPreferences("Theme", Context.MODE_PRIVATE);
        String themeMode = sharedPreferences.getString("Mode", "System_Default");
        int theme = getTheme(themeMode, activity);

        return currentTheme != theme;
    }

    private static int getTheme(String themeMode, Activity activity) {
        if (themeMode.equals("Dark Mode")) {
            CurrentStatus  = true;
            return R.style.AppTheme_Dark;
        } else if (themeMode.equals("Light Mode")) {
            CurrentStatus  = false;
            return R.style.AppTheme_Light;
        } else {
            int currentNightMode = activity.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
            switch (currentNightMode) {
                case Configuration.UI_MODE_NIGHT_NO:
                   CurrentStatus  = false;
                    return R.style.AppTheme_Light;
                case Configuration.UI_MODE_NIGHT_YES:
                    CurrentStatus  = true;
                    return R.style.AppTheme_Dark;
                default:
                 CurrentStatus  = false;
                  return R.style.AppTheme_Light;
            }
        }
    }
}
