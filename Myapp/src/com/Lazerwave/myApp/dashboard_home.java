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
import android.app.ActionBar;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import org.json.JSONObject;
import org.json.JSONArray;
import android.view.Gravity;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.view.MotionEvent;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import java.text.DecimalFormat;


import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.Exception;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;

import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaScannerConnection;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import android.util.DisplayMetrics;


import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;

public class dashboard_home extends Activity implements SwipeDetector.SwipeListener {
    
    private Button button;
    private TextView textView, welcomeMessage,error_message;
    private ImageView profileIcon,bal_toggle,support_icon, notification, qr_scan;
    private TextView transaction_btn,balance,quick, info_1,Info,amount,Cashback ;
    private LinearLayout parentLayout, transactionTop;
    private boolean bal = false;
    private String Mybalance;
    private boolean ThemeStatus;
    private SwipeDetector swipeDetector;
    private ImageView loader_Image ;
    private boolean LoaderStatus;
    private TextView nofiy_count;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboard_activity);
        welcomeMessage = findViewById(R.id.welcomeMessage);
        ThemeStatus = ThemeManager.CurrentStatus;
       //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

         Window window = getWindow();
         window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
         window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
             //PREVENT SCRRENSHOT AND SCREENRECORD//
        // getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
         //setContentView(R.layout.activity_secure);
  
             
          Info = findViewById(R.id.info);
          Info.setSelected(true); 
       int Acct_bal = 0;
        try{
        SharedPreferences User = getSharedPreferences("Session", MODE_PRIVATE);
        String surname = User.getString("Surname", "");
        CryptoManager cryptoManager = new CryptoManager(dashboard_home.this);
        String Surname = cryptoManager.decrypt(surname);
        String AcctBal = User.getString("Acct_bal", "");
        Acct_bal = cryptoManager.decryptInt(AcctBal);
            
         welcomeMessage.setText("Hi," + Surname + "!");
        }catch (Exception e){
            
        }

        profileIcon = findViewById(R.id.profileIcon);
       // profileIcon.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
       
        profileIcon.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent intent = new Intent(dashboard_home.this, profile.class);
                startActivity(intent);
            }
        });
        
    try{
        File directory = new File(getExternalFilesDir(null), "Uploads");
        File file = new File(directory, "profile_image.jpg");
        if(file.exists()){
            Bitmap savedBitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
            Bitmap circularBitmap = getRoundedShape(savedBitmap);
            profileIcon.setImageBitmap(circularBitmap);
        } else {
            int savedImagePath = R.drawable.no_image;
            Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), savedImagePath);
            Bitmap circularBitmap = getRoundedShape(savedBitmap);
            profileIcon.setImageBitmap(circularBitmap);
        }
    } catch (Exception e){
        int savedImagePath = R.drawable.no_image;
        Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), savedImagePath);
        Bitmap circularBitmap = getRoundedShape(savedBitmap);
        profileIcon.setImageBitmap(circularBitmap);
    }
        
        
      support_icon = findViewById(R.id.support);
       support_icon.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            
         support_icon.setOnClickListener(new View.OnClickListener(){
                 
           @Override
          public void onClick(View v) {
                  Intent supportItent = new Intent(dashboard_home.this,customer_support.class);
                  startActivity(supportItent);
          }              
         });           
            
          notification = findViewById(R.id.notification_btn2);
          notification.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
          nofiy_count  = findViewById(R.id.nofiy_count);       
         notification.setOnClickListener(new View.OnClickListener(){
          @Override 
          public void onClick(View v)   {
              Intent intent = new Intent(dashboard_home.this, notification.class);
              startActivity(intent);
                // Toast.makeText(dashboard_home.this,"No notification",Toast.LENGTH_SHORT).show();
          }              
         });      
                 
          qr_scan = findViewById(R.id.qr_scan);
           qr_scan.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            
        qr_scan.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    CustomToast.show(dashboard_home.this,"QR code scan unavaliable");
                    //ScanQRcode();
                }
        });
                 
      transaction_btn = findViewById(R.id.transaction_history);
        transaction_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent transaction_intent = new Intent(dashboard_home.this,transaction_history.class);
                startActivity(transaction_intent);
            }
        });
             
      TextView   trans_history =findViewById(R.id.trans_history);
     trans_history.setOnClickListener(new View.OnClickListener(){
        @Override
       public void onClick(View v) {
        Intent TransIntent = new Intent (dashboard_home.this,transaction_history.class);
        startActivity(TransIntent);
}            
     });           
            
            
        button = findViewById(R.id.send_money_button);
        button.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(dashboard_home.this, transfer.class);
        startActivity(intent);
        
    }
});
            
      Button add_money_button= findViewById(R.id.add_money_button);
       add_money_button.setOnClickListener(new View.OnClickListener(){
          @Override
       public void onClick(View v)  {
               Intent Add_Intent = new Intent(dashboard_home.this, add_money.class);
               startActivity(Add_Intent);
       }             
       });    
            
   //SEND MONEY
Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.send_logo);
Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, dpToPx(20), dpToPx(20), false);
Drawable drawable = new BitmapDrawable(getResources(), scaledBitmap);
button.setCompoundDrawablesWithIntrinsicBounds(drawable, null, null, null);

//ADD MONEY
Bitmap bitmaps = BitmapFactory.decodeResource(getResources(), R.drawable.add_logo);
Bitmap scaledBitmaps = Bitmap.createScaledBitmap(bitmaps, dpToPx(20), dpToPx(20), false); // Use bitmaps here
Drawable drawables = new BitmapDrawable(getResources(), scaledBitmaps); // Use scaledBitmaps here
add_money_button.setCompoundDrawablesWithIntrinsicBounds(drawables, null, null, null);

  
   Drawable drawabless = button.getCompoundDrawables()[0];
    drawabless.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
    button.setCompoundDrawables(drawabless,null,null,null);     
            
     Drawable drawablesss = add_money_button.getCompoundDrawables()[0];
    drawablesss.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
    add_money_button.setCompoundDrawables(drawablesss,null,null,null);     
                   
     ImageView AirtimeImage = findViewById(R.id.airtime_btn);
     ImageView dataImageView = findViewById(R.id.data_btn);
     ImageView electricity_btn = findViewById(R.id.electricity_btn);
     ImageView tv_btn = findViewById(R.id.tv_btn);
        
       AirtimeImage.setColorFilter(Color.parseColor("#FFA500"), PorterDuff.Mode.SRC_IN);  
       dataImageView.setColorFilter(getResources().getColor(R.color.tomato)); 
       electricity_btn.setColorFilter(getResources().getColor(R.color.dodger_blue)); 
       tv_btn.setColorFilter(getResources().getColor(R.color.tomato)); 
        
          
     LinearLayout  airtime_btn_layout = findViewById(R.id.airtime_btn_layout);
     LinearLayout  data_btn_layout = findViewById(R.id.data_btn_layout);
     LinearLayout  electricity_btn_layout = findViewById(R.id.electricity_btn_layout);
     LinearLayout  tv_btn_layout = findViewById(R.id.tv_btn_layout);
      
          
       airtime_btn_layout.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick(View v) {
          Intent Airtime_Intent = new Intent(dashboard_home.this, airtime_purchase.class);
          startActivity(Airtime_Intent);              
        }            
       });   
        
   data_btn_layout.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick(View v) {
          Intent intent = new Intent(dashboard_home.this, data_purchase.class);
          startActivity(intent);              
        }            
       });    
        
    electricity_btn_layout.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick(View v) {
          Intent intent = new Intent(dashboard_home.this, electricity_purchase.class);
          startActivity(intent);              
        }            
       });        
   tv_btn_layout.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick(View v) {
          Intent intent = new Intent(dashboard_home.this, tv_sub.class);
          startActivity(intent);              
        }            
       });        
                
        
           
            
     info_1 =findViewById(R.id.info_1);
     info_1.setSelected(true);   
        
           transactionTop  = findViewById(R.id.transactionTop);
           parentLayout  = findViewById(R.id.parentLayout);  
        
             
     //AVALAIBLE BALANCE TOGGLE HIDE AND SHOW//
       bal_toggle = findViewById(R.id.bal_toggle);
        balance = findViewById(R.id.balance);
        amount = findViewById(R.id.amount);
        Cashback = findViewById(R.id.Cashback);
        SetBalanceText();

            
      //NAVIGATIOJ BUTTONS FUCNTIONS//
      ImageView homeBtn = findViewById(R.id.nav_home);
        ImageView sendBtn = findViewById(R.id.nav_send);
        ImageView settingBtn = findViewById(R.id.nav_setting);
        ImageView profileBtn = findViewById(R.id.nav_profile);
         ImageView nav_cards = findViewById(R.id.nav_cards);
            
            homeBtn.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            sendBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            settingBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            profileBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            nav_cards.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            
            
        //SELECTOR TO ADD BACKGROUND//
       TextView home_Btn = findViewById(R.id.home_btn);
         home_Btn.setTextColor(Color.parseColor("#02133C"));
        TextView send_Btn = findViewById(R.id.send_btn);
        TextView setting_Btn = findViewById(R.id.setting_btn);
        TextView profile_Btn = findViewById(R.id.profile_btn);
            
        
        sendBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent transferIntent = new Intent(dashboard_home.this,transfer.class);
        startActivity(transferIntent);
        
    }
});
                settingBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent settingsItent = new Intent(dashboard_home.this,settings.class);
    startActivity(settingsItent);
        
    }
});
        
        profileBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent profileItent = new Intent(dashboard_home.this,profile.class);
        startActivity(profileItent);
    }
});
//ImageView nav_cards = findViewById(R.id.nav_cards);    
    nav_cards.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
     Intent MyCardItent = new Intent(dashboard_home.this,my_card.class);
   startActivity(MyCardItent);
            }
    });
        error_message = findViewById(R.id.error_message);
        parentLayout = findViewById(R.id.parentLayout);
        quick = findViewById(R.id.quick);
        changeTheme();
       loader_Image = findViewById(R.id.loader_Image); 
   // loader_Image.setColorFilter(getResources().getColor(R.color.navy_blue),PorterDuff.Mode.SRC_IN);      
        LoaderLayoutMain = findViewById(R.id.LoaderLayoutMain);         
           
        CheckClipboard();
        
         }//END OF ONCREATE       
    
     private void CheckClipboard(){
         AutoPasteManager autoPasteManager = new AutoPasteManager(this, new AutoPasteManager.ClipboardCallback() {
    @Override
    public void onClipboardChanged(String number) {
        CustomToast.show(dashboard_home.this, "No " + number);
    }
});
     autoPasteManager.MyClipboard();
             
     }
   
   private void changeTheme(){
       if(ThemeStatus){
    //profileIcon.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
    support_icon.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
    notification.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
    qr_scan.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN); 
    quick.setTextColor(getResources().getColor(R.color.white_stain));  
     info_1.setBackgroundColor(getResources().getColor(R.color.black));
     info_1.setTextColor(Color.WHITE);  
     info_1.setBackgroundResource(R.drawable.elevation_border);           
     Info.setBackgroundColor(getResources().getColor(R.color.black));  
     transactionTop.setBackgroundColor(getResources().getColor(R.color.black));
  //   transactionTop.setBackgroundResource(R.drawable.elevation_border);       
   }else{
       support_icon.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
      // profileIcon.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);  
       qr_scan.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
       notification.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);  
       quick.setTextColor(getResources().getColor(R.color.navy_blue));   
       info_1.setBackgroundColor(Color.WHITE);
       Info.setBackgroundColor(Color.WHITE);
       transactionTop.setBackgroundColor(getResources().getColor(R.color.white_stain)); 
      // transactionTop.setBackgroundResource(0);
       info_1.setBackgroundResource(0);

        }

    }
    private LinearLayout LoaderLayoutMain;
     @Override
      public void onSwipeDown(){
     LoaderLayoutMain.setVisibility(View.VISIBLE);
      LoaderLayoutMain.setZ(10f);          
      LoaderLayoutMain.animate()
     .translationY(dpToPx(100))
     .setDuration(500)
     .start();
     Animation animation = AnimationUtils.loadAnimation(this, R.anim.rotate_infinite);
     loader_Image.startAnimation(animation);          
     //CustomToast.show(this,"Refreshing Chief");
     SendRequest();    
   
}
  private void RemoveAnimation(){
      new Handler().postDelayed(new Runnable(){
       @Override
       public void run() {
     LoaderLayoutMain.animate()
     .translationY(dpToPx(0))
     .setDuration(500)
     .withEndAction(new Runnable(){
         @Override 
         public void run(){
    LoaderLayoutMain.setVisibility(View.GONE);
         }
     })
     .start();          

       }         
      },1000);
 }
    
    
      @Override
      public void onSwipeUp(){
    // Handle swipe up gesture
   // CustomToast.show(this,"You swipe up Chief");
}

      @Override
      public void onSwipeLeft(){
    // Handle swipe left gesture
    //CustomToast.show(this,"You swipe left Chief");
}

      @Override
     public void onSwipeRight(){
    // Handle swipe right gesture
    //CustomToast.show(this,"You swipe right Chief");
}
   /*    public void changeLinearLayoutBackgroundColor(ViewGroup viewGroup, int color) {
    for (int i = 0; i < viewGroup.getChildCount(); i++) {
        View view = viewGroup.getChildAt(i);
        if (view instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) view;
            linearLayout.setBackgroundColor(color);
        } else if (view instanceof ViewGroup) {
            changeLinearLayoutBackgroundColor((ViewGroup) view, color);
        }
    }
}*/
    
    
  private void ScanQRcode(){
   // IntentIntegrator integrator = new IntentIntegrator(this);
    //integrator.initiateScan();
}

   /* @Override
     protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
    if (result != null) {
        if (result.getContents() == null) {
            Toast.makeText(this, "Cancelled", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Scanned: " + result.getContents(), Toast.LENGTH_LONG).show();
        }
    } else {
        super.onActivityResult(requestCode, resultCode, data);
    }
}*/
        
        public int dpToPx (int dp){
                float density = getResources().getDisplayMetrics().density;
                
                return Math.round((float) dp * density);
        }
     public static boolean Refresh;  
    private void SendRequest(){

    fetch_user_data FetchUserData = new fetch_user_data(dashboard_home.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/dashboard_info.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
        RemoveAnimation();
        try {
          JSONObject jsonObject = new JSONObject(response);
          parentLayout.removeAllViewsInLayout();
           SetBalanceText(); 
            String count = jsonObject.getString("count");
            nofiy_count.setText(count);
            nofiy_count.setVisibility(View.VISIBLE);          
                        
           if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("200")){
                try{
                 
               error_message.setVisibility(View.GONE);
                 error_message.setText("");
                    
                 JSONArray  Data = jsonObject.getJSONArray("data");
                 for (int i = 0; i < Data.length(); i++){
               String jsonObj = Data.getString(i);      
             JSONObject jsonObjects = new JSONObject(jsonObj);        
                     
   
            String amount = jsonObjects.getString("Amount");  
            String remark = jsonObjects.getString("Remark");
            String description = jsonObjects.getString("Type_name");
            String Sender_acct_no = jsonObjects.getString("Sender_account_no");   
            String receiver_acct_no = jsonObjects.getString("Receiver_account_no");      
            String transaction_id = jsonObjects.getString("Transaction_id");     
            String status_remark = jsonObjects.getString("Status_remark");     
            String payment_type = jsonObjects.getString("Type");     
            String bank = jsonObjects.getString("Bank");     
            String date_id = jsonObjects.getString("Date_id");    
            String Type = jsonObjects.getString("Type");   
            String FullName = jsonObjects.getString("Full_name");         
            String AccountBal = jsonObjects.getString("Account_balance");
               bal = true;
            /* double AccountBalance = Double.parseDouble(AccountBal);
             Mybalance = "₦" + String.format("%,.2f", AccountBalance); */  
            long value = Long.parseLong(AccountBal);
             DecimalFormat formatter = new DecimalFormat("#,###");
              Mybalance = "₦" + formatter.format(value) + ".00";
                           
             SetBalanceText();   
                     
            LinearLayout BodyLayout = new LinearLayout(dashboard_home.this);
            LinearLayout UpperLayout = new LinearLayout(dashboard_home.this);
            LinearLayout BottomLayout = new LinearLayout(dashboard_home.this);         
                     
             LinearLayout.LayoutParams bodyParam = new LinearLayout.LayoutParams(
             LinearLayout.LayoutParams.MATCH_PARENT,
             LinearLayout.LayoutParams.WRAP_CONTENT         
                     ); 
             bodyParam.setMargins(5,0,5,0);        
             BodyLayout.setLayoutParams(bodyParam);
             BodyLayout.setOrientation(LinearLayout.VERTICAL);
                     
                     
            ImageView UpperImage = new ImageView(dashboard_home.this);
            TextView upperTextView1 = new TextView(dashboard_home.this);
            TextView upperTextView2 = new TextView(dashboard_home.this);
                     
                     
            LinearLayout.LayoutParams upperParam = new LinearLayout.LayoutParams(
               LinearLayout.LayoutParams.MATCH_PARENT,
               LinearLayout.LayoutParams.WRAP_CONTENT       
                     );       
              UpperLayout.setLayoutParams(upperParam);
              UpperLayout.setOrientation(LinearLayout.HORIZONTAL);       
                     
            LinearLayout.LayoutParams ImageParam = new LinearLayout.LayoutParams(
               70,70    
                     ); 
               ImageParam.setMargins(5,0,0,0);      
                UpperImage.setLayoutParams(ImageParam);
                     
                     
        int imagePath = 0;
       int colorFilter = 0;
                     if (Type.equalsIgnoreCase("data purchase") || Type.equalsIgnoreCase("airtime purchase")) {
    String provider = Sender_acct_no.matches("\\d+") ? receiver_acct_no : Sender_acct_no;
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
} else if (Type.equalsIgnoreCase("transfer") || Type.equalsIgnoreCase("money request") || Type.equalsIgnoreCase("top up") || Type.equalsIgnoreCase("payment link")) {
    imagePath = R.drawable.ic_launcher;
} else {
    if (Type.equalsIgnoreCase("account statement")) {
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
    UpperImage.setImageBitmap(circularBitmap);
    if (colorFilter != 0) {
        UpperImage.setColorFilter(colorFilter, PorterDuff.Mode.SRC_IN);
    }
}         
          
      
        UpperLayout.addView(UpperImage);  
                     
      LinearLayout.LayoutParams upperParam1 = new LinearLayout.LayoutParams(
       LinearLayout.LayoutParams.WRAP_CONTENT,
       LinearLayout.LayoutParams.WRAP_CONTENT,1f             
                     );   
        upperParam.gravity = Gravity.CENTER;             
        upperTextView1.setLayoutParams(upperParam1);           
        upperTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        upperTextView1.setTypeface(null,Typeface.BOLD);
        upperTextView1.setGravity(Gravity.CENTER); 
        //upperTextView1.setTextColor(Color.BLACK);             
        upperTextView1.setText(FullName);             
        UpperLayout.addView(upperTextView1);
                     
        LinearLayout.LayoutParams upperParam2 = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.WRAP_CONTENT,
        LinearLayout.LayoutParams.WRAP_CONTENT             
                     );
        upperParam2.gravity = Gravity.RIGHT;
        upperParam2.setMargins(0,0,5,0);             
        upperTextView2.setLayoutParams(upperParam2);
        upperTextView2.setGravity(Gravity.RIGHT);             
        upperTextView2.setTextSize(TypedValue.COMPLEX_UNIT_SP,13);
        upperTextView2.setTypeface(null,Typeface.BOLD);               
        String  AnnoTation ="";
             switch(remark){
             case "- Debit":
             AnnoTation ="- ";
             upperTextView2.setTextColor(getResources().getColor(R.color.rgb_red));   
             break;
             case "+ Credit":
              AnnoTation ="+ ";  
             upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));                  
              break;
             case "- debit":
             AnnoTation ="- ";   
              upperTextView2.setTextColor(getResources().getColor(R.color.rgb_red));       
             break;
            case " + credit":
             AnnoTation ="+ "; 
            upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));      
             break;         
                 
             } 
           //  int AmountValue = Integer.parseInt(amount);
           //  String Amount = AnnoTation + "₦" + String.format("%,d", AmountValue) + ".00";    
            /* double AmountValue = Double.parseDouble(amount);
             String Amount = AnnoTation + "₦" + String.format("%,.2f", AmountValue);*/  
           long values = Long.parseLong(amount);
             DecimalFormat formatterX = new DecimalFormat("#,###");
             String formattedString = AnnoTation +  "₦" + formatterX.format(values) + ".00";
                             
           upperTextView2.setText(formattedString);
           UpperLayout.addView(upperTextView2);         
                     
 
        BottomLayout.setLayoutParams(upperParam);
        BottomLayout.setOrientation(LinearLayout.HORIZONTAL);              
                     
         TextView BottomText1 = new TextView(dashboard_home.this);
         TextView BottomText2 = new TextView(dashboard_home.this);
                     
                     
        LinearLayout.LayoutParams DateParam = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.WRAP_CONTENT,
          LinearLayout.LayoutParams.WRAP_CONTENT,1f
                     );           
       BottomText1.setLayoutParams(DateParam);              
       BottomText1.setTextSize(TypedValue.COMPLEX_UNIT_SP,13);
       //BottomText1.setTextColor(Color.BLACK);               
       BottomText1.setText(date_id);
        BottomLayout.addView(BottomText1);             
                     
            switch(status_remark){
             case "Successful":
             BottomText2.setTextColor(getResources().getColor(R.color.rgb_green));
                break;
                case "Failed":
             BottomText2.setTextColor(getResources().getColor(R.color.rgb_red));
                break;
             case "Pending":
            BottomText2.setTextColor(getResources().getColor(R.color.orange));
                break;
            default:
            BottomText2.setTextColor(getResources().getColor(R.color.rgb_green)); 
            }       
        LinearLayout.LayoutParams BottomParam2 = new LinearLayout.LayoutParams(
         LinearLayout.LayoutParams.WRAP_CONTENT,
         LinearLayout.LayoutParams.WRAP_CONTENT            
                     );   
        BottomParam2.setMargins(0,0,5,0);             
        BottomText2.setLayoutParams(BottomParam2);
        BottomText2.setGravity(Gravity.RIGHT);              
        BottomText2.setText(status_remark);              
        BottomLayout.addView(BottomText2);
                     
       View lastView = new View(dashboard_home.this);
        LinearLayout.LayoutParams lastParam = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,5
                     );            
        //lastView.setOrientation(LinearLayout.VERTICAL);         
       lastView.setLayoutParams(lastParam);
       lastView.setBackgroundColor(getResources().getColor(R.color.light_white));             
       
        int ID = Integer.parseInt(jsonObjects.optString("id"));
        BodyLayout.setId(ID);
       BodyLayout.setOnClickListener(new View.OnClickListener(){
        @Override
         public void onClick(View v){
          Intent intent = new Intent(dashboard_home.this,view_transaction.class);
              intent.putExtra("ID",ID); 
              intent.putExtra("Transaction_id", transaction_id);     
              startActivity(intent);  
                  
         }
       });             
                     
                     
        BodyLayout.addView(UpperLayout);
        BodyLayout.addView(BottomLayout);  
        BodyLayout.addView(lastView);             
        parentLayout.addView(BodyLayout); 
                    
                 } //END OF LOOP// 
                 
                 
                 
             }catch(Exception e){
                 error_message.setVisibility(View.VISIBLE);
                 error_message.setText("UnExpected error occured");
                 transactionTop.setVisibility(View.GONE);
                 Mybalance = "₦___";
             }

            }else if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(dashboard_home.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
      transactionTop.setVisibility(View.GONE);
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error: " + jsonObject.getString("status_message"));   
       Mybalance = "₦___";
            }

        } catch (Exception e) {
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error:Unknown error occured while completing request");      
       Mybalance = "₦___";
        }
    }

    @Override
    public void onFailure(String error) {
        RemoveAnimation();
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);     
      transactionTop.setVisibility(View.GONE);
       SetBalanceText();
      Mybalance = "₦___";      
    }
});  
             
             
}
         
   
    


private static final int REQUEST_NOTIFICATION_PERMISSION = 1;
private boolean permissionRequested = false;

@Override
protected void onStart() {
    super.onStart();
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED && !permissionRequested) {
            requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, REQUEST_NOTIFICATION_PERMISSION);
            permissionRequested = true;
        } else if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
            startService();
        }
    } else {
        startService();
    }
}

@Override
public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    if (requestCode == REQUEST_NOTIFICATION_PERMISSION) {
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startService();
        }
    }
}

private void startService() {
    Intent intent = new Intent(this, NotificationService.class);
    startService(intent);
}
   private Button submitPaste,cancelPaste;
   private LinearLayout pasteLayout;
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
    
    SessionVerifier verifier = new SessionVerifier(dashboard_home.this);
if (verifier.verifySession()) {
    //DO NOTHING
}else{
    Intent intent = new Intent(dashboard_home.this, MainActivity.class);
    startActivity(intent);
}
       session_checker checker = new session_checker(dashboard_home.this);
        checker.checkSession();
        SendRequest();
        ThemeManager.setTheme(this);
        ThemeStatus = ThemeManager.CurrentStatus;
        changeTheme();
        swipeDetector = new SwipeDetector(this, this);
        ScrollView scrollView = findViewById(R.id.MasterLayout);
       scrollView.setOnTouchListener(new View.OnTouchListener() {
    @Override
    public boolean onTouch(View v, MotionEvent event) {
        return swipeDetector.gestureDetector.onTouchEvent(event);
    }
});
    
    AutoPasteManager autoPasteManager = new AutoPasteManager(this, new AutoPasteManager.ClipboardCallback() {
    @Override
    public void onClipboardChanged(String number) {
        FetchAccount(number);
        CustomToast.show(dashboard_home.this, "No " + number);
    }
});
autoPasteManager.MyClipboard();
    if(Refresh){
    Refresh = false;    
     SendRequest();   
    }
    
   }
   private void FetchAccount(String number){
 TextView CpAccountNumber = findViewById(R.id.CpAccountNumber);    
 TextView AccountName = findViewById(R.id.AccountName);
  submitPaste   = findViewById(R.id.submitPaste);
 cancelPaste = findViewById(R.id.cancelPaste);   
 pasteLayout = findViewById(R.id.pasteLayout);
 fetch_user_data FetchUserData = new fetch_user_data(dashboard_home.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/account_details.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("Account_number", number);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
        @Override
        public void onSuccess(String response) {
            try{
            JSONObject jsonObject = new JSONObject(response);
                int state_code = jsonObject.getInt("status_code");
                if(state_code == 200){ 
            String Full_name = jsonObject.getString("Full_name");
            String Account_number = jsonObject.getString("Account_number");
            CpAccountNumber.setText(Account_number);
            AccountName.setText(Full_name);
            pasteLayout.setVisibility(View.VISIBLE);             
            submitPaste.setOnClickListener(new View.OnClickListener(){
           @Override
           public void onClick(View v){
            Intent intent = new Intent(dashboard_home.this,transfer_final.class);
            intent.putExtra("Account_number", Account_number);   
               startActivity(intent);
           }   
            });        
                    
          cancelPaste.setOnClickListener(new View.OnClickListener(){
         @Override
         public void onClick(View v){
        pasteLayout.setVisibility(View.GONE);     
         }     
          });          
                }else{}       
                
            }catch(Exception e){
                CustomToast.show(dashboard_home.this, " Error" + e.getMessage()+ response);
            }      
                
        }
        
       @Override
        public void onFailure(String error) {
        CustomToast.show(dashboard_home.this,  error);
         }
    });      
   }
    
    
    private void SetBalanceText(){
       SharedPreferences checker = getSharedPreferences("visibility", MODE_PRIVATE);
          String value = checker.getString("visibility", "show");
        
       String Actual_balance; 
        if(bal){
        Actual_balance = Mybalance; 
        amount.setText("₦0.00");          
        }else{
          Actual_balance = "₦___";
          amount.setText("₦___");      
        }
      if (value.equals("show")) {
    
     balance.setText(Actual_balance);
     amount.setText("₦0.00");     
    bal_toggle.setImageResource(R.drawable.visibility_on);
    parentLayout.setVisibility(View.VISIBLE);
    transactionTop.setVisibility(View.VISIBLE);
     } else if (value.equals("hide")) {
   // balance.setVisibility(View.GONE);
    bal_toggle.setImageResource(R.drawable.visibility_off);
    balance.setText("* * *");
    amount.setText("* * *");       
    parentLayout.setVisibility(View.GONE);
    transactionTop.setVisibility(View.GONE);    
    } else {
        balance.setText(Actual_balance);
        amount.setText("₦0.00");  
      bal_toggle.setImageResource(R.drawable.visibility_on);
    parentLayout.setVisibility(View.VISIBLE);
    transactionTop.setVisibility(View.VISIBLE);
}

      bal_toggle.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        SharedPreferences verify = getSharedPreferences("visibility", MODE_PRIVATE);
        String data = verify.getString("visibility", "show");

        SharedPreferences.Editor editor = verify.edit();

        if (data.equals("show")) {
           // balance.setVisibility(View.GONE);
            bal_toggle.setImageResource(R.drawable.visibility_off);
            balance.setText("* * *");
            amount.setText("* * *");  
            editor.putString("visibility", "hide");
            parentLayout.setVisibility(View.GONE);
            transactionTop.setVisibility(View.GONE);
        } else {
          //  balance.setVisibility(View.VISIBLE);
            bal_toggle.setImageResource(R.drawable.visibility_on);
            editor.putString("visibility", "show");
                balance.setText(Actual_balance);
                amount.setText("₦0.00");  
               parentLayout.setVisibility(View.VISIBLE);
               transactionTop.setVisibility(View.VISIBLE);
         
        }

        editor.apply();
    }
});
      
        
        
        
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