package com.Lazerwave.myApp;


import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.widget.ImageView;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextWatcher;
import android.text.Editable;
import android.view.MotionEvent;
import android.text.InputType;
import android.text.method.PasswordTransformationMethod;
import android.os.Handler;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.view.inputmethod.InputMethodManager;
import android.Manifest;
import android.content.pm.PackageManager;

public class change_transaction_pin extends Activity {
     private ImageView close_page;
     private boolean ThemeStatus; 
     private numeric_keypad numeric_keyPad;
     private static final int REQUEST_CODE = 101;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
          ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.change_transaction_pin);
        ThemeStatus = ThemeManager.CurrentStatus;
        //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

       Window window = getWindow();
       window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
       getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        
       
       close_page = findViewById(R.id.close_page);
      close_page.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          finish();
          
      }       
      });  
          



EditText editText1 = findViewById(R.id.edit_text_1);
EditText editText2 = findViewById(R.id.edit_text_2);
EditText editText3 = findViewById(R.id.edit_text_3);
EditText editText4 = findViewById(R.id.edit_text_4);

EditText[] editTexts = {editText1, editText2, editText3, editText4};

   for (int i = 0; i < editTexts.length; i++) {
    editTexts[i].setFocusable(false);
    editTexts[i].setFocusableInTouchMode(false);
    editTexts[i].setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
}

editTexts[0].setFocusable(true);
editTexts[0].setFocusableInTouchMode(true);
editTexts[0].requestFocus();

for (int i = 0; i < editTexts.length; i++) {
    final int index = i;
    editTexts[i].addTextChangedListener(new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

        @Override
        public void afterTextChanged(Editable s) {}

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (s.length() == 1 && index < editTexts.length - 1) {
                editTexts[index + 1].setFocusable(true);
                editTexts[index + 1].setFocusableInTouchMode(true);
                editTexts[index + 1].requestFocus();
            }
        }
    });

    editTexts[i].setOnKeyListener(new View.OnKeyListener() {
        @Override
        public boolean onKey(View v, int keyCode, KeyEvent event) {
            if (keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN && index > 0) {
                if (editTexts[index].getText().length() == 0) {
                    editTexts[index].setFocusable(false);
                    editTexts[index].setFocusableInTouchMode(false);
                    editTexts[index - 1].setFocusable(true);
                    editTexts[index - 1].setFocusableInTouchMode(true);
                    editTexts[index - 1].requestFocus();
                    editTexts[index - 1].setSelection(editTexts[index - 1].getText().length());
                    return true;
                }
            }
            return false;
        }
    });
}
     
  changeTheme();
  AddNumericKeypad();
     
    }
 
   public void AddNumericKeypad(){
    try{
        numeric_keyPad = new numeric_keypad(change_transaction_pin.this);
        numeric_keyPad.setOnAllEditTextsFilledListener(new numeric_keypad.OnAllEditTextsFilledListener() {
    @Override
    public void onAllEditTextsFilled(String[] values) {
        StringBuilder allValues = new StringBuilder();
        for (String value : values) {
            allValues.append(value.replace("|", ""));
        }
        String finalValue = allValues.toString();
        CustomToast.show(change_transaction_pin.this, "Value: " + finalValue);
    }
});
     
        LinearLayout keypad_linearLayout = findViewById(R.id.keypad_linearLayout);
        keypad_linearLayout.addView(numeric_keyPad.numericKeypadView);
        keypad_linearLayout.post(new Runnable() {
            @Override
            public void run() {
                numeric_keyPad.KeypadButton();
                numeric_keyPad.hideFocus();
                numeric_keyPad.setThemeKeypad(true);
            }
        });
        ImageView close_keypad = numeric_keyPad.numericKeypadView.findViewById(R.id.close_keypad);
        close_keypad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                keypad_linearLayout.removeAllViews();
            }
        });
     ImageView biometric_pad = numeric_keyPad.numericKeypadView.findViewById(R.id.biometric_pad);
    BiometricAuthenticator biometricAuthenticator = new BiometricAuthenticator(change_transaction_pin.this);

     biometric_pad.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
        if (checkSelfPermission(Manifest.permission.USE_BIOMETRIC) != PackageManager.PERMISSION_GRANTED) {
    if (shouldShowRequestPermissionRationale(Manifest.permission.USE_BIOMETRIC)) {
                CustomToast.show(change_transaction_pin.this, "Biometric permission is required for authentication");
            }
            requestPermissions(new String[]{Manifest.permission.USE_BIOMETRIC}, REQUEST_CODE);
        } else {
            BiometricAuthenticator biometricAuthenticator = new BiometricAuthenticator(change_transaction_pin.this);
            biometricAuthenticator.setAuthenticationResultListener(new BiometricAuthenticator.AuthenticationResultListener() {
                @Override
                public void onAuthenticationSucceeded() {
                    CustomToast.show(change_transaction_pin.this, "successful");
                }

                @Override
                public void onAuthenticationFailed() {
                    CustomToast.show(change_transaction_pin.this, "Failed");
                }

                @Override
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    CustomToast.show(change_transaction_pin.this, "Error occured");
                }
            });
            biometricAuthenticator.authenticate();
        }
    }
});
 
     
        View view = getCurrentFocus();
        view.postDelayed(new Runnable(){
            @Override
            public void run(){
                if (view != null) {
                    InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        },100);
    } catch (Exception e) {}
}
   private void hideSoftKeyBoard(){
            View view = getCurrentFocus();
       view.postDelayed(new Runnable(){
       @Override
       public void run(){
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
       }  
       },20);   
    
   }
 @Override
public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    if (requestCode == REQUEST_CODE) {
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // Permission granted, proceed with biometric authentication
            BiometricAuthenticator biometricAuthenticator = new BiometricAuthenticator(change_transaction_pin.this);
            biometricAuthenticator.setAuthenticationResultListener(new BiometricAuthenticator.AuthenticationResultListener() {
                @Override
                public void onAuthenticationSucceeded() {
                    CustomToast.show(change_transaction_pin.this, "successful");
                }

                @Override
                public void onAuthenticationFailed() {
                    CustomToast.show(change_transaction_pin.this, "Failed");
                }

                @Override
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    CustomToast.show(change_transaction_pin.this, "Error occured");
                }
            });
            biometricAuthenticator.authenticate();
        } else {
            // Permission denied
            CustomToast.show(change_transaction_pin.this, "Permission denied");
        }
    }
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
     hideSoftKeyBoard();
        
   }
    
  /*  private boolean doubleBackToExitPressedOnce = false;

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