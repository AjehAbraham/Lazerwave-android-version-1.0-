package com.Lazerwave.myApp;

import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;

public class fragment_inflater {

    public static void displayFragment(Activity activity, int containerId, Class<? extends android.app.Fragment> fragmentClass) {
        try {
            android.app.Fragment fragment = fragmentClass.newInstance();
            FragmentManager fragmentManager = activity.getFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.replace(containerId, fragment);
            fragmentTransaction.commit();
        } catch (InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}