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
import android.view.Gravity;
import android.text.Layout;
import android.content.Context;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.Random;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import android.util.Log;
import android.graphics.Typeface;
import android.os.Handler;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.util.TypedValue;
import android.widget.TextView;
import android.view.View;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import android.content.pm.PackageManager;
import android.Manifest;

public class chat_menu extends Activity {

    private Button button;
    private TextView textView;
    private TextView welcomeMessage;
    private ImageView profileIcon;
    private TextView transaction_btn;
     private LinearLayout message;   
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.chat_menu);
 //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

       Window window = getWindow();
       window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
       window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
        
    LinearLayout start_convo = findViewById(R.id.start_convo);
    
    start_convo.setOnClickListener(new View.OnClickListener(){
        
      @Override
     public void onClick(View v){
       Intent chat_menuItent = new Intent(chat_menu.this,chat_box.class);
         startActivity(chat_menuItent);
         
     }        
    });
            
        
      ImageView close_page= findViewById(R.id.close_page);
        
        close_page.setOnClickListener(new View.OnClickListener(){
            
          @Override
          public void onClick(View v){
              finish();
          }       
        });
        
       ImageView forward_btn= findViewById(R.id.forward_btn);
      forward_btn.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
    //END OF ONCREATE FUNCTION//
    }  
   
//GET LAST MESSAGE FROM SHAREDPREFRENCE//

 //NEW FUCNTION // 
  
  
public void RetriveMessage(){
    try {
        SharedPreferences sharedPreferences = getSharedPreferences("chat_cache", MODE_PRIVATE);
        int chatSize = sharedPreferences.getInt("chat_size", 0);
        LinearLayout parent_layout = findViewById(R.id.message);
        parent_layout.removeAllViews(); // Clear the layout before adding new views

        if(chatSize > 0) {
            String message = sharedPreferences.getString("chat_message_" + (chatSize - 1), "");
            String messageType = sharedPreferences.getString("chat_message_type_" + (chatSize - 1), "Text");
            String messageStatus = sharedPreferences.getString("chat_message_status_" + (chatSize - 1), "Sent");
            long timestamp = Long.parseLong(sharedPreferences.getString("chat_timestamp_" + (chatSize - 1), String.valueOf(System.currentTimeMillis())));

            if (messageType.equals("Text")) {
                // 
           TextView textView = new TextView(chat_menu.this);
               
              if (message.length() > 30) {
              textView.setText(message.substring(0, 30) + "...");
                   } else {
              textView.setText(message);
               }
               LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                );
                textViewParams.gravity = Gravity.LEFT;
                textViewParams.setMargins((int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 25, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics()), 0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics()));
                textView.setLayoutParams(textViewParams);
                parent_layout.addView(textView);
           
              
              
            } else if (messageType.equals("Image")) {
                // 
              TextView textView = new TextView(chat_menu.this);
                textView.setText("Sent an Image");
                textView.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics()));
                textView.setTextColor(Color.GRAY);
                LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(
               LinearLayout.LayoutParams.WRAP_CONTENT,
               LinearLayout.LayoutParams.WRAP_CONTENT
                 );
              textViewParams.setMargins(
             (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 25, getResources().getDisplayMetrics()),
              0,
              0,
             (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics())
               );
                  textView.setLayoutParams(textViewParams);
               parent_layout.addView(textView);
               // parent_layout.addView(textView);
                
                ImageView imageView = new ImageView(chat_menu.this);
                imageView.setImageResource(R.drawable.image_logo);
                LinearLayout.LayoutParams imageViewParams = new LinearLayout.LayoutParams(
               (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()),
              (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics())
               );
                imageViewParams.setMargins(
                (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 25, getResources().getDisplayMetrics()),
                 0,
                  0,
               (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics())
                  );
               imageView.setLayoutParams(imageViewParams);
                parent_layout.addView(imageView);
      
            } else if (messageType.equals("Audio")) {
                TextView textView = new TextView(chat_menu.this);
                textView.setText("Sent an audio ");
                textView.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics()));
                textView.setTextColor(Color.GRAY);
                LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                textViewParams.setMargins(
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 25, getResources().getDisplayMetrics()),
                        0,
                        0,
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics())
                );
                textView.setLayoutParams(textViewParams);
                parent_layout.addView(textView);

                ImageView audioImageView = new ImageView(chat_menu.this);
                audioImageView.setImageResource(R.drawable.audio_file);
                LinearLayout.LayoutParams audioImageViewParams = new LinearLayout.LayoutParams(
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()),
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics())
                );
                audioImageViewParams.setMargins(
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 25, getResources().getDisplayMetrics()),
                        0,
                        0,
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics())
                );
                audioImageView.setLayoutParams(audioImageViewParams);
                parent_layout.addView(audioImageView);
            }else if (messageType.equals("Pdf")) {
    // TextView textView = new TextView(chat_menu.this);
    TextView textView = new TextView(chat_menu.this);
    textView.setText("Sent a pdf file");
    textView.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics()));
    textView.setTextColor(Color.GRAY);
    LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
    );
    textViewParams.setMargins(
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 25, getResources().getDisplayMetrics()),
            0,
            0,
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics())
    );
    textView.setLayoutParams(textViewParams);
    parent_layout.addView(textView);

    ImageView imageView = new ImageView(chat_menu.this);
    imageView.setImageResource(R.drawable.pdf_logo); // Replace with your pdf logo
    LinearLayout.LayoutParams imageViewParams = new LinearLayout.LayoutParams(
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()),
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics())
    );
    imageViewParams.setMargins(
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 25, getResources().getDisplayMetrics()),
            0,
            0,
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics())
    );
    imageView.setLayoutParams(imageViewParams);
    parent_layout.addView(imageView);
}

            // existing code for time ago and message status
        
            TextView timeAgoTextView = new TextView(chat_menu.this);
            timeAgoTextView.setText(getTimeAgo(timestamp));
            timeAgoTextView.setTextColor(getResources().getColor(R.color.navy_blue));
            timeAgoTextView.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics()));
            LinearLayout.LayoutParams timeAgoTextViewParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            timeAgoTextViewParams.gravity = Gravity.RIGHT;
            timeAgoTextView.setLayoutParams(timeAgoTextViewParams);
          timeAgoTextViewParams.gravity = Gravity.RIGHT;
          timeAgoTextViewParams.setMargins((int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 15, getResources().getDisplayMetrics()), 0, 0, 0);
           // parent_layout.addView(timeAgoTextView);
            
            ImageView message_status_image = new ImageView(chat_menu.this); 
          if (messageStatus.equals("Sent")) {
    message_status_image.setImageResource(R.drawable.message_sent);
} else if (messageStatus.equals("Delivered")) {
    message_status_image.setImageResource(R.drawable.message_delivered);
} else if (messageStatus.equals("Read")) {
    message_status_image.setImageResource(R.drawable.message_delivered);
    message_status_image.setColorFilter(Color.parseColor("#008000"),PorterDuff.Mode.SRC_IN);
         
}
/*LinearLayout.LayoutParams message_status_imageParams = new LinearLayout.LayoutParams(
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 15, getResources().getDisplayMetrics()),
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 15, getResources().getDisplayMetrics())
);
message_status_imageParams.gravity = Gravity.RIGHT;
message_status_image.setLayoutParams(message_status_imageParams);
          
   parent_layout.addView(message_status_image);
  parent_layout.addView(timeAgoTextView);
     */
          LinearLayout.LayoutParams message_status_imageParams = new LinearLayout.LayoutParams(
        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 15, getResources().getDisplayMetrics()),
        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 15, getResources().getDisplayMetrics())
);
message_status_imageParams.gravity = Gravity.RIGHT;
message_status_imageParams.setMargins(
        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics()),
        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics()),
        0,
        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, -8, getResources().getDisplayMetrics())
);
message_status_image.setLayoutParams(message_status_imageParams);
parent_layout.addView(message_status_image);
parent_layout.addView(timeAgoTextView);
          
        }
    } catch (Exception e) {
        Log.e("Error", e.getMessage());
    }
    //CustomToast.show(chat_menu.this, "Message reloading, please wait...");
          
          //END OF RETRIVEING STORED MESSAGE DATA// 
  
}
      
     //CODE TO GROUP MESSAGE BY SENDER AND RECIEVER ID//
  /*
  LinearLayout messageContainer = findViewById(R.id.message_container);

for (each group of messages) {
    LinearLayout groupLayout = new LinearLayout(this);
    groupLayout.setOrientation(LinearLayout.VERTICAL);

    // Add messages to the group layout
    for (each message in the group) {
        TextView messageText = new TextView(this);
        messageText.setText(message);
        groupLayout.addView(messageText);
    }

    messageContainer.addView(groupLayout);
} 
   */   
      
    
/// Method to get time ago
private String getTimeAgo(long timestamp) {
    long diff = System.currentTimeMillis() - timestamp;
    long second = 1000;
    long minute = second * 60;
    long hour = minute * 60;
    long day = hour * 24;
    long week = day * 7;

    if (diff < minute) {
        return "just now";
    } else if (diff < hour) {
        return (diff / minute) + "m ago";
    } else if (diff < day) {
        return (diff / hour) + "h ago";
    } else if (diff < week) {
        return (diff / day) + "d ago";
    } else {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM");
        return dateFormat.format(new Date(timestamp));
    }
}
// Method to check if the time is today
private boolean isToday(long time) {
    Calendar calendar = Calendar.getInstance();
    calendar.setTimeInMillis(time);
    Calendar today = Calendar.getInstance();
    return calendar.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
           calendar.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR);
}
  
      @Override
public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    if (requestCode == 1) {
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // Permission granted, you can record audio now
            CustomToast.show(chat_menu.this, "Permisson granted");
        } else {
            // Permission denied, you can't record audio
            CustomToast.show(chat_menu.this, "Permisson not granted: Errro");
     
        }
    }
}
   
    @Override
    protected void onResume() {
        super.onResume();
        RetriveMessage();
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