package com.Lazerwave.myApp;


import android.os.Bundle;
import android.app.Activity;
import android.view.WindowManager;
import android.app.ActionBar;
import android.view.Window;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.content.Intent;
import org.json.JSONArray;
import org.json.JSONObject;
import android.util.TypedValue;
import android.graphics.Typeface;
import android.content.SharedPreferences;


public class login_history extends Activity{
    
   private boolean ThemeStatus;
   private ImageView close_page; 
   private LinearLayout parentLayout;
   private TextView error_message;    
   @Override
   protected void onCreate(Bundle SavedInstanceState){
    ThemeManager.setTheme(this);
    super.onCreate(SavedInstanceState);
   setContentView(R.layout.login_history);      
    ThemeStatus = ThemeManager.CurrentStatus;
       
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
      parentLayout = findViewById(R.id.parentLayout);
       error_message = findViewById(R.id.error_message);
   }   
    
    private void SendRequest(){
    fetch_user_data FetchUserData = new fetch_user_data(login_history.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/login_history.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
     CustomToast.show(login_history.this," " + response ); 
        try {
          JSONObject jsonObjects = new JSONObject(response);
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
          JSONArray jsonArray = jsonObjects.getJSONArray("data"); 
         parentLayout.removeAllViews();        
       for(int i = 0; i < jsonArray.length(); i++){
            JSONObject jsonObject = jsonArray.getJSONObject(i); 
           String Location = jsonObject.getString("location");
           String date = jsonObject.getString("Date");
           String device = jsonObject.getString("User_agent");
                
           LinearLayout BodyLayout = new LinearLayout(login_history.this);
    
            LinearLayout.LayoutParams bodyParam = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
                );  
           bodyParam.setMargins(5,0,0,5);  
           BodyLayout.setOrientation(LinearLayout.VERTICAL);                
           BodyLayout.setLayoutParams(bodyParam);    
           BodyLayout.setElevation(20);
                
        TextView locationTextView = new TextView(login_history.this);       
        TextView dateTextView = new TextView(login_history.this);       
        TextView deviceTextView = new TextView(login_history.this);       
                           
          LinearLayout.LayoutParams textViewParam = new LinearLayout.LayoutParams(
           LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT     
                ); 
                  LinearLayout.LayoutParams textViewParam1 = new LinearLayout.LayoutParams(
           LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT     
                ); 
      LinearLayout.LayoutParams textViewParam2 = new LinearLayout.LayoutParams(
           LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT     
                );   
           
           textViewParam.setMargins(5,0,5,0); 
           textViewParam1.setMargins(5,0,5,0);
           textViewParam2.setMargins(5,0,5,0);           
             locationTextView.setLayoutParams(textViewParam);
          dateTextView.setLayoutParams(textViewParam1);
          deviceTextView.setLayoutParams(textViewParam2);                
                
            locationTextView.setTypeface(null,Typeface.BOLD);
           locationTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP,15);     
            locationTextView.setText(Location);
            dateTextView.setText(date);
            deviceTextView.setText(device); 
          BodyLayout.addView(locationTextView);
          BodyLayout.addView(dateTextView);
          BodyLayout.addView(deviceTextView);  
          parentLayout.addView(BodyLayout);                
            }
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(login_history.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
       error_message.setVisibility(View.VISIBLE);
       error_message.setText(" " + jsonObjects.getString("status_message") );   
       }

        } catch (Exception e) {
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error:" + response + e.getMessage());      
       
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
        SendRequest();
   }
      
    
    private void changeTheme(){
       if(ThemeStatus){
   close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
     }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);
        }
        
    }   
    @Override
    public void onBackPressed(){
        finish();
    }
    
    
}