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
import android.os.Handler;
import android.view.ViewGroup;

public class profile_action extends Activity {
    private boolean ThemeStatus; 
    private ImageView   close_page;
    private LinearLayout AllLinearLayout;       
    @Override
    protected void onCreate(Bundle savedInstanceState) {
           ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile_action);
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
           
     LinearLayout account_limit = findViewById(R.id.account_limit);
     account_limit.setOnClickListener(new View.OnClickListener(){
     @Override
     public void onClick(View v){
            Intent LimitIntent = new Intent(profile_action.this, account_limit.class);
            startActivity(LimitIntent);
     }        
     });          
           
           
     LinearLayout acct_statement = findViewById(R.id.acct_statement); 
           
       acct_statement.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
              Intent statementIntent = new Intent(profile_action.this, account_statement.class);
              startActivity(statementIntent);
       }      
       });  
           
           
      LinearLayout block_btn = findViewById(R.id.block_btn); 
           
       block_btn.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
              Intent blockIntent = new Intent(profile_action.this, block_account.class);
              startActivity(blockIntent);
       }      
       });
             
      LinearLayout profile = findViewById(R.id.profile); 
           
       profile.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
              Intent profileIntent = new Intent(profile_action.this, edit_profile.class);
              startActivity(profileIntent);
       }      
       }); 
           
    
           LinearLayout request = findViewById(R.id.request); 
           
       request.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
              Intent requestIntent = new Intent(profile_action.this, request_card.class);
              startActivity(requestIntent);
       }      
       });   
        
     LinearLayout history = findViewById(R.id.history);
        history.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
              Intent requestIntent = new Intent(profile_action.this, login_history.class);
              startActivity(requestIntent);
       }      
       });      
           
         ThemeStatus = ThemeManager.CurrentStatus;
      AllLinearLayout= findViewById(R.id.AllLinearLayout);
     ChangeAllTheme();
}//END OF ONCREATE//
    
    private void ChangeAllTheme(){
    if(ThemeStatus){
        ChangeImageTheme(AllLinearLayout);
        close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
        setBackgroundToAllLinearLayouts();
    }else{
        OriginalTheme(AllLinearLayout);
        close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);
        removeBackgroundFromAllLinearLayouts();
    }
}
    
    
  private void ChangeImageTheme(View view) {
    if (view instanceof ImageView) {
        ImageView imageView = (ImageView) view;
        imageView.setColorFilter(Color.WHITE);
    } else if (view instanceof ViewGroup) {
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            ChangeImageTheme(viewGroup.getChildAt(i));
        }
    }
}

private void OriginalTheme(View view) {
    if (view instanceof ImageView) {
        ImageView imageView = (ImageView) view;
        imageView.setColorFilter(Color.BLACK);
    } else if (view instanceof ViewGroup) {
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            OriginalTheme(viewGroup.getChildAt(i));
        }
    }
}
    
    public void setBackgroundToAllLinearLayouts() {
    for (int i = 0; i < AllLinearLayout.getChildCount(); i++) {
        View child = AllLinearLayout.getChildAt(i);
        if (child instanceof LinearLayout) {
            child.setBackgroundResource(R.drawable.elevation_border);
        }
    }
}

public void removeBackgroundFromAllLinearLayouts() {
    for (int i = 0; i < AllLinearLayout.getChildCount(); i++) {
        View child = AllLinearLayout.getChildAt(i);
        if (child instanceof LinearLayout) {
            child.setBackgroundResource(0);
            child.setBackgroundColor(getResources().getColor(R.color.white_stain));
        }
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
        ChangeAllTheme();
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