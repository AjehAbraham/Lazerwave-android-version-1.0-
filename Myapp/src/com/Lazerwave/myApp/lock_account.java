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
import android.graphics.Color;
import android.widget.ImageView;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.RadioGroup;
import android.widget.RadioButton;

public class lock_account extends Activity {
    private ImageView close_page;
    private boolean ThemeStatus; 
    private RadioGroup radioGroup ; 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
          ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lock_account);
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
          
     radioGroup = findViewById(R.id.radioGroup);
     changeTheme();

}
 
 private void ChangeRadioTextColor(){
for (int i = 0; i < radioGroup.getChildCount(); i++) {
    RadioButton radioButton = (RadioButton) radioGroup.getChildAt(i);
    radioButton.setTextColor(Color.WHITE);
}
  
 }
 
 private void OriginalRadioGroupTextColor(){
  for (int i = 0; i < radioGroup.getChildCount(); i++) {
    RadioButton radioButton = (RadioButton) radioGroup.getChildAt(i);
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