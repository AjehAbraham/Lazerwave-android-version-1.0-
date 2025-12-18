package com.Lazerwave.myApp;


import android.app.Activity;
import android.os.Bundle;
import android.app.ActionBar;
import android.view.Window;
import android.view.WindowManager;
import android.view.View;
import android.content.SharedPreferences;
import android.content.Context;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.FrameLayout;


import android.animation.ObjectAnimator;
import org.json.JSONObject;
import org.json.JSONArray;

public class view_notification extends Activity{
    
    private boolean ThemeStatus;
    private ImageView close_page;
    private String Type,ID;
    private LinearLayout button_layout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_notification);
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
       parentLayout = findViewById(R.id.parent_layout);
                
         error_message = findViewById(R.id.error_message); 
         LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
           loader_view = findViewById(R.id.loader_view);
          // LoaderFrameLayout.setVisibility(View.VISIBLE);
           ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
           animation.setDuration(1100);
           animation.setRepeatCount(ObjectAnimator.INFINITE);    
           animation.start();   
        
       checkIntent();  
        
     //CustomToast.show(this," " + getIntent().getStringExtra("id") + getIntent().getStringExtra("type")); 
    }
           
    private TextView  error_message;
    private FrameLayout LoaderFrameLayout;
    private View  loader_view;
    private LinearLayout parentLayout;
    private void checkIntent(){
        if(getIntent().hasExtra("id") && getIntent().hasExtra("type")){
        Type = getIntent().getStringExtra("type");   
        ID = getIntent().getStringExtra("id");
         SendRequest();            
            
        }  
        
    }
    
    
    private void SendRequest(){
    fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    LoaderFrameLayout.setVisibility(View.VISIBLE);
        
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/fetch_notification.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("type",Type);    
    requestSender.addParam("id", ID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
     LoaderFrameLayout.setVisibility(View.GONE);
        error_message.setText(response);
        try {
          JSONObject jsonObjects = new JSONObject(response);
             
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
    
            parentLayout.setVisibility(View.VISIBLE);    
            TextView type_title = findViewById(R.id.type_title);
            TextView type_message = findViewById(R.id.type_message);      
             LinearLayout  button_layout = findViewById(R.id.button_layout);
                JSONArray jsonArray = jsonObjects.getJSONArray("data");
                
                for(int i = 0; i < jsonArray.length(); i++){ 
             JSONObject jsonObject = jsonArray.getJSONObject(i);       
             String Header = jsonObject.getString("header");
             String message = jsonObject.getString("message");  
             String status = jsonObject.getString("Status");    
              type_title.setText(Header);
               type_message.setText(message);  
                Header = Header.toLowerCase();                    
                if(Header.equalsIgnoreCase("Money Request") && status.equals("") || status.equals("Null")){
                button_layout.setVisibility(View.VISIBLE);    
                }else{
                  button_layout.setVisibility(View.GONE);   
                } 
                
                } 
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(view_notification.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error: " + jsonObjects.getString("status_message") );   
            }

        } catch (Exception e) {
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error:");      
       
        }
    }

    @Override
    public void onFailure(String error) {
     error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
        LoaderFrameLayout.setVisibility(View.GONE);  
        parentLayout.setVisibility(View.VISIBLE);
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
    
   }
    
    
    
}