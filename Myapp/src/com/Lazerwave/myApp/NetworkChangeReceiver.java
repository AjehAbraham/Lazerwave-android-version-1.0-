package com.Lazerwave.myApp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.content.SharedPreferences;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;

public class NetworkChangeReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (!isConnected(context)) {
            CustomToast.show(context, "No internet connection");
        } else {
            if (isWifiConnected(context)) {
                CustomToast.show(context, "Connected to WiFi");
            } else if (isMobileDataConnected(context)) {
                CustomToast.show(context, "Connected to mobile data");
            }
        }
    }

    public static boolean isConnected(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        return activeNetwork != null && activeNetwork.isConnected();
    }

    public static boolean isWifiConnected(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            NetworkCapabilities capabilities = cm.getNetworkCapabilities(cm.getActiveNetwork());
            return capabilities != null && capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI);
        } else {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.getType() == ConnectivityManager.TYPE_WIFI;
        }
    }

    public static boolean isMobileDataConnected(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            NetworkCapabilities capabilities = cm.getNetworkCapabilities(cm.getActiveNetwork());
            return capabilities != null && capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR);
        } else {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.getType() == ConnectivityManager.TYPE_MOBILE;
        }
    }

    public static String getConnectedSSID(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
        if (wifiManager != null) {
            WifiInfo wifiInfo = wifiManager.getConnectionInfo();
            if (wifiInfo != null) {
                return wifiInfo.getSSID().replaceAll("\"", "");
            }
        }
        return null;
    }

    public static boolean isLastConnectedSame(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("Wifi_state", Context.MODE_PRIVATE);
        String lastConnectedSSID = prefs.getString("last_connected_ssid", "");
        String currentSSID = getConnectedSSID(context);
        return currentSSID != null && lastConnectedSSID.equals(currentSSID);
    }

    public static void saveLastConnectedSSID(Context context, String ssid) {
        SharedPreferences prefs = context.getSharedPreferences("Wifi_state", Context.MODE_PRIVATE);
        prefs.edit().putString("last_connected_ssid", ssid).apply();
    }

/* ACCESSING THE VARUABLES //
 * // Check internet connection
boolean isConnected = NetworkChangeReceiver.isConnected(this);

// Check mobile data connection
boolean isMobileData = NetworkChangeReceiver.isMobileDataConnected(this);

// Check WiFi connection
boolean isWifi = NetworkChangeReceiver.isWifiConnected(this);

// Get current WiFi SSID
String currentSSID = NetworkChangeReceiver.getConnectedSSID(this);

// Get last connected WiFi SSID
String lastSSID = NetworkChangeReceiver.getLastConnectedSSID(this);

// Check if last connected WiFi is the same as current one
boolean isSame = NetworkChangeReceiver.isLastConnectedSame(this);
 */

}