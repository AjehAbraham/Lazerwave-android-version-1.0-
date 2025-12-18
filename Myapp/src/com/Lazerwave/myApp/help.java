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

public class help extends Activity {
   
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.help);
 //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

    Window window = getWindow();
    window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
    window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
        
      
  ImageView CloseBtn = findViewById(R.id.close_page);
          
    CloseBtn.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
     CloseBtn.setOnClickListener(new View.OnClickListener(){
        @Override
      public void onClick(View v) {
      finish();                   
      }             
     });
   

                 
 
     /*  TextView  info_important = findViewById(R.id.info_important);       
                 
     Bitmap bitmaps = BitmapFactory.decodeResource(getResources(), R.drawable.info_logo);
     Bitmap scaledBitmaps = Bitmap.createScaledBitmap(bitmaps, dpToPx(22), dpToPx(22), false);
     Drawable drawables = new BitmapDrawable(getResources(), scaledBitmaps); 
     info_important.setCompoundDrawablesWithIntrinsicBounds(drawables, null, null, null);

    ImageView message_status = findViewById(R.id.message_status);
    message_status.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
                   
         */        
      /*  TextView help_menu = findViewById(R.id.help_menu);
        TextView  dropdown = findViewById(R.id.dropdown);
           
           for (i =0,i > help_menu, i++){
              
           }*/
       
    }
             
             
    public int dpToPx (int dp){
    float density = getResources().getDisplayMetrics().density;
    return Math.round((float) dp * density);
        }
   
   
   private boolean doubleBackToExitPressedOnce = false;

@Override
public void onBackPressed() {
    if (doubleBackToExitPressedOnce) {
        super.onBackPressed();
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