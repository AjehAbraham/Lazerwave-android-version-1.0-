
package com.Lazerwave.myApp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.Spinner;
import android.text.TextWatcher;
import android.text.Editable;
import android.widget.TextView;
import android.view.ViewGroup;
import android.view.View;


public class create_account extends Activity {

    private EditText emailEditText,passwordEditText,rePasswordEditText;
    private Button submitButton,btnBackToLogin;
    private DatabaseHelper dbHelper;
    private Spinner spinner;
    private boolean ThemeStatus;
    private TextView error_message;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

                //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

          Window window = getWindow();
          window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
          window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
        
        
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        rePasswordEditText = findViewById(R.id.rePasswordEditText);
        submitButton = findViewById(R.id.submitButton);
        btnBackToLogin = findViewById(R.id.btn_back_to_login);

        dbHelper = new DatabaseHelper(this);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
            btnBackToLogin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
            Intent intent = new Intent(create_account.this, MainActivity.class);
            startActivity(intent);
                    finish();
                }
            });
        
      spinner = findViewById(R.id.spinner);   
        String [] options = {"Nigeria","Ghana","South Africa","Kenya","France"};
        int []   images = {R.drawable.nigeria_flag,R.drawable.ghana_flag,R.drawable.south_africa_flag,R.drawable.kenya_flag,R.drawable.france_flag};  
         CustomAdapter adapter = new CustomAdapter(this,options,images);
        spinner.setAdapter(adapter);
        //spinner.setBackground(null);  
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
                  error_message.setText("Invalid email Address");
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
       String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$";
          if(passwordEditText.getText().toString().matches(pattern)){
           passwordEditText.setBackgroundResource(R.drawable.edit_text);
              error_message.setText("");
          }else{
              passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);
             error_message.setText("password contain at least one uppercase,one lowercase,one number,one special character and 8 in length");
            
          } 
      }    
     });  
        
      rePasswordEditText.addTextChangedListener(new TextWatcher(){
      @Override
      public void beforeTextChanged(CharSequence s,int start,int count,int before){}
      @Override
      public void onTextChanged(CharSequence s,int start,int count,int after){}
      @Override
      public void afterTextChanged(Editable s){
          if(passwordEditText.getText().toString().equals(rePasswordEditText.getText().toString())){
             rePasswordEditText.setBackgroundResource(R.drawable.edit_text);
             passwordEditText.setBackgroundResource(R.drawable.edit_text); 
             error_message.setText(""); 
          }else{
              error_message.setText("Password mismatch(password must be same)");
             rePasswordEditText.setBackgroundResource(R.drawable.edit_text_danger);
             passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);  
             emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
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

    
    private void registerUser() {
        String email = emailEditText.getText().toString();
        String password = passwordEditText.getText().toString();
        String rePassword = rePasswordEditText.getText().toString();

        if (validateInput(email, password, rePassword)) {
            dbHelper.registerUser(this,email,password);
            Toast.makeText(this, "Registration successful", Toast.LENGTH_SHORT).show();
            emailEditText.setText("");
            passwordEditText.setText("");
            rePasswordEditText.setText("");
            
            Intent intent = new Intent(create_account.this, MainActivity.class);
            startActivity(intent);
            finish();
        } else {
            if(email.isEmpty() && password.isEmpty() && rePassword.isEmpty()){
            rePasswordEditText.setBackgroundResource(R.drawable.edit_text_danger);
             passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);  
             emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
            } 
                
        }
    }

private boolean validateEmail(String email) {
    String emailPattern = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
    return email.matches(emailPattern);
}
    
private boolean validatePassword(String password) {
    String passwordPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$";
    return password.matches(passwordPattern);
}
    private boolean validateCountry(){
        String[] pattern = {"Nigeria","Ghana","South Africa","Kenya","France"};
        String seletedCountry = spinner.getSelectedItem().toString();
        for(String country : pattern){
            if(country.equals(seletedCountry)){
             spinner.setBackgroundResource(R.drawable.edit_text);   
             return true;   
            }
        }
        spinner.setBackgroundResource(R.drawable.edit_text_danger);
        return false;
    }
    private boolean validateInput(String email, String password, String rePassword) {
        if (email.isEmpty() || password.isEmpty() || rePassword.isEmpty()) {
            return false;
        }
        if(!validateEmail(email)){
   emailEditText.setBackgroundResource(R.drawable.edit_text_danger);
            return false;
        }else{
    emailEditText.setBackgroundResource(R.drawable.edit_text);
        }
        if(!validatePassword(password)){
      passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);
            return false;
        }else{
       passwordEditText.setBackgroundResource(R.drawable.edit_text);
        }
        
        if (!password.equals(rePassword)) {
           rePasswordEditText.setBackgroundResource(R.drawable.edit_text_danger);
             passwordEditText.setBackgroundResource(R.drawable.edit_text_danger);  
   
          return false;
        }else{
       passwordEditText.setBackgroundResource(R.drawable.edit_text);
      rePasswordEditText.setBackgroundResource(R.drawable.edit_text);
        }
        if(!validateCountry()){
            spinner.setBackgroundResource(R.drawable.edit_text_danger);
            return false;
        }else{
      spinner.setBackgroundResource(R.drawable.edit_text);
        }
        return true;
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

   }
       
 /*       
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
 */
        
        
}