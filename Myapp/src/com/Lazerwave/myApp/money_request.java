package com.Lazerwave.myApp;


import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.content.Context;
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
import android.animation.Animator;
import android.animation.ObjectAnimator;

import android.text.Editable;
import android.text.TextWatcher;
import java.text.DecimalFormat;
import android.view.inputmethod.InputMethodManager;
import android.view.ViewGroup;
import android.view.View;

import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.Exception;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.lang.StringBuilder;

import android.view.inputmethod.InputMethodManager;

public class money_request extends Activity {
    private boolean ThemeStatus;
    private ImageView close_page,userImage,closeResult;
    private LinearLayout SearchForm,FormLayout,usernameLayout;
    private EditText userName,Amount;
    private TextView usernameText,full_name,error_message;
    private String UserName, User, Image_path;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.money_request);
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
      //LINEARLAYOUT  
    SearchForm =  findViewById(R.id.SearchForm);
    FormLayout =  findViewById(R.id.FormLayout);
    usernameLayout  =  findViewById(R.id.usernameLayout);   
    //EDITTEXT
   userName =  findViewById(R.id.userName);
   Amount  =  findViewById(R.id.Amount);  
    UserName = userName.getText().toString();   
      //IMAGE
   userImage  =  findViewById(R.id.userImage); 
   closeResult = findViewById(R.id.closeResult);        
        //TEXTVIEW
    usernameText = findViewById(R.id.usernameText);
    full_name = findViewById(R.id.full_name); 
    error_message = findViewById(R.id.error_message);    
        
    closeResult.setColorFilter(Color.RED,PorterDuff.Mode.SRC_IN);   
    closeResult.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      SearchForm.setVisibility(View.VISIBLE);   
      FormLayout.setVisibility(View.GONE); 
          View view = getCurrentFocus();
              if (view != null) {
    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
              }      
      }   
     });       
             
  Button submit = findViewById(R.id.submit);        
        
     submit.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
          View view = getCurrentFocus();
              if (view != null) {
    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
              }
      }   
     });  
   
            userName.addTextChangedListener(new TextWatcher(){
        @Override
          public void beforeTextChanged(CharSequence s,int start,int count,int after ){}
         @Override 
         public void  onTextChanged(CharSequence s, int start,int before,int count){}
          @Override
          public void afterTextChanged(Editable s){
            User = userName.getText().toString();
              if(User.length() >= 2){
               FetchDetails();  
              }   
              
          } 
      });
    Amount.addTextChangedListener(new TextWatcher(){
        @Override
          public void beforeTextChanged(CharSequence s,int start,int count,int after ){}
         @Override 
         public void  onTextChanged(CharSequence s, int start,int before,int count){}
          @Override
          public void afterTextChanged(Editable s){
           Amount.removeTextChangedListener(this); 
              try {
              String originalString = s.toString().replaceAll("₦", "").replaceAll(",", "");
             long value = Long.parseLong(originalString);
             DecimalFormat formatter = new DecimalFormat("#,###");
             String formattedString = "₦" + formatter.format(value);
             Amount.setText(formattedString);
             Amount.setSelection(formattedString.length());
             } catch (Exception e) {}
              Amount.addTextChangedListener(this);
          }
          
      });     
        
        
        
        
    } 
    
   /* private void saveImage(Bitmap bitmap, String ImagePath) {
    try {
        File directory = new File(getExternalFilesDir(null), "Uploads");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
       if (ImagePath.contains(".")) {
         ImagePath = ImagePath.substring(0, ImagePath.lastIndexOf('.')) + ".png";
       }
        File file = new File(directory, ImagePath);
        FileOutputStream fos = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
        fos.close();
    } catch (Exception e) {
   CustomToast.show(this, "Error saving image");
    
    }
}*/
    private void changeTheme(){
       if(ThemeStatus){
       }
    }
    
  public void hideKeyboard(Activity activity) {
    View view = activity.getCurrentFocus();
     view.postDelayed(new Runnable(){
     @Override
      public void run(){
     if (view != null) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }   
      } 
     },100);
}
    
    private void  FetchDetails(){

    fetch_user_data FetchUserData = new fetch_user_data(money_request.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/username_account_info.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("Account_number",User);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
 
        try {
          JSONObject jsonObjects = new JSONObject(response);
            
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
              hideKeyboard(money_request.this);
            FormLayout.setVisibility(View.VISIBLE);
            SearchForm.setVisibility(View.GONE);    
            String FullName = jsonObjects.getString("Full_name");
             Image_path = jsonObjects.getString("Image_path"); 
             String ImagePath = Image_path;   
             usernameText.setText(User.toLowerCase());
             full_name.setText(FullName);
            error_message.setVisibility(View.GONE); 
            error_message.setText("");                
           try{
          File directory = new File(getExternalFilesDir(null),"Uploads");
               if(!directory.exists()){
                directory.mkdirs();  
               } 
           String pngImagePath = ImagePath;
          if (ImagePath.contains(".")) {
          pngImagePath = ImagePath.substring(0, ImagePath.lastIndexOf('.')) + ".png";
           }        
           File file = new File(directory,pngImagePath);
              if(file.exists()){
         /*  FileOutputStream fos = new FileOutputStream(file);
            Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
            Bitmap circularBitmap = getRoundedShape(bitmap);
            userImage.setImageBitmap(circularBitmap);*/
            Bitmap bitmap = BitmapFactory.decodeFile(file.getPath());
           Bitmap circularBitmap = getRoundedShape(bitmap);
           userImage.setImageBitmap(circularBitmap);
               }else{
                   downloadImage();          
               }
           // downloadImage();     
           }catch(Exception e){
               int savedImagePath = R.drawable.no_image;
            Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), savedImagePath);
            Bitmap circularBitmap = getRoundedShape(savedBitmap);
            userImage.setImageBitmap(circularBitmap);    
               
           }    
                
                
                
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(money_request.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
        error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error: " + jsonObjects.getString("status_message"));   
              //  LoaderFrameLayout.setVisibility(View.GONE);      
            FormLayout.setVisibility(View.GONE);
            SearchForm.setVisibility(View.VISIBLE);                
            }

        } catch (Exception e) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error: " +  e.getMessage());      
       FormLayout.setVisibility(View.GONE);
            SearchForm.setVisibility(View.VISIBLE); 
        }
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
       //LoaderFrameLayout.setVisibility(View.GONE);  
            FormLayout.setVisibility(View.GONE);
            SearchForm.setVisibility(View.VISIBLE); 
    }
});  

}

    private void downloadImage(){
        new Thread(new Runnable() {
    @Override
    public void run() {
        try {
    String imageUrl = "http://localhost:8080/Uploads/" + Image_path;
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.connect();
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                final Bitmap bitmap = BitmapFactory.decodeStream(connection.getInputStream());
                final Bitmap circularBitmap = getRoundedShape(bitmap);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        userImage.setImageBitmap(circularBitmap);
                      String ImagePath = Image_path;
                     // saveImage(bitmap, ImagePath);
                    }
                });
            } else {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                       // loadLocalImage();
            int savedImagePath = R.drawable.no_image;
            Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), savedImagePath);
            Bitmap circularBitmap = getRoundedShape(savedBitmap);
            userImage.setImageBitmap(circularBitmap);    
               
                    }
                });
            }
        } catch (Exception e) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
            int savedImagePath = R.drawable.no_image;
            Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), savedImagePath);
            Bitmap circularBitmap = getRoundedShape(savedBitmap);
            userImage.setImageBitmap(circularBitmap);    
               
                }
            });
        }
    }
}).start();    
        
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
     User = userName.getText().toString();
     if(User.length() >= 2){
               FetchDetails();  
              } 
    
   }
    
  /*  private boolean doubleBackToExitPressedOnce = false;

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