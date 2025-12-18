package com.Lazerwave.myApp;

import android.app.Activity;
import android.os.Bundle;
import android.app.ActionBar;
import android.view.Window;
import android.view.WindowManager;
import android.view.View;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.BitmapFactory;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.FrameLayout;


import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AccelerateInterpolator;

import org.json.JSONObject;
import android.animation.ObjectAnimator;
import android.os.Handler;

public class transaction_status extends Activity{
    private boolean ThemeStatus;
    
    @Override 
    protected void onCreate(Bundle SavedInstanceState){
     ThemeManager.setTheme(this);
     super.onCreate(SavedInstanceState); 
     setContentView(R.layout.transaction_status);        
     ThemeStatus = ThemeManager.CurrentStatus;
     ActionBar actionBar = getActionBar();
     actionBar.hide();        
     Window window = getWindow();  
     window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);  
     window.setStatusBarColor(getResources().getColor(R.color.navy_blue));    
         
     //profile.class    
     // ImageView report = findViewById(R.id.report);
     // report.setColorFilter(getResources().getColor(R.color.navy_blue),PorterDuff.Mode.SRC_IN);        
      
      View view = findViewById(R.id.viewLoad);
      
      Animation animation = new AlphaAnimation(0, 1);
      animation.setInterpolator(new AccelerateDecelerateInterpolator());
      animation.setDuration(1000); 
      animation.setRepeatMode(Animation.REVERSE);
      animation.setRepeatCount(Animation.INFINITE);
      view.startAnimation(animation);
      
     
     TextView share_reciept = findViewById(R.id.share_reciept);   
     TextView view_reciept = findViewById(R.id.view_reciept); 
     
     Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.download);
     Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, 50, 50, false);
     Drawable drawable = new BitmapDrawable(getResources(), scaledBitmap);
     share_reciept.setCompoundDrawablesWithIntrinsicBounds(drawable, null, null, null);
 
     Bitmap bitmapX = BitmapFactory.decodeResource(getResources(), R.drawable.receipt_long);
     Bitmap scaledBitmapX = Bitmap.createScaledBitmap(bitmapX, 50, 50, false);
     Drawable drawableX = new BitmapDrawable(getResources(), scaledBitmapX);
     view_reciept.setCompoundDrawablesWithIntrinsicBounds(drawableX, null, null, null);
     
     Button status_btn= findViewById(R.id.status_btn);
     status_btn.setOnClickListener(new View.OnClickListener(){
     @Override
     public void onClick(View v){
      dashboard_home.Refresh = true;
      finish();
     } 
      
     });
     CheckIntent();
          LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
           loader_view = findViewById(R.id.loader_view);
           LoaderFrameLayout.setVisibility(View.VISIBLE);
           ObjectAnimator animationX = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
           animationX.setDuration(1100);
           animationX.setRepeatCount(ObjectAnimator.INFINITE);    
           animationX.start();
        
    }
    
    
    private String TransactionID;
    private String Amount,Status,Type;
    private void CheckIntent(){
     if(getIntent().hasExtra("Transaction_id")){
      TransactionID = getIntent().getStringExtra("Transaction_id");
      SendRequest();
     }
     
    }
    
    
    private TextView status_text,amount_text,type_text;
    private FrameLayout LoaderFrameLayout;
    private View loader_view;
    private void SendRequest(){
    //TextView error_text = findViewById(R.id.error_text); 
     
    fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/verify_transaction.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("transaction_id",TransactionID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
     LoaderFrameLayout.setVisibility(View.GONE);
       try {
          JSONObject jsonObjects = new JSONObject(response);
             
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
          LinearLayout MainLayout = findViewById(R.id.MainLayout);
           MainLayout.setVisibility(View.VISIBLE);  
             Amount = "₦" + jsonObjects.getString("Amount") + ".00";
             Status = jsonObjects.getString("Status_remark");
             Type   = jsonObjects.getString("Type");
 
             status_text = findViewById(R.id.status_text);
             amount_text = findViewById(R.id.amount_text);
             type_text  = findViewById(R.id.type_text);
             
             status_text.setText("Transaction " + Status);
             amount_text.setText(Amount);
             type_text.setText(Type + " " + Status); 
             
             
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
             
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(transaction_status.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
  CustomToast.show(transaction_status.this, " " + response);
            }
        } catch (Exception e) {
     CustomToast.show(transaction_status.this, " " + response + e.getMessage());
        }
    }

    @Override
    public void onFailure(String error) {
    CustomToast.show(transaction_status.this, " " + error);
    LoaderFrameLayout.setVisibility(View.GONE);        

    }
});  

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
       // changeTheme();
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