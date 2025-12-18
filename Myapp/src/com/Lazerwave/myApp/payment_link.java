package com.Lazerwave.myApp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Toast;
import android.content.Context;
import android.widget.ImageView;
import android.view.Window;
import android.app.ActionBar;
import android.view.WindowManager;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.content.SharedPreferences;
//mport android.core.graphics.drawable.DrawableCompact:
//mport androidx.core
import android.os.Handler;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.LinearLayout;

import android.view.Gravity;
import org.json.JSONArray;
import org.json.JSONObject;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.util.TypedValue;
import android.graphics.Typeface;

public class payment_link extends Activity {

    private TextView Acct_No;
    private Button cp_btn;
    private Button Share_btn;
    private ImageView back_btn;
    private ImageView close_page, cash_image,qr_image,bank_image,card_image,moneyRequest_image,link_image;
    private boolean ThemeStatus;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment_link);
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
       
        
        
    }
    
   private void changeTheme(){
       if(ThemeStatus){
   
      }else{
          
       }
        
       } 

   private void  FetchData(){
    LinearLayout  parentLayout  = findViewById(R.id.parentLayout);
    TextView error_message = findViewById(R.id.error_message);   
     fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
       
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/fetch_payment_link.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("");
        
         parentLayout.removeAllViews();
     try {
    JSONObject jsonObject = new JSONObject(response);
    if (jsonObject.getString("status_code").equals("200")) {
        parentLayout.setVisibility(View.VISIBLE);
        TableLayout tableLayout = new TableLayout(payment_link.this);
        LinearLayout.LayoutParams tableParam = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
);
tableParam.setMargins(5, 0, 5, 0);
tableLayout.setLayoutParams(tableParam);
tableLayout.setStretchAllColumns(true);

TableRow column = new TableRow(payment_link.this);
TableRow.LayoutParams params = new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f);

TextView columnText = new TextView(payment_link.this);
columnText.setText("Title");
columnText.setTypeface(null, Typeface.BOLD);
columnText.setGravity(Gravity.CENTER);
columnText.setLayoutParams(params);
columnText.setSingleLine(false);
column.addView(columnText);

TextView columnText1 = new TextView(payment_link.this);
columnText1.setText("Date created");
columnText1.setTypeface(null, Typeface.BOLD);
columnText1.setGravity(Gravity.CENTER);
columnText1.setLayoutParams(params);
columnText1.setSingleLine(false);
column.addView(columnText1);

TextView columnText2 = new TextView(payment_link.this);
columnText2.setText("Status");
columnText2.setTypeface(null, Typeface.BOLD);
columnText2.setGravity(Gravity.CENTER);
columnText2.setLayoutParams(params);
columnText2.setSingleLine(false);
column.addView(columnText2);

TextView columnText3 = new TextView(payment_link.this);
columnText3.setText("More info");
columnText3.setTypeface(null, Typeface.BOLD);
columnText3.setGravity(Gravity.CENTER);
columnText3.setLayoutParams(params);
columnText3.setSingleLine(false);
column.addView(columnText3);
              View view = new View(payment_link.this);
        LinearLayout.LayoutParams viewParam = new LinearLayout.LayoutParams(
      LinearLayout.LayoutParams.MATCH_PARENT,2
      ); 
      view.setLayoutParams(viewParam);
      view.setBackgroundColor(getResources().getColor(R.color.light_white));
      tableLayout.addView(view); 
      View view2 = new View(payment_link.this);
      view2.setLayoutParams(viewParam);
      view2.setBackgroundColor(getResources().getColor(R.color.light_white));   
       tableLayout.addView(column);
        tableLayout.addView(view2);
        
        
        JSONArray jsonArray = jsonObject.getJSONArray("data");
        for (int i = 0; i < jsonArray.length(); i++) {
    JSONObject jsonObjects = jsonArray.getJSONObject(i);
    String Title = jsonObjects.getString("Title");
    String date = jsonObjects.getString("Date_created");
    String status = jsonObjects.getString("Status");

    TableRow dataRow = new TableRow(payment_link.this);

    TextView result = new TextView(payment_link.this);
    result.setText(Title);
    result.setGravity(Gravity.CENTER);
    result.setLayoutParams(params);
    result.setSingleLine(false);
    dataRow.addView(result);

    TextView result2 = new TextView(payment_link.this);
    result2.setText(date);
    result2.setGravity(Gravity.CENTER);
    result2.setLayoutParams(params);
    result2.setSingleLine(false);
    dataRow.addView(result2);

    TextView result3 = new TextView(payment_link.this);
    result3.setText(status);
    result3.setGravity(Gravity.CENTER);
    result3.setLayoutParams(params);
    result3.setSingleLine(false);
    dataRow.addView(result3);

    TextView result4 = new TextView(payment_link.this);
    result4.setText("View");
    result4.setTypeface(null, Typeface.BOLD);
    result4.setGravity(Gravity.CENTER);
    result4.setLayoutParams(params);
    result4.setSingleLine(false);
            
    String token = jsonObjects.getString("Hash_link");        
    result4.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent intent = new Intent(payment_link.this, webView.class);
            intent.putExtra("token_keys", token );
            intent.putExtra("type","payment_link");
            startActivity(intent);
        }
    });
    if(i % 2 != 0 ){
        dataRow.setBackgroundColor(getResources().getColor(R.color.lighter_grey));
    }
    
    dataRow.addView(result4);

    tableLayout.addView(dataRow);
}
      
          parentLayout.addView(tableLayout);
         }else if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(payment_link.this, MainActivity.class);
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
       error_message.setText("Error sending request, " + error); 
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
        FetchData();
        
   }
    
    
   
}