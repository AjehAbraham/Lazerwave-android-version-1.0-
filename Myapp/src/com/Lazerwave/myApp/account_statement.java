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
import android.view.WindowManager;
import android.app.ActionBar;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.widget.DatePicker;
import java.util.Calendar;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;

public class account_statement extends Activity {
       private TextView start_date;
       private TextView end_date;
       private boolean ThemeStatus;
       private ImageView   close_page; 
       private Calendar startCalendar;
       private Calendar endCalendar;
       private boolean isStartDateSelected = false;

        @Override
    protected void onCreate(Bundle savedInstanceState) {
          ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.account_statement);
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
           
      /* ImageView tier_1 = findViewById(R.id.tier_1);
         tier_1.setColorFilter(Color.parseColor("#FFFFFF"),PorterDuff.Mode.SRC_IN);
       ImageView tier_2 = findViewById(R.id.tier_2);
         tier_2.setColorFilter(Color.parseColor("#FFFFFF"),PorterDuff.Mode.SRC_IN);
        ImageView tier_3 = findViewById(R.id.tier_3);
       tier_3.setColorFilter(Color.parseColor("#FFFFFF"),PorterDuff.Mode.SRC_IN);
         */          
           


       Button  startDate_btn = findViewById(R.id.startDate_btn);
         start_date = findViewById(R.id.start_date);

        startDate_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });
    

   Button  endDate_btn = findViewById(R.id.endDate_btn);
         end_date = findViewById(R.id.end_date);

        endDate_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog2();
             
            }
        });
    
    
 
     //START DATE BUTTON//
      /*Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.calender);
      Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, dpToPx(25), dpToPx(25), false);
      Drawable drawable = new BitmapDrawable(getResources(), scaledBitmap);
      drawable = drawable.mutate(); 
      drawable.setColorFilter(Color.parseColor("#FFFFFF"), PorterDuff.Mode.SRC_IN);
      startDate_btn.setCompoundDrawablesWithIntrinsicBounds(null, null, drawable, null);
 
     //END DATE BUTTON//
       Bitmap map = BitmapFactory.decodeResource(getResources(), R.drawable.calender);
       Bitmap scaled = Bitmap.createScaledBitmap(map, dpToPx(25), dpToPx(25), false);
       Drawable drawZ = new BitmapDrawable(getResources(), scaled);
       drawZ = drawZ.mutate(); //
       drawZ.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);
       endDate_btn.setCompoundDrawablesWithIntrinsicBounds(null, null, drawZ, null);
     */
          changeTheme();     
           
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
      
       
 
     
    
   private void showDatePickerDialog() {
    startCalendar = Calendar.getInstance();
    int year = startCalendar.get(Calendar.YEAR);
    int month = startCalendar.get(Calendar.MONTH);
    int day = startCalendar.get(Calendar.DAY_OF_MONTH);

    DatePickerDialog datePickerDialog = new DatePickerDialog(this, 
        R.style.MyDatePickerDialogTheme, 
        new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                startCalendar.set(year, month, dayOfMonth);
                String date = dayOfMonth + "/" + (month + 1) + "/" + year;
                start_date.setText(date);
                isStartDateSelected = true;
            }
        }, year, month, day);

    datePickerDialog.show();
}

     private void showDatePickerDialog2() {
    if (isStartDateSelected) {
        endCalendar = Calendar.getInstance();
        int year = endCalendar.get(Calendar.YEAR);
        int month = endCalendar.get(Calendar.MONTH);
        int day = endCalendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, 
            R.style.MyDatePickerDialogTheme, 
            new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    endCalendar.set(year, month, dayOfMonth);
                    if (endCalendar.before(startCalendar)) {
                        Toast.makeText(account_statement.this, "End date cannot be less than start date", Toast.LENGTH_SHORT).show();
                    } else {
                        String date = dayOfMonth + "/" + (month + 1) + "/" + year;
                        end_date.setText(date);
                    }
                }
            }, year, month, day);

        datePickerDialog.getDatePicker().setMinDate(startCalendar.getTimeInMillis());
        datePickerDialog.show();
    } else {
        Toast.makeText(account_statement.this, "Please select start date first", Toast.LENGTH_SHORT).show();
    }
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


