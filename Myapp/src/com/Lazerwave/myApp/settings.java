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
import android.widget.LinearLayout;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.content.ActivityNotFoundException;
import android.os.Handler;
import android.view.ViewGroup;
import org.json.JSONObject;


public class settings extends Activity {

    private Button button;
    private TextView textView,theme_text;
    private boolean ThemeStatus;
    private  LinearLayout  AllLinearLayout;
    private ImageView   close_page;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings_activity);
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
          
    LinearLayout   theme = findViewById(R.id.theme);
      theme.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          Intent ThemeIntent = new Intent(settings.this, theme_selector.class);
            startActivity(ThemeIntent);
          
      }       
      });        
         theme_text = findViewById(R.id.theme_text);
    
    SharedPreferences   ModePrefrence = getSharedPreferences("Theme",MODE_PRIVATE);
       String Mode = ModePrefrence.getString("Mode",null);
       TextView  theme_text  = findViewById(R.id.theme_text);
          if(Mode != null){
        theme_text.setText(Mode);
          }else{
                theme_text.setText("System Default");
          }
          
  LinearLayout   password_btn = findViewById(R.id.password_btn);
      password_btn.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          Intent passwordIntent = new Intent(settings.this, change_password.class);
            startActivity(passwordIntent);
          
      }       
      });
          
          
      LinearLayout   transaction_btn = findViewById(R.id.transaction_btn);
      transaction_btn.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          Intent transactionIntent = new Intent(settings.this, change_transaction_pin.class);
            startActivity(transactionIntent);
          
      }       
      }); 
          
    
    LinearLayout   lock_btn = findViewById(R.id.lock_btn);
      lock_btn.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          Intent lockIntent = new Intent(settings.this, lock_account.class);
            startActivity(lockIntent);
          
      }       
      });
        
          
    LinearLayout   sms_btn = findViewById(R.id.sms_btn);
      sms_btn.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          Intent smsIntent = new Intent(settings.this, sms_setting.class);
            startActivity(smsIntent);
          
      }       
      });          
        
       String packageName = "com.Lazerwave.myApp";
        String playStoreUri = "https:";
        
      LinearLayout invite_btn = findViewById(R.id.invite_btn);
        
        invite_btn.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick(View v){
            
          Intent InviteIntent = new Intent(Intent.ACTION_SEND);
           InviteIntent.setType("text/plain");
           InviteIntent.putExtra(Intent.EXTRA_TEXT, "Create a Lazerwave account today and send money seamlessly with family and friends and enjoy real time bonus,free transfer and cash back on airtime and data bonus " 
          +  playStoreUri + "//play.google.com/store/apps/details?id=" + packageName);
            startActivity(Intent.createChooser(InviteIntent,"Share app link"));
        }           
        });
        
    LinearLayout rate_btn = findViewById(R.id.rate_btn);
        
    rate_btn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        
        try {
            Intent rateUsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(playStoreUri));
            rateUsIntent.setPackage(playStoreUri +"//play.google.com/store/apps/details?id=" + packageName);
              startActivity(rateUsIntent);
      /*  try {
            Intent rateUsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(playStoreUri));
            rateUsIntent.setPackage("com.android.vending");
            startActivity(rateUsIntent);*/
        } catch (ActivityNotFoundException e) {
            Intent rateUsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(playStoreUri));
            startActivity(rateUsIntent);
        }
    }
});

   button = findViewById(R.id.logOut_btn);
   button.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        logout();
    }
});
        
        
        //NAVIGATIOJ BUTTONS FUCNTIONS//
    ImageView nav_cards = findViewById(R.id.nav_cards);
     ImageView sendBtn = findViewById(R.id.nav_send);
        ImageView settingBtn = findViewById(R.id.nav_setting);
        ImageView profileBtn = findViewById(R.id.nav_profile);
         ImageView homeBtn = findViewById(R.id.nav_home);
                   
            homeBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            settingBtn.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            sendBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            profileBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            nav_cards.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            
            
        //SELECTOR TO ADD BACKGROUND//
       TextView send_btn = findViewById(R.id.send_btn);
        TextView home_Btn = findViewById(R.id.home_btn);
        TextView send_Btn = findViewById(R.id.send_btn);
        TextView setting_Btn = findViewById(R.id.setting_btn);
         TextView profile_Btn = findViewById(R.id.profile_btn);
         setting_Btn.setTextColor(Color.parseColor("#02133C"));
          
homeBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent homeItent = new Intent(settings.this,dashboard_home.class);
    home_Btn.setSelected(true);
        finish();
        startActivity(homeItent);
    }
});
        
       sendBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent transferIntent = new Intent(settings.this,transfer.class);
        finish();
        startActivity(transferIntent);
        
    }
});
               
        
        profileBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent profileItent = new Intent(settings.this,profile.class);
        finish();
        startActivity(profileItent);
    }
});
        
   nav_cards.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
     Intent MyCardItent = new Intent(settings.this,my_card.class);
     finish();           
   startActivity(MyCardItent);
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
    private void  logout(){
    fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
         
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/auth/logout.php", "POST");
    requestSender.addParam("sessionID",SessionID);
    requestSender.addParam("userID",UserID);    
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
       // CustomToast.show(settings.this, "" + response);
      try{
        JSONObject jsonObject = new JSONObject(response);
          if(jsonObject.getString("status_code").equals("200")){
        SharedPreferences sharedPreferences = getSharedPreferences("Session", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
        Intent intent = new Intent(settings.this, MainActivity.class);
        intent.putExtra("logout",true);
        startActivity(intent);
        finish();     
           }else if(jsonObject.getString("status_code").equals("100")){
        SharedPreferences sharedPreferences = getSharedPreferences("Session", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
        Intent intent = new Intent(settings.this, MainActivity.class);
        intent.putExtra("logout",true);
        startActivity(intent);
        finish();
              
          }
          
      }catch(Exception e){} 
         
    }

    @Override
    public void onFailure(String error) {
     CustomToast.show(settings.this,"request could not be completed");
    }
});  

}
    
    
    
     @Override
    protected void onResume() {
    super.onResume();
    SharedPreferences ModePrefrence = getSharedPreferences("Theme", MODE_PRIVATE);
    String Mode = ModePrefrence.getString("Mode", null);
     if (Mode != null) {
        theme_text.setText(Mode);
    } else {
        theme_text.setText("System Default");
    }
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