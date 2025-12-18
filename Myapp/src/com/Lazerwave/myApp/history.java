package com.Lazerwave.myApp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.content.Context;
import android.view.WindowManager;
import android.view.Window;
import android.app.ActionBar;
import android.content.SharedPreferences;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import org.json.JSONObject;
import org.json.JSONArray;
import android.view.Gravity;
import android.graphics.Typeface;
import android.util.TypedValue;

import android.view.MotionEvent;
import android.animation.ObjectAnimator;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;


import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.text.DecimalFormat;

public class history extends Activity{
    
  private ImageView close_page;  
  private boolean ThemeStatus;
  private TextView headerText,error_message; 
  private String Type;    
    @Override
    protected void onCreate(Bundle SaveInstanceState){
    ThemeManager.setTheme(this);
    super.onCreate(SaveInstanceState);        
    ThemeStatus = ThemeManager.CurrentStatus;  
    setContentView(R.layout.history);   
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
        
      headerText = findViewById(R.id.headerText);
    error_message = findViewById(R.id.error_message);  
        
    checkIntent();      
    }
    
    private void checkIntent(){
        if(getIntent().hasExtra("type")){
      Type = getIntent().getStringExtra("type");
            if(Type.equals("")){
    CustomToast.show(history.this,"Not valid,please go back");
            }else{
               
                fetchData();
            }          
            
            
        }else{
       CustomToast.show(history.this,"No data sent,please go back");    
            
        }   
        
    }
    
  private void fetchData(){
    fetch_user_data FetchUserData = new fetch_user_data(history.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
      
   RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/history.php", "POST");
    requestSender.addParam("sessionID",SessionID);
    requestSender.addParam("userID",UserID);
     requestSender.addParam("type",Type);           
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
       error_message.setVisibility(View.GONE);
        error_message.setText("");   
      try{
        JSONObject jsonObject = new JSONObject(response);
          if(jsonObject.getString("status_code").equals("200")){
             LinearLayout ParentLayout = findViewById(R.id.ParentLayout);
           ParentLayout.removeAllViews();
            JSONArray jsonArray = jsonObject.getJSONArray("data");
                 for (int i = 0; i < jsonArray.length(); i++) {
            String jsonObj = jsonArray.getString(i);
            JSONObject jsonObjects = new JSONObject(jsonObj);     

          String statusRemark = jsonObjects.optString("Status_remark");
          String remark = jsonObjects.optString("Remark");
          String type = jsonObjects.optString("Type");
          String amount = jsonObjects.optString("Amount");
          String dateId = jsonObjects.optString("Date_id");
          String transactionId = jsonObjects.optString("Transaction_id");
          String id = jsonObjects.optString("id");
          String fullName = jsonObjects.optString("Full_name");
          String typeName = jsonObjects.optString("Type_name");
          String senderAccountNo = jsonObjects.optString("Sender_account_no");       
          String receiver_acct_no =  jsonObjects.optString("Receiver_account_no");
                      
                 
          LinearLayout BodyLayout = new  LinearLayout(history.this);
          LinearLayout UpperLayout = new LinearLayout(history.this);
          LinearLayout MiddleLayout = new LinearLayout(history.this);
          LinearLayout BottomLayout = new LinearLayout(history.this);
          TextView upperTextView1 = new TextView(history.this);   
          TextView upperTextView2 = new TextView(history.this);
          ImageView MainImage = new ImageView(history.this);
          TextView MiddleTextView1 = new TextView(history.this);
          TextView MiddleTextView2 = new TextView(history.this);
          TextView MiddleTextView3 = new TextView(history.this);
          TextView BottomTextView1 = new TextView(history.this);
          Button BottomButton = new Button(history.this);
               
           BodyLayout.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
         ));
          BodyLayout.setOrientation(LinearLayout.VERTICAL);    
          LinearLayout.LayoutParams AllLayout = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT  
              ); 
            LinearLayout.LayoutParams buttonPosition = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.WRAP_CONTENT,
              LinearLayout.LayoutParams.WRAP_CONTENT
              );
            //CHECK STATUS REMARK//
            switch(statusRemark){
             case "Successful":
             upperTextView1.setTextColor(getResources().getColor(R.color.rgb_green));
                break;
                case "Failed":
             upperTextView1.setTextColor(getResources().getColor(R.color.rgb_red));
                break;
             case "Pending":
            upperTextView1.setTextColor(getResources().getColor(R.color.orange));
                break;
            default:
            upperTextView1.setTextColor(getResources().getColor(R.color.rgb_green)); 
            }
          //SWITCH FOR REMARK//    
           switch(remark){
            case "- Debit":
             upperTextView2.setTextColor(getResources().getColor(R.color.rgb_red));
               break;
               case "+ Credit":
               upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));
               break;
               default:
               upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));
           } 
          buttonPosition.gravity = Gravity.RIGHT;
           LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
           LinearLayout.LayoutParams.WRAP_CONTENT,
           LinearLayout.LayoutParams.WRAP_CONTENT,
           1f
            );
          buttonPosition.setMargins(0,0,5,0);  
         layoutParams.setMargins(10,0,0,0);      
          upperTextView1.setGravity(Gravity.LEFT);
          upperTextView1.setLayoutParams(layoutParams);
            upperTextView2.setLayoutParams(buttonPosition);       
           upperTextView2.setGravity(Gravity.RIGHT);
         // upperTextView2.setLayoutParams(buttonPosition); 
          upperTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);    
          upperTextView2.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);              
          upperTextView2.setText(remark);
           upperTextView1.setText(statusRemark);    
          UpperLayout.addView(upperTextView1);
          UpperLayout.addView(upperTextView2);
          UpperLayout.setOrientation(LinearLayout.HORIZONTAL);
          BodyLayout.setLayoutParams(AllLayout);  
              
          LinearLayout.LayoutParams MiddleParam = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT  
              );
          BodyLayout.addView(UpperLayout);   
          MiddleLayout.setLayoutParams(MiddleParam);
          MiddleLayout.setOrientation(LinearLayout.VERTICAL);
          MiddleLayout.setGravity(Gravity.CENTER); 
          MiddleParam.gravity = Gravity.CENTER;    
          LinearLayout.LayoutParams ImageLayout = new LinearLayout.LayoutParams(
              200,200
              );  
           MainImage.setLayoutParams(ImageLayout);
           ImageLayout.gravity = Gravity.CENTER;
               
                      int imagePath = 0;
           int colorFilter = 0;

if (type.equalsIgnoreCase("data purchase") || type.equalsIgnoreCase("airtime purchase")) {
    String provider = senderAccountNo.matches("\\d+") ? receiver_acct_no : senderAccountNo;
    switch (provider.toUpperCase()) {
        case "MTN":
            imagePath = R.drawable.mtn_logo;
            break;
        case "AIRTEL":
            imagePath = R.drawable.airtel_logo;
            break;
        case "GLO":
            imagePath = R.drawable.glo_logo;
            break;
        case "9MOBILE":
            imagePath = R.drawable.mobile_logo;
            break;
        default:
            // handle default case
            break;
    }
} else if (type.equalsIgnoreCase("transfer") || type.equalsIgnoreCase("money request") || type.equalsIgnoreCase("top up") || type.equalsIgnoreCase("payment link")) {
    imagePath = R.drawable.ic_launcher;
} else {
    if (type.equalsIgnoreCase("account statement")) {
        imagePath = R.drawable.receipt_long;
        colorFilter = Color.parseColor("#02133C");
    } else {
        imagePath = R.drawable.trophy;
        colorFilter = Color.parseColor("#FFA500");
    }
}

if (imagePath != 0) {
    Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), imagePath);
    Bitmap circularBitmap = getRoundedShape(savedBitmap);
    MainImage.setImageBitmap(circularBitmap);
    if (colorFilter != 0) {
        MainImage.setColorFilter(colorFilter, PorterDuff.Mode.SRC_IN);
    }
}     
                  
              
          // MainImage.setImageResource(ImagePath);
          // MainImage.setGravity(Gravity.CENTER);  
           MiddleLayout.addView(MainImage);    
           MiddleTextView1.setText(jsonObjects.optString("Full_name"));
           MiddleTextView1.setGravity(Gravity.CENTER);
           MiddleTextView1.setPadding(5,5,5,5);  
           MiddleTextView1.setGravity(Gravity.CENTER);      
           MiddleTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);  
           MiddleTextView1.setTypeface(null,Typeface.BOLD); 
           MiddleTextView1.setTextColor(Color.BLACK);       
           MiddleLayout.addView(MiddleTextView1);  
            String Remark = remark;
            String AnnoTation = "";  
             switch(Remark){
                 case "- Debit":
               MiddleTextView2.setTextColor(getResources().getColor(R.color.rgb_red));
                 AnnoTation = "- ";
                 break;
                 case "+ Credit":
                 AnnoTation = "+ ";
              MiddleTextView2.setTextColor(getResources().getColor(R.color.rgb_green)); 
                AnnoTation ="+";
                 break;
                 default:
             MiddleTextView2.setTextColor(getResources().getColor(R.color.rgb_green));   
             }
             /*String Amount = AnnoTation + "₦" + String.format("%,d", amount) + ".00";*/
             /* double AmountValue = Double.parseDouble(amount);
             String Amount = AnnoTation + "₦" + String.format("%,.2f", AmountValue);
              */
             long value = Long.parseLong(amount);
             DecimalFormat formatter = new DecimalFormat("#,###");
             String formattedString = AnnoTation + "₦" + formatter.format(value) + ".00";
                          
                     
             MiddleTextView2.setText(formattedString);   
             MiddleTextView2.setPadding(5,5,5,5); 
             MiddleTextView2.setGravity(Gravity.CENTER);   
             MiddleTextView2.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); 
             MiddleTextView2.setTypeface(null,Typeface.BOLD);    
             MiddleLayout.addView(MiddleTextView2); 
             MiddleTextView3.setGravity(Gravity.CENTER);    
             MiddleTextView3.setText(typeName);
             MiddleTextView3.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);       
             MiddleLayout.addView(MiddleTextView3);  
             BodyLayout.addView(MiddleLayout);  
                  
             
             layoutParams.setMargins(5,5,0,0); 
             BottomTextView1.setLayoutParams(layoutParams);  
             BottomTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
             BottomTextView1.setText(dateId);
                  
             LinearLayout.LayoutParams ButtonParam  = new LinearLayout.LayoutParams(
                  LinearLayout.LayoutParams.WRAP_CONTENT,
                  LinearLayout.LayoutParams.WRAP_CONTENT
                  ) ; 
             BottomButton.setPadding(10,10,10,10);
             ButtonParam.setMargins(0,5,0,0);  
             BottomButton.setBackgroundColor(getResources().getColor(R.color.navy_blue)); 
             BottomButton.setTextColor(getResources().getColor(R.color.white_stain)); 
             BottomButton.setTextSize(TypedValue.COMPLEX_UNIT_SP,12);     
             BottomButton.setGravity(Gravity.CENTER); 
             ButtonParam.gravity = Gravity.RIGHT;
             BottomButton.setLayoutParams(ButtonParam);
             int ID = Integer.parseInt(jsonObjects.optString("id"));
             BottomButton.setId(ID);
             BottomButton.setText("View");   
             String TransactionID = jsonObjects.optString("Transaction_id"); 
             BottomButton.setOnClickListener(new View.OnClickListener(){
                 @Override
                 public void onClick(View v){
              Intent intent = new Intent(history.this, view_transaction.class);
              intent.putExtra("ID",ID); 
              intent.putExtra("Transaction_id", transactionId);     
              startActivity(intent);  
                         
                     
                 }
             });       
               
              LinearLayout.LayoutParams ButtomParams = new LinearLayout.LayoutParams(
                  LinearLayout.LayoutParams.MATCH_PARENT,
                  LinearLayout.LayoutParams.WRAP_CONTENT
                  );    
             //ButtomParams.gravity = Gravity.RIGHT;    
             BottomLayout.setOrientation(LinearLayout.HORIZONTAL);   
             BottomLayout.setLayoutParams(ButtomParams);
             BottomLayout.setPadding(10,10,10,10);
             BottomLayout.addView(BottomTextView1); 
             BottomLayout.addView(BottomButton);
             BodyLayout.addView(BottomLayout);               
             ParentLayout.addView(BodyLayout);  
             View BottomView = new View(history.this);
             LinearLayout.LayoutParams ViewParams = new LinearLayout.LayoutParams(
               LinearLayout.LayoutParams.MATCH_PARENT,
               10
               );
              BottomView.setBackgroundColor(getResources().getColor(R.color.lighter_grey));
              ViewParams.setMargins(0,2,0,0);
              BottomView.setLayoutParams(ViewParams);  
              ParentLayout.addView(BottomView);
              ParentLayout.setVisibility(View.VISIBLE);
              }//END OF FOR LOOP//     
                
              
           }else if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(history.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
        error_message.setVisibility(View.VISIBLE);
        error_message.setText("Failed : " + jsonObject.getString("status_message"));
          }    
          
      }catch(Exception e){
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error: ");   
       
      } 
         
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
      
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
        
       // checkIntent();
   }
    
            public Bitmap getRoundedShape(Bitmap scaleBitmapImage) {
    int targetWidth = 200;
    int targetHeight = 200;
    Bitmap targetBitmap = Bitmap.createBitmap(targetWidth,
            targetHeight, Bitmap.Config.ARGB_8888);

    Canvas canvas = new Canvas(targetBitmap);
    Path path = new Path();
    path.addCircle(((float) targetWidth - 1) / 2,
            ((float) targetHeight - 1) / 2,
            (Math.min(((float) targetWidth),
                    ((float) targetHeight)) / 2),
            Path.Direction.CCW);

    canvas.clipPath(path);
    Bitmap sourceBitmap = scaleBitmapImage;
    canvas.drawBitmap(sourceBitmap,
            new Rect(0, 0, sourceBitmap.getWidth(),
                    sourceBitmap.getHeight()),
            new Rect(0, 0, targetWidth,
                    targetHeight), null);
    return targetBitmap;
}
       
    
}