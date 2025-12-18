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
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.CompoundButton;
import android.os.Handler;

public class block_account extends Activity {
    private boolean ThemeStatus;
    private ImageView   close_page;
    private RadioGroup radio_group;    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
           ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.block_account);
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
           
     radio_group = findViewById(R.id.radio_group);
   
     
     RadioButton check_3 = findViewById(R.id.check_3);
     EditText others = findViewById(R.id.others);

     check_3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        others.setVisibility(isChecked ? View.VISIBLE : View.GONE);
    }
    });

      changeTheme();     
           
    }
       
private void ChangeRadioTextColor(){
for (int i = 0; i < radio_group.getChildCount(); i++) {
    RadioButton radioButton = (RadioButton) radio_group.getChildAt(i);
    radioButton.setTextColor(Color.WHITE);
}
  
 }
 
 private void OriginalRadioGroupTextColor(){
  for (int i = 0; i < radio_group.getChildCount(); i++) {
    RadioButton radioButton = (RadioButton) radio_group.getChildAt(i);
    radioButton.setTextColor(Color.BLACK);
}
  
 }
    
    
       private void changeTheme(){
       if(ThemeStatus){
       ChangeRadioTextColor();  
       close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);
       OriginalRadioGroupTextColor();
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