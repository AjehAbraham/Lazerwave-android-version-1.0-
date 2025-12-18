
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
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.os.Handler;
import org.json.JSONObject;
import java.util.Date;
import java.security.SecureRandom;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.content.Intent;

public class MainActivity extends Activity {

    private Button button;
    private TextView textView;
    private EditText emailEditText,passwordEditText;
    private boolean ThemeStatus;
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom random = new SecureRandom();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_main);
        //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();
         ThemeStatus = ThemeManager.CurrentStatus;
        
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
        
        
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);

        Button btnRegister = findViewById(R.id.regPage);
        btnRegister.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent intent = new Intent(MainActivity.this, create_account.class);
                startActivity(intent);
            }
        });
            
     TextView forgotPassword = findViewById(R.id.forgot_password);
            
            forgotPassword.setOnClickListener(new View.OnClickListener(){
                    
             @Override
             public void onClick(View v){
                     Intent  ForgotPassword = new Intent(MainActivity.this, forgot_password.class);
                     startActivity(ForgotPassword);
             }  
            });      
     error_message = findViewById(R.id.error_message);
    
    emailEditText.addTextChangedListener(new TextWatcher(){
          @Override
          public void beforeTextChanged(CharSequence s,int start,int count,int after){}
          @Override
          public void onTextChanged(CharSequence s,int start,int before,int count){}
          @Override
          public void afterTextChanged(Editable s){
           String emailPattern = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
              if(emailEditText.getText().toString().matches(emailPattern)){
                  emailEditText.setBackgroundResource(R.drawable.edit_text);
                  error_message.setText("");
              }else{
                  emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
                  error_message.setText("Invalid email pattern");
              }
          }
      });
        
    passwordEditText.addTextChangedListener(new TextWatcher(){
     @Override
     public void beforeTextChanged(CharSequence s,int start,int count,int after){}
      @Override
      public void onTextChanged(CharSequence s,int start,int count,int after){} 
      @Override
      public void afterTextChanged(Editable s){
       if(passwordEditText.getText().toString().isEmpty()){
           passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);
              error_message.setText("");
          }else{
              passwordEditText.setBackgroundResource(R.drawable.edit_text);
             error_message.setText("");
            
          } 
      }    
     }); 

    View rootView = findViewById(R.id.rootView);
      changeEditTextColor(rootView);
    }
    public void changeEditTextColor(View view) {
    if (view instanceof ViewGroup) {
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childView = viewGroup.getChildAt(i);
            if (childView instanceof ViewGroup) {
                changeEditTextColor(childView);
            } else if (childView instanceof EditText) {
                EditText editText = (EditText) childView;
                editText.setTextColor(getResources().getColor(R.color.grey));
            }
        }
    } else if (view instanceof EditText) {
        EditText editText = (EditText) view;
        editText.setTextColor(getResources().getColor(R.color.grey));
    }
}
       
    public void submitForm(View view){
        String email = emailEditText.getText().toString();
        String password = passwordEditText.getText().toString();

        if(validateInput(email,password)){
            login(email,password);
        }else{
            if(email.isEmpty() || password.isEmpty()){
      passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);
      emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
            }else{
      passwordEditText.setBackgroundResource(R.drawable.edit_text);
      emailEditText.setBackgroundResource(R.drawable.edit_text);
            }         
        }
    }
  private boolean validateInput(String email, String password) {
    if (email.isEmpty()) {
        error_message.setText("Please enter your email");
        emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
        return false;
    } else if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
        error_message.setText("Please enter a valid email");
        emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
        return false;
    }

    if (password.isEmpty()) {
        error_message.setText("Please enter your password");
        passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);
        return false;
    }
    passwordEditText.setBackgroundResource(R.drawable.edit_text);
    emailEditText.setBackgroundResource(R.drawable.edit_text);
    return true;         
}
    

    public static String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return sb.toString();
    }

    
    private boolean  start = false;
    private TextView error_message;
    private void login(String email, String password){
    String deviceName = android.os.Build.MODEL;
    String Identifier = (generateRandomString(12)); 
        
      passwordEditText.setBackgroundResource(R.drawable.edit_text);
      emailEditText.setBackgroundResource(R.drawable.edit_text);
     //CustomToast.show(MainActivity.this, ""+deviceName+ Identifier);           
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/auth/login.php", "POST");
    requestSender.addParam("email", email);
    requestSender.addParam("password", password);
    requestSender.addParam("device", deviceName);
    requestSender.addParam("uniqueID", Identifier);        
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
        error_message.setText(response);
        try {
            final JSONObject jsonObjects = new JSONObject(response.toString());
            if(jsonObjects.getString("status_code").equals("200")){
              passwordEditText.setBackgroundResource(R.drawable.edit_text);
              emailEditText.setBackgroundResource(R.drawable.edit_text);
                  
                error_message.setText("");
                String Surname = jsonObjects.getString("Surname");
                String First_name = jsonObjects.getString("First_name");
                String Last_name = jsonObjects.getString("Last_name");  
                String Email = jsonObjects.getString("Email");
                String Country = jsonObjects.getString("Country");
                String Gender = jsonObjects.getString("Gender");
                String UserID = jsonObjects.getString("id");
                String Acct_no = jsonObjects.getString("Account_no");
                String Acct_bal = jsonObjects.getString("Account_balance");
                String timestamp = jsonObjects.getString("Date");
                String SessionID = jsonObjects.getString("sessionID");
                
                String[] InfoArray = {"State", "Addr", "Tel"};
                boolean containsAllKeys = true;

                for (String key : InfoArray) {
                if (!jsonObjects.has(key)) {
                containsAllKeys = false;
                break;
               }
                }
              String[] keys = {"Username"};
              boolean containsUserName = true;

              for (String key : keys) {
              if (!jsonObjects.has(key)) {
              containsUserName = false;
           break; 
              }
}
          String[] Contain = {"Dob","LGA","Mother_name","State_origin","Next_kin","Relationship","Occupation"};
            boolean ContainMore = true;
            for(String More : Contain){
                if(!jsonObjects.has(More)){
                    ContainMore = false;
                    break;
                }
            }
            
              try {
       CryptoManager cryptoManager = new CryptoManager(MainActivity.this);
       String encryptedData_Surname = cryptoManager.encrypt(Surname);
       String encryptedData_Last_name =  cryptoManager.encrypt(Last_name) ;
       String encryptedData_First_name = cryptoManager.encrypt(First_name);
       String encryptedData_Email = cryptoManager.encrypt(Email);
       String encryptedData_Country = cryptoManager.encrypt(Country);
       String encryptedData_Gender = cryptoManager.encrypt(Gender);
       String encryptedData_SessionID = cryptoManager.encrypt(SessionID);
       String encryptedData_UserID = cryptoManager.encrypt(UserID);
       String encryptedData_Acct_no = cryptoManager.encrypt(Acct_no);
       String  encryptedData_Acct_bal = cryptoManager.encrypt(Acct_bal);
                        
       SharedPreferences UserDetails =   getSharedPreferences("Session",MODE_PRIVATE);
       SharedPreferences.Editor editor = UserDetails.edit();
       editor.putString("Surname", encryptedData_Surname);
       editor.putString("First_name", encryptedData_First_name);
       editor.putString("Email", encryptedData_Email);
       editor.putString("Country", encryptedData_Country);                         
       editor.putString("Gender", encryptedData_Gender);                 
       editor.putString("UserID", encryptedData_UserID);
       editor.putString("Acct_no", encryptedData_Acct_no);                 
       editor.putString("Acct_bal", encryptedData_Acct_bal);
       editor.putString("Last_name", encryptedData_Last_name);
        editor.putString("SessionID", encryptedData_SessionID);   
        editor.putString("Date", timestamp);
                      
         if (containsAllKeys) {
        String Tel = jsonObjects.getString("Tel");  
        String Addr = jsonObjects.getString("Addr");
        String State = jsonObjects.getString("State");
                 
       String encryptedData_Tel = cryptoManager.encrypt(Tel);
       String encryptedData_Addr = cryptoManager.encrypt(Addr);
       String encryptedData_State = cryptoManager.encrypt(State);    
                 
       editor.putString("Info","true");         
       editor.putString("Tel", encryptedData_Tel);   
       editor.putString("Addr", encryptedData_Addr);    
       editor.putString("State", encryptedData_State);                   
              } else {}
       if(containsUserName){
       String Username = jsonObjects.getString("Username");
       String encryptedData_Username = cryptoManager.encrypt(Username);
       editor.putString("Username", encryptedData_Username);      
       }else{}    
                  
        if(ContainMore){
        String Dob = jsonObjects.getString("Dob");
        String Lga = jsonObjects.getString("LGA");
        String MotherName = jsonObjects.getString("Mother_name");
        String Next_kin = jsonObjects.getString("Next_kin");
        String Relationship = jsonObjects.getString("Relationship");
        String Occupation = jsonObjects.getString("Occupation");          
        String State_origin = jsonObjects.getString("State_origin");
            
       String encryptedData_Dob = cryptoManager.encrypt(Dob);
       String encryptedData_Lga = cryptoManager.encrypt(Lga);
       String encryptedData_State_origin = cryptoManager.encrypt(State_origin);    
       String encryptedData_MotherName = cryptoManager.encrypt(MotherName);
       String encryptedData_NextKin = cryptoManager.encrypt(Next_kin);
       String encryptedData_Occupation = cryptoManager.encrypt(Occupation);    
       String encryptedData_RelationShip = cryptoManager.encrypt(Relationship);    
            
       editor.putString("More", "true");    
       editor.putString("Dob",encryptedData_Dob);
       editor.putString("LGA",encryptedData_Lga);
       editor.putString("State_origin",encryptedData_State_origin);
       editor.putString("Mother_name",encryptedData_MotherName);
       editor.putString("Next_kin",encryptedData_NextKin);
       editor.putString("Occupation",encryptedData_Occupation);
       editor.putString("Relationship",encryptedData_RelationShip); 
            
        }else{}                
                      
           editor.commit();    
        Intent intent = new Intent(MainActivity.this, dashboard_home.class);
       startActivity(intent);              
                              
     } catch (Exception e) {
    //HANDLING EXCEPTION
             error_message.setText("Erorr:please restart app if error continue");
        }
                
            }else if(jsonObjects.getString("status_code").equals("100")){
                
             error_message.setText(jsonObjects.getString("status_message"));   
            passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);
            emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
             
            }else{
                
                
            }   
                
        } catch (Exception e) {
           error_message.setText("Unknown error: " + response);
            passwordEditText.setBackgroundResource(R.drawable.edit_text);
            emailEditText.setBackgroundResource(R.drawable.edit_text);
             
        }
    }

    @Override
    public void onFailure(String error) {
        error_message.setText(error);
        passwordEditText.setBackgroundResource(R.drawable.edit_text);
       emailEditText.setBackgroundResource(R.drawable.edit_text);
             
    }
            
    });
            
         
}
        

        
   private void CheckSession(){
        SharedPreferences UserDetails =   getSharedPreferences("Session", MODE_PRIVATE);
         boolean Check_string = false;
          
           String[] keys = {"Surname", "First_name", "Email", "Country", "Gender", "Last_name", "SessionID", "Date","UserID", "Acct_no", "Acct_bal"};

for (String key : keys) {
    if (UserDetails.contains(key)) {
       // String value = sharedPreferences.getString(key, "");
        Check_string = true;
            
    }
}
           
    if(Check_string == true){
                   
             Intent intent = new Intent(MainActivity.this, dashboard_home.class); 
                   startActivity(intent);
                  finish();
           }else{
                   
             SharedPreferences.Editor editor = UserDetails.edit();
                   editor.clear();
               editor.apply();
           }
           
           
           
   } 
    
               @Override
    protected void onResume() {
    super.onResume();
        CheckSession();
          ThemeManager.setTheme(this);
    if (ThemeManager.CurrentStatus != ThemeStatus) {
        ThemeStatus = ThemeManager.CurrentStatus;
        recreate();
    } else {
        ThemeStatus = ThemeManager.CurrentStatus;
        
    }
    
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