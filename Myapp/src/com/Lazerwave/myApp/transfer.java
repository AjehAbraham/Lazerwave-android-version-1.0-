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
import android.text.InputFilter;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.widget.ImageView;
import android.view.Window;
import android.app.ActionBar;
import android.view.WindowManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import java.util.ArrayList;
import android.widget.FrameLayout;
import  android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.widget.ImageView;
import android.view.ViewGroup;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.Gravity;
import android.util.TypedValue;
import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import org.json.JSONObject;
import org.json.JSONArray;
import java.util.Base64;
import android.content.Context;
import android.widget.Spinner;
import android.view.MotionEvent;


import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import android.os.Environment;
import android.os.Handler;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.io.FileOutputStream;
import java.io.IOException;


import android.graphics.Paint;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;



public class transfer extends Activity {

    private TextView error_message,status_message;
    private ImageView close_page ;
    private View viewSaved,viewRecent;
    private LinearLayout recent,saved,parentLayout,  select_bank ;
    private String type,acctNumber;
    private FrameLayout LoaderFrameLayout;
    private View loader_view;
    private String Account_Number;
    private Button verify_info ;
    private boolean ok;
    private boolean ThemeStatus;
    private Spinner spinner;
    private EditText   acct_no ;
    private Handler handler = new Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transfer_activity);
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
    
        
 spinner = findViewById(R.id.spinner);
    String [] options = {"Select bank"};
    int []   images = {R.drawable.bank_logo}; 
        
         CustomAdapter adapter = new CustomAdapter(this,options,images);
        spinner.setAdapter(adapter);
        spinner.setBackground(null);
//spinner.performClick() OPEN SPINNER ITEMS//
  spinner.setOnTouchListener(new View.OnTouchListener() {
    @Override
    public boolean onTouch(View v, MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_UP) {
            Intent select_bank_Intent = new Intent(transfer.this, select_bank.class);
            startActivityForResult(select_bank_Intent, 1);
        }
        return true;
    }
});
   status_message = findViewById(R.id.status_message); 
   status_message.setVisibility(View.GONE);       
    //FUNCTION TO AUTO PASTE ANY 10DIGIT CODE FROM CLIBOARD OR MAKE INPUT TYPE(ACCOUNT NUMBER LENGTH 10)//
      acct_no = findViewById(R.id.acct_no);
     acct_no.setOnFocusChangeListener(new View.OnFocusChangeListener() {
    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        if (hasFocus) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            if (clipboard.hasPrimaryClip() && clipboard.getPrimaryClip().getItemCount() > 0) {
                ClipData.Item item = clipboard.getPrimaryClip().getItemAt(0);
                CharSequence text = item.getText();
                if (text != null && text.toString().matches("\\d{10}")) {
                    acct_no.setText(text);
                    HideSoftKeyboard();
                    CustomToast.show(transfer.this, "Pasted from clipboard");
                } else if(text != null){
                    status_message.setVisibility(View.GONE);
                
                }else{
                }
            } else {
               // CustomToast.show(transfer.this, "Clipboard is empty");
            }
        }
    }
});    
        
    EditText inputField = findViewById(R.id.acct_no);
    InputFilter[] filters = new InputFilter[1];
    filters[0] = new InputFilter.LengthFilter(10);
    inputField.setFilters(filters);
        
        
   
    verify_info = findViewById(R.id.verify_info);
        verify_info.setVisibility(View.GONE);

        verify_info.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        String acctNumber = acct_no.getText().toString();
        status_message.setBackground(null);
                status_message.setTextColor(Color.RED);
        if (acctNumber.length() == 10 && spinner.getSelectedItem() != null && !spinner.getSelectedItem().equals("Select bank")){
            HideSoftKeyboard();
            Account_Number = acct_no.getText().toString();
            status_message.setVisibility(View.GONE);
            status_message.setText("");
            acct_no.setBackgroundResource(R.drawable.edit_text);
            spinner.setBackgroundResource(R.drawable.edit_text);
            VerifyInfo();
            if (ok) {
                Intent transferIntent = new Intent(transfer.this, transfer_final.class);
                transferIntent.putExtra("Account_number", acctNumber);
                transferIntent.putExtra("bank_code", bankCode);
                transferIntent.putExtra("bank_logo",bankLogo);
                transferIntent.putExtra("bank", BankName);
                transferIntent.putExtra("full_name",  FullName);
                startActivity(transferIntent);
            }
        } else {
            status_message.setVisibility(View.GONE);
            if (acctNumber.length() != 10) {
                status_message.setVisibility(View.VISIBLE);
                status_message.setText("Please enter 10 digit Account Number");
                acct_no.setBackgroundResource(R.drawable.edit_text_danger);
            } else if (spinner.getSelectedItem() == null ||  spinner.getSelectedItem().equals("Select bank")){
                status_message.setVisibility(View.VISIBLE);
                status_message.setText("Please select a bank");
                spinner.setBackgroundResource(R.drawable.edit_text_danger);
            }
        }
    }
});
        

acct_no.addTextChangedListener(new TextWatcher() {
    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {}

    @Override
    public void afterTextChanged(Editable s) {
        handler.removeCallbacks(runnable);
        runnable = new Runnable() {
            @Override
            public void run() {
                Account_Number = acct_no.getText().toString();
                status_message.setVisibility(View.GONE);
                status_message.setBackground(null);
                status_message.setTextColor(Color.RED);
                if(Account_Number.length() != 10){
                    status_message.setVisibility(View.VISIBLE);
                    status_message.setText("Please enter 10 digit Account Number");
                    acct_no.setBackgroundResource(R.drawable.edit_text_danger);
                }else if(spinner.getSelectedItem() == null || spinner.getSelectedItem().equals("Select bank")){
                    status_message.setVisibility(View.VISIBLE);
                    status_message.setText("Please select a bank");
                    spinner.setBackgroundResource(R.drawable.edit_text_danger);
                }else{
                    HideSoftKeyboard();
                    VerifyInfo();
                }
            }
        };
        handler.postDelayed(runnable, 2000); 
    }
}); 
     
        
        
           
    recent = findViewById(R.id.recent);
    saved = findViewById(R.id.saved);       
    error_message = findViewById(R.id.error_message);
    viewSaved = findViewById(R.id.viewSaved);
    viewRecent = findViewById(R.id.viewRecent);
 
    viewRecent.setBackground(null);    
        
    saved.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
     viewSaved.setBackgroundColor(getResources().getColor(R.color.navy_blue));  
     viewRecent.setBackground(null); 
     type= "Saved";
        SendRequest();
    }      
    });    
        
    recent.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    viewRecent.setBackgroundColor(getResources().getColor(R.color.navy_blue));
    viewSaved.setBackground(null);  
    type="Recent"; 
    SendRequest();  
        
    }
    });              
      
        
    
          //NAVIGATIOJ BUTTONS FUCNTIONS//
     ImageView nav_cards = findViewById(R.id.nav_cards);
     ImageView sendBtn = findViewById(R.id.nav_send);
        
        ImageView settingBtn = findViewById(R.id.nav_setting);
        ImageView profileBtn = findViewById(R.id.nav_profile);
         ImageView homeBtn = findViewById(R.id.nav_home);
                   
            homeBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            sendBtn.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            settingBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            profileBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            nav_cards.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            
            
        //SELECTOR TO ADD BACKGROUND//
       TextView send_btn = findViewById(R.id.send_btn);
         send_btn.setTextColor(Color.parseColor("#02133C"));
        TextView home_Btn = findViewById(R.id.home_btn);
        TextView send_Btn = findViewById(R.id.send_btn);
        TextView setting_Btn = findViewById(R.id.setting_btn);
        TextView profile_Btn = findViewById(R.id.profile_btn);
        
homeBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent homeItent = new Intent(transfer.this,dashboard_home.class);
        finish();  
     startActivity(homeItent);
    }
});
        
 nav_cards.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
     Intent MyCardItent = new Intent(transfer.this,my_card.class);
       finish();  
       startActivity(MyCardItent);
            }
    });
            

   settingBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent settingsItent = new Intent(transfer.this,settings.class);
        finish();  
    startActivity(settingsItent);
        
    }
});
        
        profileBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent profileItent = new Intent(transfer.this,profile.class);
        
        startActivity(profileItent);
    }
});
        
    //CUSTOM SELECT FUNCTION//FNCTION SELECT OPTIONS// 
        
    parentLayout = findViewById(R.id.parentLayout); 
    //status_message = findViewById(R.id.status_message); 
         LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
           loader_view = findViewById(R.id.loader_view);
          // LoaderFrameLayout.setVisibility(View.VISIBLE);
           ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
           animation.setDuration(1100);
           animation.setRepeatCount(ObjectAnimator.INFINITE);    
           animation.start();    
        
        
    changeTheme();
        
        
}
    private void changeTheme(){
       if(ThemeStatus){
   close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);

        }
        
    }
 private void HideSoftKeyboard(){  
View view = getCurrentFocus();
if (view != null) {
    view.postDelayed(new Runnable() {
        @Override
        public void run() {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }, 100);
}
}  
    private String bankCode; 
    private int bankLogo;
    private String FullName,BankName;
   @Override
   protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    super.onActivityResult(requestCode, resultCode, data);
    if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
        if(data.hasExtra("bank_name") && data.hasExtra("bank_code") && data.hasExtra("bank_logo") ){
        String bankName = data.getStringExtra("bank_name");
       int bankImage = data.getIntExtra("bank_logo", -1);
        bankLogo = bankImage;    
        bankCode = data.getStringExtra("bank_code");
            
       Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), bankImage);
       Bitmap circularBitmap = getRoundedShape(savedBitmap);
       String [] options = {bankName};
        Object []   images = {circularBitmap};  
         CustomAdapter adapter = new CustomAdapter(this,options,images);
        spinner.setAdapter(adapter);
        spinner.setBackground(null); 
        Account_Number = acct_no.getText().toString();
       if(Account_Number.length() != 10){
            status_message.setVisibility(View.VISIBLE);
            status_message.setText("Please enter 10 digit Account Number");    
            acct_no.setBackgroundResource(R.drawable.edit_text_danger);
                }else{
         status_message.setVisibility(View.GONE);
            status_message.setText("");    
            acct_no.setBackgroundResource(R.drawable.edit_text);
           spinner.setBackgroundResource(R.drawable.edit_text);  
            HideSoftKeyboard();        
           VerifyInfo();          
                }
        }
       // CustomToast.show(this," "+ bankCode);
    }else{
        
        CustomToast.show(this, "No bank selected");
    }
}
    private void saveImage(Bitmap bitmap, String ImagePath) {
    try {
        File directory = new File(getExternalFilesDir(null), "Uploads");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
       if (ImagePath.contains(".")) {
         ImagePath = ImagePath.substring(0, ImagePath.lastIndexOf('.')) + ".png";
       }
       // ImagePath = ImagePath.replaceAll("\\.[^.]+$", ".png");
        File file = new File(directory, ImagePath);
        FileOutputStream fos = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
        fos.close();
    } catch (Exception e) {
   CustomToast.show(this, "Error saving image");
    
    }
}
    
    private void BankImageSelector(){
    String[] bankLogos = getResources().getStringArray(R.array.bank_logos);
    String[] bankCodes = getResources().getStringArray(R.array.bank_codes);
    int index = -1;
    for (int i = 0; i < bankCodes.length; i++) {
        if (bankCodes[i].equals(bankCode)) {
            index = i;
            break;
        }
    }
    if (index != -1) {
        String logoName = bankLogos[index].toLowerCase();
        int resourceId = getResources().getIdentifier(logoName, "drawable", getPackageName());
        if (resourceId != 0) {
            Bitmap savedBitmapX = BitmapFactory.decodeResource(getResources(), resourceId);
            Bitmap circularBitmapX = getRoundedShape(savedBitmapX);
            MainImage2.setImageBitmap(circularBitmapX);
        } else {
              Bitmap savedBitmapX = BitmapFactory.decodeResource(getResources(), R.drawable.bank_logo);
              savedBitmapX = changeBitmapColor(savedBitmapX, getResources().getColor(R.color.navy_blue));
              Bitmap circularBitmapX = getRoundedShape(savedBitmapX);
              MainImage2.setImageBitmap(circularBitmapX);

        }
    } else {
           Bitmap savedBitmapX = BitmapFactory.decodeResource(getResources(), R.drawable.bank_logo);
           savedBitmapX = changeBitmapColor(savedBitmapX, getResources().getColor(R.color.navy_blue));
           Bitmap circularBitmapX = getRoundedShape(savedBitmapX);
           MainImage2.setImageBitmap(circularBitmapX);

    }
}
    public Bitmap changeBitmapColor(Bitmap sourceBitmap, int color) {
    Bitmap resultBitmap = Bitmap.createBitmap(sourceBitmap.getWidth(), sourceBitmap.getHeight(), sourceBitmap.getConfig());
    Paint paint = new Paint();
    ColorFilter filter = new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN);
    paint.setColorFilter(filter);
    Canvas canvas = new Canvas(resultBitmap);
    canvas.drawBitmap(sourceBitmap, 0, 0, paint);
    return resultBitmap;
}
 private  ImageView MainImage2; 
    private void SendRequest(){
        if(type == null || type.equals("") || type.isEmpty()){
        type="Saved";   
        }            
       
    fetch_user_data FetchUserData = new fetch_user_data(transfer.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/beneficiary.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("type", type);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
     //error_message.setVisibility(View.GONE);
        try {
          JSONObject jsonObjects = new JSONObject(response);

            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
           error_message.setVisibility(View.GONE);
            parentLayout.removeAllViews(); 
                try {
             JSONArray jsonArray = jsonObjects.getJSONArray("data");
                for(int i = 0; i < jsonArray.length(); i++){
                JSONObject jsonObject =  jsonArray.getJSONObject(i);   
                String Full_name = jsonObject.getString("Full_name");
                String Acct_no = jsonObject.getString("Account_number");
                String ImagePath = jsonObject.getString("Image_path");
               // String originalPath = ImagePath.replaceFirst("[^.]+$", "png");
              String bankLogoString = jsonObject.getString("bank_logo");
               bankLogo = getResources().getIdentifier(bankLogoString, "drawable", getPackageName());
               bankCode = jsonObject.getString("bank_code");       
               BankName = jsonObject.getString("bank");
                    
                         
                ImageView MainImage1 = new ImageView(transfer.this); 
                                 
                 LinearLayout.LayoutParams mainParam = new LinearLayout.LayoutParams(
               70,70     
                    );    
                mainParam.setMargins(5,0,0,0);    
                MainImage1.setLayoutParams(mainParam);
                    
        String pngImagePath = ImagePath;
         if (ImagePath.contains(".")) {
          pngImagePath = ImagePath.substring(0, ImagePath.lastIndexOf('.')) + ".png";
           }            
            File directory = new File(getExternalFilesDir(null), "Uploads");
        if (!directory.exists()) {
            directory.mkdirs();
        }
          
       if(ImagePath == null || ImagePath.equals("")){       
         Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.no_image);
         Bitmap circularBitmap = getRoundedShape(bitmap);
         MainImage1.setImageBitmap(circularBitmap);           
                    }else if(new File(directory,pngImagePath).exists()){
    try{
        
      File file = new File(directory, pngImagePath);
      Bitmap bitmap = BitmapFactory.decodeFile(file.getPath());   
      Bitmap circularBitmap = getRoundedShape(bitmap);
        MainImage1.setImageBitmap(circularBitmap);
     }catch (Exception e){
         Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.no_image);
         Bitmap circularBitmap = getRoundedShape(bitmap);
         MainImage1.setImageBitmap(circularBitmap);         
              } 
                                        
                    }else{
                       // CustomToast.show(transfer.this,"Loading Image");
                    new Thread(new Runnable() {
    @Override
    public void run() {
        try {
            String imageUrl = "http://localhost:8080/Uploads/" + ImagePath;
            
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.connect();
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                try {
                    final Bitmap bitmap = BitmapFactory.decodeStream(connection.getInputStream());
                    final Bitmap circularBitmap = getRoundedShape(bitmap);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            MainImage1.setImageBitmap(circularBitmap);
                          // saveImage(bitmap,ImagePath);
                            saveImage(bitmap, ImagePath);
    }
                    });
                } catch (Exception e) {
                    final Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.no_image);
                    final Bitmap circularBitmap = getRoundedShape(bitmap);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            MainImage1.setImageBitmap(circularBitmap);
                        }
                    });
                } finally {
                    connection.disconnect();
                }
            } else {
                final Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.no_image);
                final Bitmap circularBitmap = getRoundedShape(bitmap);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        MainImage1.setImageBitmap(circularBitmap);
                    }
                });
            }
        } catch (Exception e) {
            final Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.no_image);
            final Bitmap circularBitmap = getRoundedShape(bitmap);
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    MainImage1.setImageBitmap(circularBitmap);
                }
            });
        }
    }
}).start();
        
                    }                
                    
                LinearLayout BodyLayout = new LinearLayout(transfer.this);    
                TextView text1 = new TextView(transfer.this);     
                TextView text2 = new TextView(transfer.this);      
               // ImageView MainImage1 = new ImageView(transfer.this); 
               // ImageView MainImage2 = new ImageView(transfer.this);   
               MainImage2 =  new ImageView(transfer.this);   
                View MainView1 = new View(transfer.this);   
                View MainView2 = new View(transfer.this);     
                    
                 LinearLayout.LayoutParams bodyParam = new LinearLayout.LayoutParams(
                 LinearLayout.LayoutParams.MATCH_PARENT,
                 LinearLayout.LayoutParams.WRAP_CONTENT    
                    );  
               BodyLayout.setLayoutParams(bodyParam);
               BodyLayout.setOrientation(LinearLayout.HORIZONTAL);
                    
               LinearLayout.LayoutParams viewParam = new LinearLayout.LayoutParams(
               LinearLayout.LayoutParams.MATCH_PARENT,3
                    );     
               MainView1.setLayoutParams(viewParam);
               MainView1.setBackgroundColor(getResources().getColor(R.color.light_white));     
                    

               LinearLayout.LayoutParams textParam = new LinearLayout.LayoutParams(
               LinearLayout.LayoutParams.WRAP_CONTENT,
               LinearLayout.LayoutParams.WRAP_CONTENT,1f      
                    ); 
               textParam.gravity = Gravity.CENTER;      
               text1.setLayoutParams(textParam);
               text1.setGravity(Gravity.CENTER);      
               text1.setText(Full_name);
               text1.setTextSize(TypedValue.COMPLEX_UNIT_SP,15);
               text1.setTypeface(null,Typeface.BOLD);
               //text1.setTextColor(Color.BLACK);     
                    
                LinearLayout.LayoutParams text2Param = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT    
                    );   
                 text2Param.gravity = Gravity.CENTER;   
                 text2.setLayoutParams(text2Param);
                 text2.setGravity(Gravity.CENTER);    
                 text2.setText(Acct_no);
                 text2.setTypeface(null,Typeface.BOLD);
                 LinearLayout.LayoutParams imageParam2 = new LinearLayout.LayoutParams(
                  70,70
                    
                    );
                  imageParam2.gravity = Gravity.RIGHT;
                  imageParam2.setMargins(0,0,5,0); 
                  MainImage2.setLayoutParams(imageParam2);
                 /* Create spinner to put the bank image inside for user to select
                  */
                  /*Bitmap savedBitmapX = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
                  
                    Bitmap circularBitmapX = getRoundedShape(savedBitmapX);
                   MainImage2.setImageBitmap(circularBitmapX);
                   */ //bank_text.setText(bankName);
                    
                    BankImageSelector();
                    
                 BodyLayout.setOnClickListener(new View.OnClickListener(){
               @Override
                public void onClick(View v){
                Intent intent = new Intent(transfer.this, transfer_final.class);
                 intent.putExtra("Account_number", Acct_no); 
                 intent.putExtra("bank_code", bankCode); 
                 intent.putExtra("bank_logo", bankLogo);
                 intent.putExtra("full_name",Full_name);
                 intent.putExtra("bank",BankName);
                 startActivity(intent);   
                }     
                 });    
                    
                    
                 BodyLayout.addView(MainImage1);  
                 BodyLayout.addView(text1);  
                 BodyLayout.addView(MainImage2);
                 parentLayout.addView(BodyLayout);   
                 parentLayout.addView(text2);
                 parentLayout.addView(MainView1);   
                    
                }//END OF LOOP//
                
        }catch(Exception e){
            error_message.setVisibility(View.VISIBLE);
            error_message.setText("Error occured " );
                }      
                 
                 

            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(transfer.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
         error_message.setVisibility(View.VISIBLE);
         error_message.setText("Error: " + jsonObjects.getString("status_message") );   
              //  LoaderFrameLayout.setVisibility(View.GONE);  
        //parentLayout.setVisibility(View.GONE);         
                            
            }

        } catch (Exception e) {
         error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error: occured " + response);      
       // parentLayout.setVisibility(View.GONE);   
       parentLayout.removeAllViews();             
                            
        }
    }

    @Override
    public void onFailure(String error) {
       error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);    
        //parentLayout.setVisibility(View.GONE);         
                            
     parentLayout.removeAllViews(); 
    }
});  

}

    private void VerifyInfo(){
        HideSoftKeyboard();
    LoaderFrameLayout.setVisibility(View.VISIBLE);    
    fetch_user_data FetchUserData = new fetch_user_data(transfer.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
   // String bankCodeStr = String.valueOf(bankCode);
        
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/verify_account.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("Account_number", Account_Number);
    requestSender.addParam("bank_code", bankCode);    
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
        LoaderFrameLayout.setVisibility(View.GONE);  
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("");    
      
        try {
          JSONObject jsonObjects = new JSONObject(response);
        //  CustomToast.show(transfer.this,"Resukt" + jsonObjects);   
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
             String Full_name = jsonObjects.getString("Full_name");
              FullName = Full_name;
                BankName = jsonObjects.getString("bank");
              bankCode = jsonObjects.getString("bank_code");
             status_message.setVisibility(View.VISIBLE);     
             status_message.setText(Full_name);     
             status_message.setTextColor(Color.WHITE);
             status_message.setBackgroundColor(getResources().getColor(R.color.navy_blue));
                
             verify_info.setVisibility(View.VISIBLE); 
            /* Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
             Bitmap circularBitmap = getRoundedShape(savedBitmap);
             select_bank_image.setImageBitmap(circularBitmap);
             select_bank_image.setVisibility(View.VISIBLE);
   */
                
              ok = true;  
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(transfer.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
            verify_info.setVisibility(View.GONE);     
            status_message.setBackground(null); 
            status_message.setTextColor(Color.RED);                
            status_message.setVisibility(View.VISIBLE);
            status_message.setText("Error: " + jsonObjects.getString("status_message") + response);   
              //  LoaderFrameLayout.setVisibility(View.GONE);        
            }

        } catch (Exception e) {
        verify_info.setVisibility(View.GONE);     
        status_message.setVisibility(View.VISIBLE);
        status_message.setText("Error: occured" + response);      
        status_message.setBackground(null); 
        status_message.setTextColor(Color.RED);                
       
        }
    }

    @Override
    public void onFailure(String error) {
       status_message.setVisibility(View.VISIBLE);
       status_message.setBackground(null); 
       status_message.setTextColor(Color.RED);                
       verify_info.setVisibility(View.GONE); 
        status_message.setText(error);      
        LoaderFrameLayout.setVisibility(View.GONE);  
    }
});  
     
        
        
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
        changeTheme();
    }
    SessionVerifier verifier = new SessionVerifier(transfer.this);
      if (verifier.verifySession()) {
    //DO NOTHING
       }else{
    Intent intent = new Intent(transfer.this, MainActivity.class);
    startActivity(intent);
        }  
       session_checker checker = new session_checker(transfer.this);
        checker.checkSession();
        
        SendRequest();
        
        
        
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