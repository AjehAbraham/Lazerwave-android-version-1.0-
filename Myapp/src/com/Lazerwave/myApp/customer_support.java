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
import com.Lazerwave.myApp.R;
import android.os.Handler;

public class customer_support extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.customer_support);

        //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.navy_blue));

        TextView start_convo = findViewById(R.id.start_convo);
        //MESSAGE IMAGE
        Bitmap bitmaps = BitmapFactory.decodeResource(getResources(), R.drawable.message_logo);
        Bitmap scaledBitmaps = Bitmap.createScaledBitmap(bitmaps, dpToPx(25), dpToPx(25), false);
        Drawable drawables = new BitmapDrawable(getResources(), scaledBitmaps);
        start_convo.setCompoundDrawablesWithIntrinsicBounds(null, null, drawables, null);
        Drawable drawabless = start_convo.getCompoundDrawables()[2];
        drawabless.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);
        start_convo.setCompoundDrawablesWithIntrinsicBounds(null, null, drawabless, null);

        //HELP BUTTON//
        TextView help_info = findViewById(R.id.help_info);
        Bitmap bitmapp = BitmapFactory.decodeResource(getResources(), R.drawable.info_logo);
        Bitmap scaledBitmapss = Bitmap.createScaledBitmap(bitmapp, dpToPx(25), dpToPx(25), false);
        Drawable draw = new BitmapDrawable(getResources(), scaledBitmapss);
        help_info.setCompoundDrawablesWithIntrinsicBounds(null, null, draw, null);
        Drawable draws = help_info.getCompoundDrawables()[2];
        draws.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);
        help_info.setCompoundDrawablesWithIntrinsicBounds(null, null, draws, null);

        TextView chat_btn = findViewById(R.id.chat_btn);
        Bitmap map = BitmapFactory.decodeResource(getResources(), R.drawable.chat_logo);
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(map, dpToPx(25), dpToPx(25), false);
        Drawable drawZ = new BitmapDrawable(getResources(), scaledBitmap);
        chat_btn.setCompoundDrawablesWithIntrinsicBounds(null, null, drawZ, null);
        Drawable drawZs = chat_btn.getCompoundDrawables()[2];
        drawZs.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);
        chat_btn.setCompoundDrawablesWithIntrinsicBounds(null, null, drawZs, null);

        start_convo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent chat_menuItent = new Intent(customer_support.this, chat_menu.class);
                startActivity(chat_menuItent);
            }
        });
        
        LinearLayout open_chat_btn = findViewById(R.id.open_chat_btn);
       chat_btn.setOnClickListener(new View.OnClickListener(){
        @Override 
        public void onClick(View v){
            Intent chatIntent = new Intent(customer_support.this, chat_box.class);
            startActivity(chatIntent);
        }       
       });
        
       ImageView close_page = findViewById(R.id.close_page);
        
     close_page.setOnClickListener(new View.OnClickListener(){
       @Override
       public void onClick(View v){
           finish();
       }     
     });
        
      help_info.setOnClickListener(new View.OnClickListener(){
     @Override
     public void onClick(View v){
         Intent helpIntent = new Intent(customer_support.this, help.class);
         startActivity(helpIntent);
     }     
      });
        
        
      ImageView  chat_bubble_image = findViewById(R.id.chat_bubble_image);
      chat_bubble_image.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
         
        
        
    }

    public int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round((float) dp * density);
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