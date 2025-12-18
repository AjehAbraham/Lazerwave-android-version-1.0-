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
import android.widget.LinearLayout;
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
import android.os.Handler;
import android.view.ViewGroup;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import org.json.JSONObject;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import android.os.Environment;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.lang.StringBuilder;


public class profile extends Activity {

    private Button button;
    private TextView textView;
    private TextView welcomeMessage;
    private TextView Acct_No;
    private ImageView cp_btn;
    private EditText NextKin,Relationship,Occupation,Addr,State;
    private static  final int REQUEST_CODE=1;
    private ImageView profileIcon;
    private boolean set;
    private boolean ThemeStatus;
    private ImageView   close_page ;  
    private ImageView more ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile_activity);
         //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ThemeStatus = ThemeManager.CurrentStatus;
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
           
      more = findViewById(R.id.more);
      more.setColorFilter(Color.BLACK);    
     more.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
             Intent ProfileIntent = new Intent(profile.this, profile_action.class);
             startActivity(ProfileIntent);
      }         
     }) ;          
           
       fetch_user_data fetchUserData = new fetch_user_data(profile.this);
       fetchUserData.UserData();
       String surname = fetchUserData.Surname;
       String lastName = fetchUserData.Last_name;
       String firstName = fetchUserData.First_name;
       String Acct_no = fetchUserData.Acct_no;
       String Acct_bal = fetchUserData.Acct_bal;
       String country = fetchUserData.Country;
       String gender = fetchUserData.Gender;
       String userID = fetchUserData.UserID;
       String SessionID = fetchUserData.SessionID;                    
       String email = fetchUserData.Email;
       String username = fetchUserData.UserName;  
       String tel = fetchUserData.Tel;
       String addr = fetchUserData.Addr;
       String state = fetchUserData.State;
       boolean Info = fetchUserData.info;
       String dob = fetchUserData.Dob;
       String stateOrigin = fetchUserData.StateOrigin;
       String occupation = fetchUserData.Occupation;
       String motherName = fetchUserData.MotherName;
       String lga = fetchUserData.Lga;
       String relationship = fetchUserData.Relationship;
       String nextKin = fetchUserData.NextKin;
       boolean moreInfoBol = fetchUserData.More; 
        
        
      ImageView cp_username = findViewById(R.id.cp_username);   
      cp_username.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
                 
       //FUNCTION TO COPY ACCOUNT NUMBER  
      Acct_No = findViewById(R.id.Acct_no); 
      Acct_No.setText(Acct_no);  
       cp_btn = findViewById(R.id.cp_acct_no);
       cp_btn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            
        
       cp_btn.setOnClickListener(new View.OnClickListener(){
        @Override
      public void onClick(View v){
       String text = Acct_no;
             
           ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            ClipData clip =  ClipData.newPlainText("copied number ", text);
             clipboard.setPrimaryClip(clip);
              CustomToast.show(profile.this,"Account number copied to clipboard");
             cp_btn.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            
      }               
               
       });   
            
        TextView  Username = findViewById(R.id.username);
        ImageView cp_Username = findViewById(R.id.cp_username);       

        cp_Username.setOnClickListener(new View.OnClickListener(){
             @Override
            public void onClick(View v){
                   String Text = Username.getText().toString();
                 ClipboardManager clipboard = (ClipboardManager)  getSystemService(CLIPBOARD_SERVICE);
                 ClipData clip = ClipData.newPlainText("copied ",Text);
                  clipboard.setPrimaryClip(clip);
                cp_Username.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
                   CustomToast.show(profile.this, "Username copied to clipboard");
            }
        });
        
        EditText Surname = findViewById(R.id.Surname);
        EditText Fname = findViewById(R.id.Fname);
        EditText Lname = findViewById(R.id.Lname);
        EditText Gender = findViewById(R.id.Gender);
        EditText Country = findViewById(R.id.Country);
        EditText Email = findViewById(R.id.Email);
        
        Surname.setText(surname);
        Fname.setText(firstName);
        Lname.setText(lastName);
        Gender.setText(gender);
        Country.setText(country);
        Email.setText(email);
        LinearLayout Info_moreForm = findViewById(R.id.Info_moreForm);
        TextView DobTextView = findViewById(R.id.DobTextView);
        EditText Dob = findViewById(R.id.Dob);
        if(moreInfoBol){
         Info_moreForm.setVisibility(View.VISIBLE);
       // EditText Dob = findViewById(R.id.Dob);
        EditText Lga = findViewById(R.id.LGA);
         NextKin = findViewById(R.id.Kin);
         Relationship = findViewById(R.id.KinRelationship);
        EditText State_origin = findViewById(R.id.stateOrigin);
        EditText MothersName = findViewById(R.id.MotherName);
         Occupation = findViewById(R.id.Occupation);  
            
         SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
         SimpleDateFormat outputFormat = new SimpleDateFormat("MMM dd yyyy");
         try {
          Date date = inputFormat.parse(dob);
         String formattedDob = outputFormat.format(date);
         Dob.setText(formattedDob);
         } catch (ParseException e) {
        CustomToast.show(profile.this, e.getMessage());
       }

            
       // Dob.setText(dob);
        Lga.setText(lga); 
        NextKin.setText(nextKin); 
        Relationship.setText(relationship);
        State_origin.setText(stateOrigin);
        MothersName.setText(motherName);
        Occupation.setText(occupation);
            
        }else{
          Info_moreForm.setVisibility(View.GONE);
          Dob.setVisibility(View.GONE); 
          DobTextView.setVisibility(View.GONE) ; 
        }
       
        TextView emailStatus = findViewById(R.id.emailStatus);
        Bitmap map = BitmapFactory.decodeResource(getResources(), R.drawable.verify_black);
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(map, dpToPx(20), dpToPx(20), false);
        Drawable drawZ = new BitmapDrawable(getResources(), scaledBitmap);
        emailStatus.setCompoundDrawablesWithIntrinsicBounds(null, null, drawZ, null);
        Drawable drawZs = emailStatus.getCompoundDrawables()[2];
        drawZs.setColorFilter(Color.parseColor("#008000"), PorterDuff.Mode.SRC_IN);
        emailStatus.setCompoundDrawablesWithIntrinsicBounds(null, null, drawZs, null);
      
        Button view_moreBtn = findViewById(R.id.view_moreBtn);
        LinearLayout moreInfo = findViewById(R.id.moreInfo);
        TextView AddrsTextView = findViewById(R.id.AddrsTextView);
        view_moreBtn.setOnClickListener(new View.OnClickListener(){
         @Override
         public void onClick(View v){
             if(moreInfo.getVisibility() == View.GONE){
                view_moreBtn.setText("View less");
                 moreInfo.setVisibility(View.VISIBLE);
                 AddrsTextView.requestFocus();
             }else{
                 view_moreBtn.setText("View more");
                 moreInfo.setVisibility(View.GONE);
                 
             }
         }
            
        });
        
       LinearLayout usernameLayout = findViewById(R.id.usernameLayout);
        if(!username.equals("")){
         usernameLayout.setVisibility(View.VISIBLE);  
         Username.setText(username);    
        }else{
          usernameLayout.setVisibility(View.GONE);
        }
        
        if(Info){
           view_moreBtn.setVisibility(View.VISIBLE);
            EditText Tel = findViewById(R.id.Tel);
             Addr = findViewById(R.id.Addr);
             State = findViewById(R.id.State);
            Tel.setText(tel);
            State.setText(state);
            Addr.setText(addr);
        }else{
       view_moreBtn.setVisibility(View.GONE);
        
        }
        
        
        
                  //NAVIGATION BUTTONS FUCNTIONS//
     ImageView nav_cards = findViewById(R.id.nav_cards);
     ImageView sendBtn = findViewById(R.id.nav_send);
        ImageView settingBtn = findViewById(R.id.nav_setting);
        ImageView profileBtn = findViewById(R.id.nav_profile);
         ImageView homeBtn = findViewById(R.id.nav_home);
                   
            homeBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            profileBtn.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
            sendBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            settingBtn.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            nav_cards.setColorFilter(Color.parseColor("#808080"),PorterDuff.Mode.SRC_IN);
            
            
        //SELECTOR TO ADD BACKGROUND//
       TextView send_btn = findViewById(R.id.send_btn);
        TextView home_Btn = findViewById(R.id.home_btn);
        TextView send_Btn = findViewById(R.id.send_btn);
        TextView setting_Btn = findViewById(R.id.setting_btn);
         TextView profile_Btn = findViewById(R.id.profile_btn);
        profile_Btn.setTextColor(Color.parseColor("#02133C"));
       
           
homeBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent homeItent = new Intent(profile.this,dashboard_home.class);
        finish();
       startActivity(homeItent);
    }
});
        
       sendBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent transferIntent = new Intent(profile.this,transfer.class);
        finish();
        startActivity(transferIntent);
        
    }
});
                settingBtn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
    Intent settingsItent = new Intent(profile.this,settings.class);
        finish();
    startActivity(settingsItent);
        
    }
});
       
    profileIcon = findViewById(R.id.profileIcon);
   //Button   select_image = findViewById(R.id.select_image);
   
  profileIcon.setOnClickListener(new View.OnClickListener(){
   @Override 
public void onClick(View v) {
       selectImage();
    
       
}    
});
           
           
      nav_cards.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
     Intent MyCardItent = new Intent(profile.this,my_card.class);
      finish();          
   startActivity(MyCardItent);
            }
    });
        
   loadLocalImage(); 
/*        
try {
    File directory = new File(getExternalFilesDir(null), "Uploads");
    if (!directory.exists()) {
        directory.mkdirs();
    }
    File file = new File(directory, "profile_image.jpg");
    if (file.exists()) {
        uploadImage(file);
    } else {
       // selectImage();
            CustomToast.show(profile.this, "Error loading image 2");

    }
} catch (Exception e) {
    CustomToast.show(profile.this, "Error loading image" + e.getMessage());
}*/
     ViewGroup rootView = findViewById(R.id.AllLayout);
      int color = Color.WHITE;
     setEditTextColor(rootView, color);
        
        
    }
    
   public void setEditTextColor(ViewGroup viewGroup, int color) {
    for (int i = 0; i < viewGroup.getChildCount(); i++) {
        View child = viewGroup.getChildAt(i);
        if (child instanceof EditText) {
          //  ((EditText) child).setTextColor(color);
        } else if (child instanceof ViewGroup) {
           // setEditTextColor((ViewGroup) child, color);
        }
    }
}
    
        //PROFILE FILE(IMAGE) SELECTION FUNCTIONS//
    private void selectImage() {
        //Intent intent = new Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(intent, REQUEST_CODE);
    }
    
       @Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    super.onActivityResult(requestCode, resultCode, data);
    if (requestCode == REQUEST_CODE && resultCode == RESULT_OK && data != null) {
        Uri selectedImageUri = data.getData();
        try {
            File directory = new File(getExternalFilesDir(null), "Uploads");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            File file = new File(directory, "profile_image.jpg");
            if (file.exists()) {
                file.delete();
            }
            FileOutputStream fos = new FileOutputStream(file);
            Bitmap bitmap = BitmapFactory.decodeStream(getContentResolver().openInputStream(selectedImageUri));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
            fos.close();
            Bitmap circularBitmap = getRoundedShape(bitmap);
            profileIcon.setImageBitmap(circularBitmap);
            CustomToast.show(this, "About to upload image");
            uploadImage(file);
        } catch (IOException e) {
            CustomToast.show(this, "Error loading image");
        }
    }
}
   
private void saveImage(Bitmap bitmap) {
    try {
        File directory = new File(getExternalFilesDir(null), "Uploads");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file = new File(directory, "profile_image.jpg");
        FileOutputStream fos = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
        fos.close();
        CustomToast.show(this, "Image saved locally");
    } catch (IOException e) {
        CustomToast.show(this, "Error saving image");
    }
}
       private void uploadImage(final File file) {
    CustomToast.show(profile.this, "Uploading...");
    new Thread(new Runnable() {
        @Override
        public void run() {
            String boundary = "*****";
            String lineEnd = "\r\n";
            String twoHyphens = "--";
            String url = "http://localhost:8080/v1/Add_info/upload_profile_picture.php";                                                         
            fetch_user_data FetchUserData = new fetch_user_data(profile.this);
            FetchUserData.UserData();
            final String SessionID = FetchUserData.SessionID;
            final String UserID = FetchUserData.UserID;
             try {
                URL urlObj = new URL(url);
                HttpURLConnection conn = (HttpURLConnection) urlObj.openConnection();
                conn.setDoOutput(true);
                conn.setUseCaches(false);
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Connection", "Keep-Alive");
                conn.setRequestProperty("ENCTYPE", "multipart/form-data");
                conn.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + boundary);
                DataOutputStream dos = new DataOutputStream(conn.getOutputStream());
                dos.writeBytes(twoHyphens + boundary + lineEnd);
                dos.writeBytes("Content-Disposition: form-data; name=\"sessionID\"" + lineEnd);
                dos.writeBytes(lineEnd);
                dos.writeBytes(SessionID);
                dos.writeBytes(lineEnd);
                dos.writeBytes(twoHyphens + boundary + lineEnd);
                dos.writeBytes("Content-Disposition: form-data; name=\"userID\"" + lineEnd);
                dos.writeBytes(lineEnd);
                dos.writeBytes(UserID);
                dos.writeBytes(lineEnd);
                dos.writeBytes(twoHyphens + boundary + lineEnd);
                dos.writeBytes("Content-Disposition: form-data; name=\"img\";filename=\"" + file.getName() + "\"" + lineEnd);
                dos.writeBytes(lineEnd);
                FileInputStream fis = new FileInputStream(file);
                byte[] buffer = new byte[1024];
                int length;
                while ((length = fis.read(buffer)) != -1) {
                    dos.write(buffer, 0, length);
                }
                fis.close();
                dos.writeBytes(lineEnd);
                dos.writeBytes(twoHyphens + boundary + twoHyphens + lineEnd);
                dos.flush();
                dos.close();
                int responseCode = conn.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = conn.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    String line;
                    final StringBuilder response = new StringBuilder();
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();
                    
                    String responseBody = response.toString().trim();
                    JSONObject jsonObject = new JSONObject(responseBody);
                    String status_message = jsonObject.getString("status_message");
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (status_message.equals("success")) {
                                Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                                saveImage(bitmap);
                                loadLocalImage();
                                CustomToast.show(profile.this, "Image uploaded successfully");
                            } else {
                                CustomToast.show(profile.this, "Failed to upload image "+ status_message);
                            }
                        }
                    });
                } else {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            CustomToast.show(profile.this, "Error uploading image.");
                        }
                    });
                }
            } catch (final Exception e) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        CustomToast.show(profile.this, "Error uploading image. Please try again." + e.getMessage());
                    }
                });
            }
        }
    }).start();
}

  
    
   private void SendRequest(){
    fetch_user_data FetchUserData = new fetch_user_data(profile.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    SharedPreferences Picture = getSharedPreferences("Session",MODE_PRIVATE);
    String image_path = Picture.getString("Image_path","");

    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/profile_picture.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("image_path",image_path);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
        @Override
        public void onSuccess(String response) {
            try {
                JSONObject jsonObject = new JSONObject(response);
                String image = jsonObject.getString("Image_path");
                String imageUrl = "http://localhost:8080/Uploads/" + image;
                loadAndSaveImage(imageUrl);
            } catch (Exception e) {
                loadLocalImage();
            }
        }

        @Override
        public void onFailure(String error) {
            CustomToast.show(profile.this,  error);
            loadLocalImage();
        }
    });
}

private void loadAndSaveImage(String imageUrl){
    new Thread(new Runnable() {
    @Override
    public void run() {
        try {
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.connect();
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                final Bitmap bitmap = BitmapFactory.decodeStream(connection.getInputStream());
                final Bitmap circularBitmap = getRoundedShape(bitmap);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        profileIcon.setImageBitmap(circularBitmap);
                    }
                });
                saveImageToLocalStorage(bitmap);
            } else {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        loadLocalImage();
                    }
                });
            }
        } catch (Exception e) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    loadLocalImage();
                }
            });
        }
    }
}).start();
}

    private void saveImageToLocalStorage(Bitmap bitmap){
    try {
        File directory = new File(getExternalFilesDir(null), "Uploads");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file = new File(directory, "profile_image.jpg");
        FileOutputStream out = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out);
        out.flush();
        out.close();
        SharedPreferences User = getSharedPreferences("Session", MODE_PRIVATE);
        SharedPreferences.Editor editor = User.edit();
        editor.putString("Image_path", file.getAbsolutePath());
        editor.apply();
    } catch (Exception e) {
        CustomToast.show(profile.this, "Error saving image: " + e.getMessage());
    }
}

    private void loadLocalImage(){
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
        CustomToast.show(profile.this, "Error loading image: " + e.getMessage());
        int savedImagePath = R.drawable.no_image;
        Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), savedImagePath);
        Bitmap circularBitmap = getRoundedShape(savedBitmap);
        profileIcon.setImageBitmap(circularBitmap);
    }
}
    private void UpdateForm(){
       fetch_user_data fetchUserData = new fetch_user_data(profile.this);
       fetchUserData.UserData();
       String NewAddr = fetchUserData.Addr;
       String NewState = fetchUserData.State;
       String NewKin = fetchUserData.NextKin;
       String NewRelation = fetchUserData.Relationship;
       String NewOccupation = fetchUserData.Occupation; 
        
       NextKin.setText(NewKin);
       Relationship.setText(NewRelation);
       Occupation.setText(NewOccupation);
       Addr.setText(NewAddr);
       State.setText(NewState);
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
       
      public int dpToPx (int dp){
    float density = getResources().getDisplayMetrics().density;
    return Math.round((float) dp * density);
        }  
        
   private void changeTheme(){
       if(ThemeStatus){
    close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
    more.setColorFilter(Color.WHITE);
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);
         more.setColorFilter(Color.BLACK);    
     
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
    SessionVerifier verifier = new SessionVerifier(profile.this);
if (verifier.verifySession()) {
    //DO NOTHING
}else{
    Intent intent = new Intent(profile.this, MainActivity.class);
    startActivity(intent);
}
       session_checker checker = new session_checker(profile.this);
        checker.checkSession();
    UpdateForm();
        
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