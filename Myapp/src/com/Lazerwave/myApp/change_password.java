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
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.widget.ImageView;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.PorterDuff;

public class change_password extends Activity {
    private ImageView close_page;
    private boolean ThemeStatus;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.change_password_activity);
                //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ThemeStatus = ThemeManager.CurrentStatus;
        ActionBar actionBar = getActionBar();
        actionBar.hide();

       Window window = getWindow();
       window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
       window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
       getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        
    close_page = findViewById(R.id.close_page);
      close_page.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          finish();
          
      }       
      });  
        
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