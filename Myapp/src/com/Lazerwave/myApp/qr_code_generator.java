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
import android.app.ActionBar;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import org.json.JSONObject;
import org.json.JSONArray;
import android.view.Gravity;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.animation.Animator;
import android.animation.ObjectAnimator;


import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.Exception;





public class qr_code_generator extends Activity {
    private boolean ThemeStatus;
    private ImageView close_page;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.qr_code);
        ThemeStatus = ThemeManager.CurrentStatus;
       //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

         Window window = getWindow();
         window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
         window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
     
      close_page = findViewById(R.id.close_page);
      close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);       
      close_page.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          finish();
          
      }       
      });  
             
    ImageView closePromt = findViewById(R.id.closePromt);
    LinearLayout amountPromt = findViewById(R.id.amountPromt);
    TextView openPrompt = findViewById(R.id.openPrompt);  
        closePromt.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
       amountPromt.setVisibility(View.GONE);    
       }    
        });
        
    openPrompt.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
       amountPromt.setVisibility(View.VISIBLE);    
       }    
        });   
        
    } 
    

    
    private void changeTheme(){
       if(ThemeStatus){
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
      //changeTheme();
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
        
      //changeTheme();

    
   }
    
   /* private boolean doubleBackToExitPressedOnce = false;

@Override
public void onBackPressed() {
    if (doubleBackToExitPressedOnce) {
        finish();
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
   */          
             
             
             
    }            