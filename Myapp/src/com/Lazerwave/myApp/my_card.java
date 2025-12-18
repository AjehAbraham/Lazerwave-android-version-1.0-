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
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.BackgroundColorSpan;
import android.widget.LinearLayout;
import android.os.Handler;

import android.util.TypedValue;
import android.graphics.Typeface;
import org.json.JSONObject;
import org.json.JSONArray;
import android.view.Gravity;



public class my_card extends Activity {
    private boolean ThemeStatus;
    private ImageView close_page;
    private TextView error_message;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.my_card);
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
    

        
    //CARD TYPE LOGO COLOR//
  /*  TextView card_type = findViewById(R.id.card_type);
String text = "VerVe";
SpannableString spanableString = new SpannableString(text);

spanableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.navy_blue)), 0, 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
spanableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.navy_blue)), 2, 3, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
spanableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.white_stain)), 1, 2, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
spanableString.setSpan(new BackgroundColorSpan(getResources().getColor(R.color.rgb_red)), 1, 2, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
spanableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.navy_blue)), 3, 4, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
spanableString.setSpan(new BackgroundColorSpan(getResources().getColor(R.color.light_white)), 3, 4, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
spanableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.navy_blue)), 4, text.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

card_type.setText(spanableString);
   */     
        
        
   ImageView add_logo = findViewById(R.id.add_logo);
   add_logo.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
        
    LinearLayout add_card_btn = findViewById(R.id.add_card);
        
     add_card_btn.setOnClickListener(new View.OnClickListener(){
         
      @Override 
     public void onClick(View v){
         Intent addCardIntent = new Intent (my_card.this, add_card.class);
        startActivity(addCardIntent);
        
     }     
     });      
        
        
            
    //NAVIGATIOJ BUTTONS FUCNTIONS//
      ImageView homeBtn = findViewById(R.id.nav_home);
        ImageView sendBtn = findViewById(R.id.nav_send);
        ImageView settingBtn = findViewById(R.id.nav_setting);
        ImageView profileBtn = findViewById(R.id.nav_profile);
         ImageView nav_cards = findViewById(R.id.nav_cards);
            
            nav_cards.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            sendBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            settingBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            profileBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            homeBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            
            
        //SELECTOR TO ADD BACKGROUND//
       TextView home_Btn = findViewById(R.id.home_btn);
        TextView send_Btn = findViewById(R.id.send_btn);
        TextView setting_Btn = findViewById(R.id.setting_btn);
        TextView profile_Btn = findViewById(R.id.profile_btn);
        TextView cards_btn = findViewById(R.id.cards_btn);
        cards_btn.setTextColor(Color.parseColor("#02133C"));
        
        
            homeBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent homeIntent = new Intent (my_card.this, dashboard_home.class);
        finish();  
        startActivity(homeIntent);
        
    }
});
            
            
        sendBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent transferIntent = new Intent(my_card.this,transfer.class);
        finish();  
        startActivity(transferIntent);
        
    }
});
        
     settingBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent settingIntent = new Intent(my_card.this, settings.class);
        finish();  
        startActivity(settingIntent);
        
    }
 });
        profileBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent profileIntent = new Intent(my_card.this, profile.class);
        finish();  
        startActivity(profileIntent);
        
    }
});   
        
     changeTheme();  
     error_message = findViewById(R.id.error_message);
    }
    
         private void changeTheme(){
       if(ThemeStatus){
   close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);

        }
        
    }  
    
   private void  FetchCard(){
    LinearLayout  parentLayout  = findViewById(R.id.parentLayout);
       
     fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
       
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/Card_info/user_card.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("");  
        
      try{
          parentLayout.removeAllViews();
        JSONObject jsonObject = new JSONObject(response);
          if(jsonObject.getString("status_code").equals("200")){
             JSONArray jsonArray = jsonObject.getJSONArray("data");
              for(int i = 0; i < jsonArray.length(); i++){
             JSONObject jsonObjects = jsonArray.getJSONObject(i);       
               String card = jsonObjects.getString("Card_no");
               String id = jsonObjects.getString("id");
              LinearLayout BodyLayout = new LinearLayout(my_card.this);
              ImageView image = new ImageView(my_card.this);
              TextView text = new TextView(my_card.this);     
                  
              LinearLayout.LayoutParams bodyParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              LinearLayout.LayoutParams.WRAP_CONTENT     
                  );  
                  
             bodyParam.setMargins(5,10,5,10);
             BodyLayout.setLayoutParams(bodyParam);
             BodyLayout.setOrientation(LinearLayout.HORIZONTAL);
             int padding = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics());
              BodyLayout.setPadding(padding,padding,padding,padding);      
             BodyLayout.setElevation(20);
                   
             LinearLayout.LayoutParams imageParam = new LinearLayout.LayoutParams(
              70,70,1f
                  );     
             imageParam.setMargins(5,10,5,10);    
             image.setLayoutParams(imageParam);
             image.setImageResource(R.drawable.verve_card_logo);    
             BodyLayout.addView(image);      
                  
             LinearLayout.LayoutParams textParam = new LinearLayout.LayoutParams(
             LinearLayout.LayoutParams.WRAP_CONTENT,
             LinearLayout.LayoutParams.WRAP_CONTENT,2f      
                  ); 
               textParam.gravity = Gravity.CENTER;   
               textParam.setMargins(5,10,5,10);   
               text.setLayoutParams(textParam);
               text.setTextSize(TypedValue.COMPLEX_UNIT_SP,18);   
               text.setTextColor(getResources().getColor(R.color.copper));
               text.setTypeface(null,Typeface.BOLD);
               text.setGravity(Gravity.CENTER);   
               text.setText(card);   
               BodyLayout.addView(text);
               BodyLayout.setOnClickListener(new View.OnClickListener(){
               @Override
               public void onClick(View v){
                Intent intent = new Intent(my_card.this,view_card.class);  
                intent.putExtra("id",id);    
                startActivity(intent);   
               }   
               });   
                  
               parentLayout.addView(BodyLayout);
                  
                  
              }
          }else if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(my_card.this, MainActivity.class);
                        startActivity(intent);   
                
      }else{
        error_message.setVisibility(View.VISIBLE);
        error_message.setText("Failed : " + jsonObject.getString("status_message"));
            
          }    
          
      }catch(Exception e){
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error: " + e.getMessage());   
       
      } 
         
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
      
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
      FetchCard();  
        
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