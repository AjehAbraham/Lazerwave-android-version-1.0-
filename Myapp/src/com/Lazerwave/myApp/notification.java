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




public class notification extends Activity implements SwipeDetector.SwipeListener {
    private boolean ThemeStatus;
    private SwipeDetector swipeDetector;
    private ImageView close_page;
    private ScrollView MasterLayout;
    private LinearLayout parentLayout,LoaderLayoutMain;
    private TextView error_message;
    private ImageView loader_Image ;
    private boolean LoaderStatus;
    private String Type;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.notification);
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
             
     MasterLayout = findViewById(R.id.MasterLayout);
        
    Button button1 = findViewById(R.id.button1);
    Button button2 = findViewById(R.id.button2);
    Button button3 = findViewById(R.id.button3);        
    button1.setSelected(true); 
    button1.setTextColor(Color.WHITE);
     FetchDetails();        
     button1.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
       button1.setSelected(true);  
       button2.setSelected(false); 
       button3.setSelected(false);
       button1.setTextColor(Color.WHITE); 
       button2.setTextColor(Color.BLACK);  
       button3.setTextColor(Color.BLACK);
       Type = "Transaction";  
       FetchDetails();
                 
      }   
     });  
    button2.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
       button1.setSelected(false);  
       button2.setSelected(true); 
       button3.setSelected(false); 
       button2.setTextColor(Color.WHITE); 
       button1.setTextColor(Color.BLACK);  
       button3.setTextColor(Color.BLACK);
       Type = "Service";
       FetchDetails(); 
      }   
     });     
        
   button3.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
       button1.setSelected(false);  
       button2.setSelected(false); 
       button3.setSelected(true); 
       button3.setTextColor(Color.WHITE); 
       button2.setTextColor(Color.BLACK);  
       button1.setTextColor(Color.BLACK);
          
       Type = "Activities";   
        FetchDetails();
               
      }   
     });
    error_message = findViewById(R.id.error_message);
    parentLayout  = findViewById(R.id.parentLayout);        
    loader_Image = findViewById(R.id.loader_Image); 
    LoaderLayoutMain = findViewById(R.id.LoaderLayoutMain);         
    FetchDetails(); 
        
    } 
    
    /*public void allButton() {
    for (int i = 0; i < MasterLayout.getChildCount(); i++) {
        View child = AllLinearLayout.getChildAt(i);
        if (child instanceof LinearLayout) {
            child.setBackgroundResource(0);
            child.setBackgroundColor(getResources().getColor(R.color.white_stain));
        }
    }*/
    
    
    private void changeTheme(){
       if(ThemeStatus){
       }
    }
    @Override
      public void onSwipeDown(){
          
     LoaderLayoutMain.setVisibility(View.VISIBLE);
      LoaderLayoutMain.setZ(10f);          
      LoaderLayoutMain.animate()
     .translationY((150))
     .setDuration(500)
     .start();
     Animation animation = AnimationUtils.loadAnimation(this, R.anim.rotate_infinite);
     loader_Image.startAnimation(animation);          
      FetchDetails();    
   
}
    
  private void RemoveAnimation(){
      new Handler().postDelayed(new Runnable(){
       @Override
       public void run() {
     LoaderLayoutMain.animate()
     .translationY((0))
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

    
    
   private void  FetchDetails(){
       if(Type == null || Type.equals("")){
           Type = "Transaction";
       }  
    fetch_user_data FetchUserData = new fetch_user_data(notification.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/fetch_notification.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("type",Type);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
      RemoveAnimation();
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error: " + response);   
        parentLayout.removeAllViews();
        try {
          JSONObject jsonObjects = new JSONObject(response);
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
            error_message.setVisibility(View.GONE); 
            error_message.setText("");                
             
            JSONArray jsonArray = jsonObjects.getJSONArray("data");
                for(int i = 0; i < jsonArray.length(); i++){
            JSONObject jsonObject = jsonArray.getJSONObject(i);     
            String header = jsonObject.getString("header");
             String message = jsonObject.getString("message");
             String date = jsonObject.getString("date");
             String type = jsonObject.getString("type");      
             String ID = jsonObject.getString("id");
            LinearLayout BodyLayout = new LinearLayout(notification.this);
            LinearLayout UpperLayout = new LinearLayout(notification.this);
            LinearLayout BottomLayout = new LinearLayout(notification.this);
            ImageView image = new ImageView(notification.this);
            TextView upperText = new TextView(notification.this);
            TextView middleText = new TextView(notification.this);
            View lineView = new View(notification.this);
            TextView bottomText = new TextView(notification.this);
            TextView bottomText2 = new TextView(notification.this);  
             LinearLayout.LayoutParams BodyParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              LinearLayout.LayoutParams.WRAP_CONTENT      
                    ); 
              BodyParam.setMargins(8,8,8,8);
              BodyLayout.setElevation(20);
              int padding = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics());
              BodyLayout.setPadding(padding, padding, padding, padding); 
              BodyLayout.setLayoutParams(BodyParam); 
              BodyLayout.setOrientation(LinearLayout.VERTICAL);     
              
            
              LinearLayout.LayoutParams UpperParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              LinearLayout.LayoutParams.WRAP_CONTENT      
                    );       
             UpperParam.setMargins(0,0,0,10);      
             UpperLayout.setLayoutParams(UpperParam);
             UpperLayout.setOrientation(LinearLayout.HORIZONTAL);       
                    
             LinearLayout.LayoutParams ImageParam = new LinearLayout.LayoutParams(
              50,
              50      
                    );              
             image.setLayoutParams(ImageParam);       
             image.setImageResource(R.drawable.ic_launcher);         
                 
                    
             LinearLayout.LayoutParams UpperTextParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.WRAP_CONTENT,
              LinearLayout.LayoutParams.WRAP_CONTENT      
                    );               
             UpperTextParam.setMargins(5,0,0,0); 
              upperText.setLayoutParams(UpperTextParam);                    
             upperText.setTypeface(null,Typeface.BOLD);       
             upperText.setTextSize(TypedValue.COMPLEX_UNIT_SP,18);        
             upperText.setText(header);       
             UpperLayout.addView(image);
             UpperLayout.addView(upperText);
             BodyLayout.addView(UpperLayout); 
                          LinearLayout.LayoutParams middleTextParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              LinearLayout.LayoutParams.WRAP_CONTENT      
                    ); 
             middleTextParam.setMargins(0,15,0,15);       
             middleText.setLayoutParams(middleTextParam);        
             middleText.setText(message);        
             middleText.setTextColor(getResources().getColor(R.color.lighter_grey));
             middleText.setGravity(Gravity.CENTER);        
             BodyLayout.addView(middleText);       
                    
             LinearLayout.LayoutParams viewParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              3      
                    );  
             viewParam.setMargins(5,10,5,10);       
             lineView.setLayoutParams(viewParam);      
             lineView.setBackgroundColor(getResources().getColor(R.color.light_white)); 
             BodyLayout.addView(lineView);        
                    
              LinearLayout.LayoutParams BottonParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              LinearLayout.LayoutParams.WRAP_CONTENT      
                    ); 
               BottomLayout.setOrientation(LinearLayout.HORIZONTAL);    
              BottomLayout.setLayoutParams(BottonParam);  
                    
              LinearLayout.LayoutParams bottomTextParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.WRAP_CONTENT,
              LinearLayout.LayoutParams.WRAP_CONTENT,1f      
                    );           
             bottomTextParam.setMargins(0,15,0,15);       
             bottomText.setLayoutParams(bottomTextParam);   
             bottomText.setTextSize(TypedValue.COMPLEX_UNIT_SP,15);        
             bottomText.setText(date);       
                    
             LinearLayout.LayoutParams bottomTextParam2= new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.WRAP_CONTENT,
              LinearLayout.LayoutParams.WRAP_CONTENT     
                    );           
              bottomTextParam2.gravity = Gravity.RIGHT;  
              bottomTextParam2.setMargins(0,0,5,0);
              bottomText2.setLayoutParams(bottomTextParam2);                    
              bottomText2.setText("View");      
              bottomText2.setTypeface(null,Typeface.BOLD);
              bottomText2.setTextSize(TypedValue.COMPLEX_UNIT_SP,15);       
              bottomText2.setGravity(Gravity.RIGHT);      
              Drawable drawable = getDrawable(R.drawable.forward_logo);
             drawable.setBounds(0, 0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()), 
             (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()));
             drawable.setColorFilter(getResources().getColor(R.color.navy_blue),PorterDuff.Mode.SRC_IN);        
             bottomText2.setCompoundDrawables(null, null, drawable, null);      
             bottomText2.setCompoundDrawablePadding(padding);       
            
              View lineView2 = new View(notification.this);     
                    
                    LinearLayout.LayoutParams view2Param = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              3      
                    );  
             view2Param.setMargins(5,10,5,10);       
             lineView2.setLayoutParams(view2Param);      
             lineView2.setBackgroundColor(getResources().getColor(R.color.light_white)); 
                    
            bottomText2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
             Intent intentView = new Intent(notification.this, view_notification.class);
             intentView.putExtra("id",ID);
             intentView.putExtra("type",Type);    
             startActivity(intentView);
            }    
            });        
         
                    
              BottomLayout.addView(bottomText);
              BottomLayout.addView(bottomText2);
              BodyLayout.addView(BottomLayout);
              BodyLayout.addView(lineView2);          
              parentLayout.addView(BodyLayout);       
                }    
                 
                
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(notification.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
        error_message.setVisibility(View.VISIBLE);
        error_message.setText(" " + jsonObjects.getString("status_message"));  
       parentLayout.removeAllViews();                
       }

        } catch (Exception e) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error: ");   
       parentLayout.removeAllViews();            
       }
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
       RemoveAnimation();
        parentLayout.removeAllViews();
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
        
      //changeTheme();
        swipeDetector = new SwipeDetector(this, this);
        ScrollView scrollView = findViewById(R.id.MasterLayout);
       scrollView.setOnTouchListener(new View.OnTouchListener() {
    @Override
    public boolean onTouch(View v, MotionEvent event) {
        return swipeDetector.gestureDetector.onTouchEvent(event);
    }
});    
        
    //FetchDetails();
   }
    
   /* private boolean doubleBackToExitPressedOnce = false;

@Override
public void onBackPressed() {
    if (doubleBackToExitPressedOnce) {
        finish();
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
    */         
             
             
             
    }            