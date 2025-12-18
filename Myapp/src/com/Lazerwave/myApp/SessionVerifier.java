package com.Lazerwave.myApp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class SessionVerifier {
    private Context context;

    public SessionVerifier(Context context) {
        this.context = context;
    }

    public boolean verifySession() {
        SharedPreferences UserDetails = context.getSharedPreferences("Session", Context.MODE_PRIVATE);
        boolean Check_string = true;
        String[] keys = {"Surname", "First_name", "Email", "Country", "Gender", "Last_name", "SessionID", "Date","UserID", "Acct_no", "Acct_bal"};

        for (String key : keys) {
            if (!UserDetails.contains(key)) {
                Check_string = false;
                break;
            }
        }

        

        if (Check_string) {
            return true;
        } else {
            SharedPreferences.Editor editor = UserDetails.edit();
            editor.clear();
            editor.apply();
            return false;
        }
    }

    public void navigateToDashboard() {
        Intent intent = new Intent(context, dashboard_home.class);
        context.startActivity(intent);
    }
}