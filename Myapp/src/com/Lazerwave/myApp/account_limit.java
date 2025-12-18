package com.Lazerwave.myApp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.widget.ImageView;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;

public class account_limit extends Activity {
        private boolean ThemeStatus;
        private ImageView   close_page;     
    @Override
    protected void onCreate(Bundle savedInstanceState) {
           ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.account_limit);
           ThemeStatus = ThemeManager.CurrentStatus;
         //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

       Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
       
        close_page = findViewById(R.id.close_page);
      close_page.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          finish();
          
      }       
      });
           
       ImageView tier_1 = findViewById(R.id.tier_1);
         tier_1.setColorFilter(Color.parseColor("#FFFFFF"),PorterDuff.Mode.SRC_IN);
       ImageView tier_2 = findViewById(R.id.tier_2);
         tier_2.setColorFilter(Color.parseColor("#FFFFFF"),PorterDuff.Mode.SRC_IN);
        ImageView tier_3 = findViewById(R.id.tier_3);
       tier_3.setColorFilter(Color.parseColor("#FFFFFF"),PorterDuff.Mode.SRC_IN);
           
           
          changeTheme();     
           
    }
       
     private void changeTheme(){
       if(ThemeStatus){
   close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);

        }
        
    }   
         @Override
    protected void onResume() {
    super.onResume();
          ThemeManager.setTheme(this);
    if (ThemeManager.CurrentStatus != ThemeStatus) {
        ThemeStatus = ThemeManager.CurrentStatus;
        recreate();
    } else {
        ThemeStatus = ThemeManager.CurrentStatus;
        changeTheme();
    }
    SessionVerifier verifier = new SessionVerifier(this);
     if (verifier.verifySession()) {
    //DO NOTHING
     }else{
    Intent intent = new Intent(this, MainActivity.class);
    startActivity(intent);
     }
       session_checker checker = new session_checker(this);
        checker.checkSession();
   }
       
private boolean doubleBackToExitPressedOnce = false;

@Override
public void onBackPressed() {
    if (doubleBackToExitPressedOnce) {
        finishAffinity();
        return;
    }

    this.doubleBackToExitPressedOnce = true;
    CustomToast.show(this, "Press back again to exit");

    new Handler().postDelayed(new Runnable() {
        @Override
        public void run() {
            doubleBackToExitPressedOnce = false;
        }
    }, 2000); 
}

       
       
}