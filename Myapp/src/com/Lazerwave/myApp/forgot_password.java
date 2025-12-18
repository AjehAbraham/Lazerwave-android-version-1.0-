package com.Lazerwave.myApp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.IOException;
import android.util.Log;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import java.net.URLEncoder;
import android.os.Handler;
import android.view.ViewGroup;

public class forgot_password extends Activity {
    private boolean ThemeStatus;
    private String Email;
    private TextView error_message;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.forgot_password);
        ThemeStatus = ThemeManager.CurrentStatus;
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.navy_blue));

        Button login = findViewById(R.id.btn_back_to_login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent loginPage = new Intent(forgot_password.this, MainActivity.class);
                startActivity(loginPage);
            }
        });
        
             final EditText UserEmail = findViewById(R.id.emailEditText);
        final EditText emailEditText = findViewById(R.id.emailEditText);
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
        
       Button submitButton = findViewById(R.id.submitButton);
        submitButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                 Email = UserEmail.getText().toString();
                String emailPattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
                if(!Email.isEmpty() && Email.matches(emailPattern)){
                    //START SENDING REQUEST 
                    new Thread(new Runnable() {
        @Override
        public void run() {
                
            try {
                
           runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        CustomToast.show(forgot_password.this, "Sending request...");
                    }
                });
                URL url = new URL("http://localhost:8080/v1/auth/forgot_password.php");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                String params = "email=" + URLEncoder.encode(Email, "UTF-8");
                connection.setDoOutput(true);
                OutputStream outputStream = connection.getOutputStream();
                outputStream.write(params.getBytes());
                outputStream.close();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        CustomToast.show(forgot_password.this, "Request sent. Getting response...");
                    }
                });
                int responseCode = connection.getResponseCode();
                final int finalResponseCode = responseCode;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        CustomToast.show(forgot_password.this, "Response code: " + finalResponseCode);
                    }
                });
                if (responseCode == 200) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    String line;
                    StringBuilder response = new StringBuilder();
                    while ((line = bufferedReader.readLine()) != null) {
                        response.append(line);
                    }
                    bufferedReader.close();
                    String contentType = connection.getHeaderField("Content-Type");
                    if (contentType != null && contentType.contains("application/json")) {
                        try {
                            final JSONObject jsonObjects = new JSONObject(response.toString());
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    CustomToast.show(forgot_password.this, "json " + jsonObjects.toString());
                                }
                            });
                        } catch (Exception e) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    CustomToast.show(forgot_password.this, "Error parsing JSON response");
                                }
                            });
                        }
                    } else {
                        final String finalResponse = response.toString();
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                CustomToast.show(forgot_password.this, "Response " + finalResponse);
                            }
                        });
                    }
                } else {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            CustomToast.show(forgot_password.this, "Error: " + finalResponseCode);
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
                final String finalErrorMessage = e.getMessage();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        CustomToast.show(forgot_password.this, "Unexpected error: " + finalErrorMessage);
                    }
                });
            }
        }
    }).start();
                    
                    //END OF REQUEST//
                }else{
                    error_message.setText("Please enter a valid email");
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


         @Override
    protected void onResume() {
    super.onResume();
          ThemeManager.setTheme(this);
    if (ThemeManager.CurrentStatus != ThemeStatus) {
        ThemeStatus = ThemeManager.CurrentStatus;
        recreate();
    } else {
        ThemeStatus = ThemeManager.CurrentStatus;
       // changeTheme();
    }
    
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