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
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.os.Handler;
import android.widget.Switch;

import android.widget.LinearLayout;
import org.json.JSONObject;

public class view_card extends Activity {
    
    private  ImageView close_page;
    private  boolean ThemeStatus;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_card);
        ThemeStatus = ThemeManager.CurrentStatus;
        //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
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
    private String ID;
    private void checkIntent(){
        if(getIntent().hasExtra("id") && getIntent().getStringExtra("id").length() >=1){
        ID = getIntent().getStringExtra("id"); 
         FetchData();  
        }   
        
    }
    private void  FetchData(){
    LinearLayout  parentLayout  = findViewById(R.id.parentLayout);
    TextView error_message = findViewById(R.id.error_message);   
     fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
       
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/Card_info/user_card_data.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("id", ID);    
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("");
       try{
        JSONObject jsonObject = new JSONObject(response);  
           if(jsonObject.getString("status_code").equals("200")){
          parentLayout.setVisibility(View.VISIBLE);     
         Switch  status_check  = findViewById(R.id.status_check);
         TextView status = findViewById(R.id.status);
         TextView ccv = findViewById(R.id.ccv);
         TextView date = findViewById(R.id.date);
         TextView card_no = findViewById(R.id.card_no);
         TextView full_name = findViewById(R.id.full_name);      
               
        String CardNumber = jsonObject.getString("Card_no");    
         String Cardstatus = jsonObject.getString("Status_r");  
         String Cardccv = jsonObject.getString("Ccv");  
         String Carddate = jsonObject.getString("Exp_date"); 
         String CardfullName = jsonObject.getString("Full_name");      
               
         card_no.setText(CardNumber);
         date.setText("Exp " + Carddate);
         ccv.setText(Cardccv);
         full_name.setText(CardfullName);
               
         switch(Cardstatus){
         case "Block":
         status_check.setChecked(true); 
         status.setText("UnBlock this card");               
         break;
         case "Unblock":
        status_check.setChecked(false);
         status.setText("Block this card");    
         break;
         case "UnBlock":
         status_check.setChecked(false);
         status.setText("Block this card");       
         break;
                      
             
         }     
           
               
           }else if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(view_card.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
        error_message.setVisibility(View.VISIBLE);
        error_message.setText(" " + jsonObject.getString("status_message"));   
       parentLayout.setVisibility(View.GONE);           
       }

           
       }catch(Exception e){
        error_message.setVisibility(View.VISIBLE);
        error_message.setText(" " + e.getMessage() + response);   
       parentLayout.setVisibility(View.GONE);  
       }
             
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error); 
      parentLayout.setVisibility(View.GONE);          
      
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
        checkIntent();
   }
    
   /*   
    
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
}*/

    
    
}