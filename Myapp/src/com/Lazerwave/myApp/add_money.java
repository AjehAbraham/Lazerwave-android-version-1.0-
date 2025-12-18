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
//mport android.core.graphics.drawable.DrawableCompact:
//mport androidx.core
import android.os.Handler;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.LinearLayout;


public class add_money extends Activity {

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
        setContentView(R.layout.add_money_activity);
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
       
    fetch_user_data FetchUserData = new fetch_user_data(add_money.this);
    FetchUserData.UserData();
    String AccountNumber = FetchUserData.Acct_no;
        
        moneyRequest_image = findViewById(R.id.moneyReauest_image);
        cash_image = findViewById(R.id.cash_image);
        qr_image = findViewById(R.id.qr_image);
        bank_image = findViewById(R.id.bank_image);
        card_image = findViewById(R.id.card_image);
          
      moneyRequest_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN); 
     cash_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);       
     qr_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);       
      bank_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);;
      card_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);       
        
        // FUNCTION TO COPY ACCOUNT NUMBER
        Acct_No = findViewById(R.id.Acct_No);
        cp_btn = findViewById(R.id.cp_btn);
        Share_btn = findViewById(R.id.share_btn); 
      
       Acct_No.setText(AccountNumber);
       
        cp_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = AccountNumber;
                android.content.ClipboardManager clipboard = (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                android.content.ClipData clip = android.content.ClipData.newPlainText("copied number ", text);
                clipboard.setPrimaryClip(clip);
                CustomToast.show(add_money.this, "Account number copied to clipboard" );
                cp_btn.setText("Copied");
            }
        });

        Share_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String content = "Lazerwave Account Details \nBank: Lazerwave\nAccount Number: 2214309998\nAccount Name: AJEH ABRAHAM";
                shareContent(add_money.this,content);
            }
        });
        
      LinearLayout nav_tab_4 = findViewById(R.id.nav_tab_4);
      LinearLayout nav_tab_5 = findViewById(R.id.nav_tab_5);
      LinearLayout nav_tab_6 = findViewById(R.id.nav_tab_6);
      LinearLayout nav_tab_7 = findViewById(R.id.nav_tab_7);        
      LinearLayout nav_tab_8 = findViewById(R.id.nav_tab_8);
        
      nav_tab_4.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      Intent intent = new Intent(add_money.this, money_request.class);
        startActivity(intent);  
      } 
      }); 
        
        nav_tab_5.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      Intent intent = new Intent(add_money.this, webView.class);
        startActivity(intent);  
      } 
      });    
        nav_tab_6.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      Intent intent = new Intent(add_money.this, webView.class);
        startActivity(intent);  
      } 
      });
        
   nav_tab_7.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      Intent intent = new Intent(add_money.this, qr_code_generator.class);
        startActivity(intent);  
      } 
      });    
        nav_tab_8.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      Intent intent = new Intent(add_money.this, payment_link.class);
        startActivity(intent);  
      } 
      });      
    link_image = findViewById(R.id.link_image);   
     link_image.setColorFilter(getResources().getColor(R.color.navy_blue),PorterDuff.Mode.SRC_IN);  
        
        changeTheme();
    }

    public void shareContent(Context context, String content) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        //shareIntent.putExtra(Intent.EXTRA_SUBJECT, title);
        shareIntent.putExtra(Intent.EXTRA_TEXT, content);

        try {
            context.startActivity(Intent.createChooser(shareIntent, "Share via"));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(context, "No app found to share content", Toast.LENGTH_SHORT).show();
        }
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
    
       private void changeTheme(){
       if(ThemeStatus){
      moneyRequest_image.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);     
      qr_image.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      cash_image.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      bank_image.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      card_image.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);           
       close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
     link_image.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);  
              
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);
      qr_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
      cash_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
      bank_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
      card_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN); 
      moneyRequest_image.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
      link_image.setColorFilter(getResources().getColor(R.color.navy_blue),PorterDuff.Mode.SRC_IN);  
                    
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
