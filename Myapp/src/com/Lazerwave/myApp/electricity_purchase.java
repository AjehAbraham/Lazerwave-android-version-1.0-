package com.Lazerwave.myApp;


import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.app.ActionBar;
import android.view.WindowManager;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.view.ViewGroup;
import android.widget.Spinner;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;


public class electricity_purchase extends Activity {
    
  private ImageView close_page;
  private boolean ThemeStatus;
    @Override
    protected void onCreate(Bundle SavedInstanceState){
        ThemeManager.setTheme(this);
     super.onCreate(SavedInstanceState);
     ThemeStatus = ThemeManager.CurrentStatus;     
     setContentView(R.layout.electricity_purchase);
     ActionBar actionBar = getActionBar();
     actionBar.hide();   
     Window window = getWindow();  
     window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
     window.setStatusBarColor(getResources().getColor(R.color.navy_blue));    
         
         
      close_page = findViewById(R.id.close_page);
      close_page.setOnClickListener(new View.OnClickListener(){
     @Override
     public void onClick(View v){
     finish();  
     }    
          
      });   
         
     Spinner spinner = findViewById(R.id.spinner);   
        String [] options = {"Abuja Electricity Distribution Company","Enugu Electricity Distribution Company","Jos Electricity Distribution Company","Kano Electricity Distribution Company","Ikeja Electric"};
        int []   images = {R.drawable.aedc,R.drawable.eedc_logo,R.drawable.jedc,R.drawable.kedco,R.drawable.ikeja_electric};  
         CustomAdapter adapter = new CustomAdapter(this,options,images);
        spinner.setAdapter(adapter);
        spinner.setBackground(null);   
             
   Spinner listView = findViewById(R.id.listView);
       String[] TypeArray = getResources().getStringArray(R.array.electric_type);
       ArrayAdapter<String> adapters = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, TypeArray);
       listView.setAdapter(adapters);
         
     TextView history = findViewById(R.id.history);   
      history.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      Intent intent = new Intent(electricity_purchase.this,history.class);
      intent.putExtra("type","Electricity purchase");
       startActivity(intent);           
      }   
      });         
         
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
    
    
    
}