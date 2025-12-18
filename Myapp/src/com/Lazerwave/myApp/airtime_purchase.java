
package com.Lazerwave.myApp;

import android.app.Activity;
import android.content.Intent;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.view.WindowManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.widget.Toast;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextWatcher;
import android.text.Editable;
import android.view.inputmethod.InputMethodManager;
import org.json.JSONObject;
import org.json.JSONArray;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Button;
import android.content.SharedPreferences;
import java.text.DecimalFormat;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.FrameLayout;
import android.animation.ObjectAnimator;
import android.view.inputmethod.InputMethodManager;


import java.util.List;
import java.util.ArrayList;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.view.ViewGroup;


import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import android.os.Vibrator;


public class airtime_purchase extends Activity {
    private EditText phoneNumberText;
    private Spinner spinner;
    private boolean ThemeStatus;
    private TextView error_message;
    private ImageView close_page, pickContact,cancel_transfer;
    private String Tel, selectedValue,provider;
    private LinearLayout listLayout;
    private ListView listView;
    private RadioGroup radioGroup, radioGroup2;
    private Button pay;
    private FrameLayout LoaderFrameLayout;
    private LinearLayout check_out, keypad_linearLayout;
    private Handler handler = new Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.airtime_purchase_activity);
        ThemeStatus = ThemeManager.CurrentStatus;
        // HIDE ACTION BAR AND ADD STATUS BAR COLOR
        getActionBar().hide();
        getWindow().setStatusBarColor(getResources().getColor(R.color.navy_blue));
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
   TextView history = findViewById(R.id.history);   
      history.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
      Intent intent = new Intent(airtime_purchase.this,history.class);
      intent.putExtra("type","Airtime purchase");
       startActivity(intent);           
      }   
      });         
            
               TextView  Info = findViewById(R.id.info);
     Info.setSelected(true);      
            
       spinner = findViewById(R.id.spinner);   
        String [] options = {"MTN NG","AIRTEL","GLO NG","9MOBILE"};
        int []   images = {R.drawable.mtn_logo,R.drawable.airtel_logo,R.drawable.glo_logo,R.drawable.mobile_logo};  
         CustomAdapter adapter = new CustomAdapter(this,options,images);
        spinner.setAdapter(adapter);
        spinner.setBackground(null);   
        
        phoneNumberText = findViewById(R.id.phone_number_edit_text);
        //SEARCH CLIBOARD FOR PHONE NUMBER AND PASTE IT //
        
    phoneNumberText.setOnFocusChangeListener(new View.OnFocusChangeListener() {
    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        if (hasFocus) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            if (clipboard.hasPrimaryClip() && clipboard.getPrimaryClip().getItemCount() > 0) {
                ClipData.Item item = clipboard.getPrimaryClip().getItemAt(0);
                 CharSequence text = item.getText();
                if (text != null && text.toString().matches("^(070|080|090|091|\\+234)\\d{8}$")) {
                   String TelNumber = text.toString();//.replace("+234","0").replace(" ","");
                    phoneNumberText.setText(TelNumber);
                    listView.setVisibility(View.GONE);
                    CustomToast.show(airtime_purchase.this, "Pasted from clipboard");
                    View view = getCurrentFocus();
              if (view != null) {
              InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
              imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
              }
                } else if(text != null){}else{
                }
            } else {
                Toast.makeText(airtime_purchase.this, "Clipboard is empty", Toast.LENGTH_SHORT).show();
            }
        }
    }
});
        
  
phoneNumberText.addTextChangedListener(new TextWatcher() {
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
                Tel = phoneNumberText.getText().toString();
                if(Tel.length() == 11){
                    phoneNumberText.setBackgroundResource(R.drawable.edit_text);
                    View view = getCurrentFocus();
                    if (view != null) {
                        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    }
                    VerifyPhoneNumber();
                }else{
                    phoneNumberText.setBackgroundResource(R.drawable.edit_text_danger);
                }
                if(Tel.length() <= 0){
                    listView.setVisibility(View.GONE);
                }
            }
        };
        handler.postDelayed(runnable, 2000); // 2000 milliseconds = 2 seconds

        if(phoneNumberText.getText().toString().length() <= 1){
            PhoneBookHistory();
        }
        if(listView.getAdapter() != null){
            filterList(s.toString());
        }
    }
});
        
        
         pickContact = findViewById(R.id.pick_contact_button);
       pickContact.setColorFilter(Color.parseColor("#02133C"),PorterDuff.Mode.SRC_IN);
           
        pickContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                View view = getCurrentFocus();
                 if (view != null) {
              InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
              imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
              }
            listView.setVisibility(View.GONE);    
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType(ContactsContract.CommonDataKinds.Phone.CONTENT_TYPE);
                startActivityForResult(intent, 1);
            }
        });
        changeTheme();
        error_message = findViewById(R.id.error_message);
         listLayout = findViewById(R.id.listLayout);
         listView = findViewById(R.id.listView);    
        
        EditText amount_textView = findViewById(R.id.amount_textView);
        Button submit_btn = findViewById(R.id.submit_btn);
       LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
         
amount_textView.addTextChangedListener(new TextWatcher(){
    @Override
    public void beforeTextChanged(CharSequence s,int start,int count,int after ){}
    @Override
    public void onTextChanged(CharSequence s, int start,int before,int count){}
    @Override
    public void afterTextChanged(Editable s){
        radioGroup.clearCheck();
        radioGroup2.clearCheck();
        selectedValue = amount_textView.getText().toString();
        amount_textView.removeTextChangedListener(this);
        try {
            String originalString = s.toString().replaceAll("₦", "").replaceAll(",", "");
            if (!originalString.isEmpty()) {
                long value = Long.parseLong(originalString);
              if (value < 10) {
    CustomToast.show(airtime_purchase.this, "Single digits");
} else if (value < 100) {
    CustomToast.show(airtime_purchase.this, "Tens");
} else if (value < 1000) {
    CustomToast.show(airtime_purchase.this, "Hundreds");
} else if (value < 10000) {
    CustomToast.show(airtime_purchase.this, "Thousands");
} else if (value < 100000) {
    CustomToast.show(airtime_purchase.this, "Tens of thousands");
} else if (value < 1000000) {
    CustomToast.show(airtime_purchase.this, "Hundreds of thousands");
} else {
    CustomToast.show(airtime_purchase.this, "Millions");
}    
            amount_textView.setBackgroundResource(R.drawable.edit_text);    
                DecimalFormat formatter = new DecimalFormat("#,###");
                String formattedString = "₦" + formatter.format(value);
                if (!amount_textView.getText().toString().equals(formattedString)) {
                    amount_textView.setText(formattedString);
                    amount_textView.setSelection(formattedString.length());
                }
            } else {
                amount_textView.setText("");
            amount_textView.setBackgroundResource(R.drawable.edit_text_danger);
            }
        } catch (Exception e) {}
        amount_textView.addTextChangedListener(this);
    }
});
      submit_btn.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
        String Amount = amount_textView.getText().toString().replace("₦","").replace(",", "");
        if(Amount.isEmpty() && (Tel == null || Tel.isEmpty() || Tel.length() != 11)){
            amount_textView.setBackgroundResource(R.drawable.edit_text_danger);
            phoneNumberText.setBackgroundResource(R.drawable.edit_text_danger);
            error_message.setVisibility(View.VISIBLE);
            error_message.setText("Please fill in all fields");
        }else if(Amount.isEmpty()){
            amount_textView.setBackgroundResource(R.drawable.edit_text_danger);
            phoneNumberText.setBackgroundResource(R.drawable.edit_text);
            error_message.setVisibility(View.VISIBLE);
            error_message.setText("Please enter an amount");
        }else if(Tel == null || Tel.length() != 11){
            phoneNumberText.setBackgroundResource(R.drawable.edit_text_danger);
            amount_textView.setBackgroundResource(R.drawable.edit_text);
            error_message.setVisibility(View.VISIBLE);
            error_message.setText("Please enter your phone number");
        }else if(Integer.parseInt(Amount) <= 49 ){
            amount_textView.setBackgroundResource(R.drawable.edit_text_danger);
            phoneNumberText.setBackgroundResource(R.drawable.edit_text);
            error_message.setVisibility(View.VISIBLE);
            error_message.setText("Please enter your Amount(above ₦50)");
        }else{
       
          View  loader_view = findViewById(R.id.loader_view);
           LoaderFrameLayout.setVisibility(View.VISIBLE);
           ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
           animation.setDuration(1100);
           animation.setRepeatCount(ObjectAnimator.INFINITE);    
           animation.start();       
            
            provider = spinner.getSelectedItem().toString();
            selectedValue = Amount;
            hideSoftKeyboard();
            verifyDetails();
            error_message.setVisibility(View.GONE);
            amount_textView.setBackgroundResource(R.drawable.edit_text);
            phoneNumberText.setBackgroundResource(R.drawable.edit_text);
        }
    }
});
    
   radioGroup2 = findViewById(R.id.radioGroup2);
        
radioGroup = findViewById(R.id.radioGroup);
radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        RadioButton radioButton = group.findViewById(checkedId);
        if (radioButton != null) {
            radioGroup2.clearCheck();
            selectedValue = radioButton.getText().toString().replace("₦","");
            amount_textView.setText(selectedValue);
            if(Tel != null && Tel.length() == 11){
                //verifyDetails();
                error_message.setVisibility(View.GONE);
            }else{
                error_message.setVisibility(View.VISIBLE);
                error_message.setText("Please enter your phone number");
            }
           // CustomToast.show(airtime_purchase.this," "+ selectedValue);
        }
    }
});
   // radioGroup = findViewById(R.id.radioGroup);
radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        RadioButton radioButton = group.findViewById(checkedId);
        if (radioButton != null) {
            radioGroup.clearCheck();
            selectedValue = radioButton.getText().toString().replace("₦","");
            amount_textView.setText(selectedValue);
            if(Tel != null && Tel.length() == 11){
               // verifyDetails();
                error_message.setVisibility(View.GONE);
            }else{
                error_message.setVisibility(View.VISIBLE);
                error_message.setText("Please enter your phone number");
            }
          //  CustomToast.show(airtime_purchase.this," "+ selectedValue);
        }
    }
});
    
       pay = findViewById(R.id.pay); 
     check_out = findViewById(R.id.check_out); 
     cancel_transfer = findViewById(R.id.cancel_transfer);
    pay.setOnClickListener(new View.OnClickListener(){
    @Override
     public void onClick(View v){
      AddNumericKeypad();  
     }
    });
        
     cancel_transfer.setOnClickListener(new View.OnClickListener(){
    @Override
     public void onClick(View v){
    check_out.setVisibility(View.GONE);   
     }
    });   
        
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
    
   private String TransactionPin;
    private numeric_keypad numeric_keyPad;
   public void AddNumericKeypad(){
    try{
        numeric_keyPad = new numeric_keypad(this);
        numeric_keyPad.setOnAllEditTextsFilledListener(new numeric_keypad.OnAllEditTextsFilledListener() {
    @Override
    public void onAllEditTextsFilled(String[] values) {
        StringBuilder allValues = new StringBuilder();
        for (String value : values) {
            allValues.append(value.replace("|", ""));
        }
        if(allValues.length() == 4){
            TransactionPin = allValues.toString();
            CompletedPayment();
        }
    }
});
       Key_pad_error_message = numeric_keyPad.numericKeypadView.findViewById(R.id.Key_pad_error_message);
        LinearLayout keypad_linearLayout = findViewById(R.id.keypad_linearLayout);
        keypad_linearLayout.setVisibility(View.VISIBLE);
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
                keypad_linearLayout.setVisibility(View.GONE);
            }
        });
        
    ImageView biometric_pad = numeric_keyPad.numericKeypadView.findViewById(R.id.biometric_pad);
    BiometricAuthenticator biometricAuthenticator = new BiometricAuthenticator(airtime_purchase.this);
  
     biometric_pad.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
     biometricAuthenticator.setAuthenticationResultListener(new BiometricAuthenticator.AuthenticationResultListener() {
    @Override
    public void onAuthenticationSucceeded() {
        // Authentication succeeded
     CustomToast.show(airtime_purchase.this, "successful");
    }

    @Override
    public void onAuthenticationFailed() {
        // Authentication failed
          CustomToast.show(airtime_purchase.this, "Failed");
    }

    @Override
    public void onAuthenticationError(int errorCode, CharSequence errString) {
        // Handle error
          CustomToast.show(airtime_purchase.this, "Error occured");
    }
});
biometricAuthenticator.authenticate();
      }
      
     });  
        
        
        }catch(Exception e){}

} 
    
    
  private TextView Key_pad_error_message;
  public void CompletedPayment(){
    //  CustomToast.show(this, "Called " + selectedValue+TransactionPin +Tel +provider);
    LoaderFrameLayout.setVisibility(View.VISIBLE);
    fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/api.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("pin", TransactionPin);    
    requestSender.addParam("Amount", selectedValue);
    requestSender.addParam("tel", Tel);  
    requestSender.addParam("type", "airtime_purchase");  
    requestSender.addParam("provider", provider);   
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
     LoaderFrameLayout.setVisibility(View.GONE);
        try {
          JSONObject jsonObjects = new JSONObject(response);
             
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
              Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
              if (vibrator.hasVibrator()) {
              vibrator.vibrate(new long[]{0, 100, 100, 100}, -1);
                  } 
                Intent intent = new Intent (airtime_purchase.this, transaction_status.class);
                intent.putExtra("Transaction_id", jsonObjects.getString("transaction_id"));
                startActivity(intent);
                finish();

            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(airtime_purchase.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
        Key_pad_error_message.setVisibility(View.VISIBLE);
        Key_pad_error_message.setText("Error: " + jsonObjects.getString("status_message") );
        clearInput();       
         }

        } catch (Exception e) {
       Key_pad_error_message.setVisibility(View.VISIBLE);
       Key_pad_error_message.setText("Error:" + response + e.getMessage());  
       clearInput();
        }
    }

    @Override
    public void onFailure(String error) {
      Key_pad_error_message.setVisibility(View.VISIBLE);
       Key_pad_error_message.setText(error);      
        LoaderFrameLayout.setVisibility(View.GONE);
        clearInput();
    }
});  

}
    
  private void clearInput(){
  numeric_keyPad.clearAllInput();
  } 
    
 private void hideSoftKeyboard(){  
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
    
    private void verifyDetails(){
        if(selectedValue == null){
       error_message.setText("Amount is empty");
       error_message.setVisibility(View.VISIBLE);     
        return;     
        } 
        
    fetch_user_data FetchUserData = new fetch_user_data(airtime_purchase.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/verify_airtime_data.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("amount", selectedValue);
    requestSender.addParam("tel", Tel);  
    requestSender.addParam("type", "airtime");  
    requestSender.addParam("provider", provider);        
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
   LoaderFrameLayout.setVisibility(View.GONE); 
        try {
          JSONObject jsonObjects = new JSONObject(response);
             
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
           check_out.setVisibility(View.VISIBLE);
           String type = jsonObjects.getString("type");//.toUpperCase();
           String provider = jsonObjects.getString("provider").toUpperCase();
           String amount = jsonObjects.getString("amount");
            int amountValue = Integer.parseInt(amount);
           DecimalFormat formatter = new DecimalFormat("#,###");
           String formattedAmount = "₦" + formatter.format(amountValue)+ ".00";     
           String tel = jsonObjects.getString("tel");      
           String plan = provider + " " + formattedAmount; 
                
           TextView amountView = findViewById(R.id.AmountText);
           TextView typeView = findViewById(R.id.type); 
           TextView planView = findViewById(R.id.plan); 
           TextView providerView = findViewById(R.id.provider);
           TextView telView = findViewById(R.id.tel);        
           ImageView providerImage = findViewById(R.id.provider_image);       
                
            amountView.setText(formattedAmount);
            telView.setText(tel);
            planView.setText(plan);
            providerView.setText(provider);    
            typeView.setText(type);
                
            String Providers = provider.toLowerCase();   
        switch(Providers) {
    case "mtn":
        Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.mtn_logo);
        Bitmap circularBitmap = getRoundedShape(savedBitmap);
        providerImage.setImageBitmap(circularBitmap);
        break;
    case "mtn ng":
        Bitmap savedBitmap2 = BitmapFactory.decodeResource(getResources(), R.drawable.mtn_logo);
        Bitmap circularBitmap2 = getRoundedShape(savedBitmap2);
        providerImage.setImageBitmap(circularBitmap2);
        break;
    case "glo":
        Bitmap savedBitmap3 = BitmapFactory.decodeResource(getResources(), R.drawable.glo_logo);
        Bitmap circularBitmap3 = getRoundedShape(savedBitmap3);
        providerImage.setImageBitmap(circularBitmap3);
        break;
    case "glo ng":
        Bitmap savedBitmap4 = BitmapFactory.decodeResource(getResources(), R.drawable.glo_logo);
        Bitmap circularBitmap4 = getRoundedShape(savedBitmap4);
        providerImage.setImageBitmap(circularBitmap4);
        break;
    case "airtel":
        Bitmap savedBitmap5 = BitmapFactory.decodeResource(getResources(), R.drawable.airtel_logo);
        Bitmap circularBitmap5 = getRoundedShape(savedBitmap5);
        providerImage.setImageBitmap(circularBitmap5);
        break;
    case "9mobile":
        Bitmap savedBitmap6 = BitmapFactory.decodeResource(getResources(), R.drawable.mobile_logo);
        Bitmap circularBitmap6 = getRoundedShape(savedBitmap6);
        providerImage.setImageBitmap(circularBitmap6);
        break;
}
                 
                
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(airtime_purchase.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
      error_message.setVisibility(View.VISIBLE);
      error_message.setText("Error:  " + jsonObjects.getString("status_message"));   
    }

        } catch (Exception e) {
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error:" + response + e.getMessage());      
       
        }
    }

    @Override
    public void onFailure(String error) {
     error_message.setVisibility(View.VISIBLE);
     LoaderFrameLayout.setVisibility(View.GONE);     
       error_message.setText(error );      
 }
});  

}
    
    
    
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            Uri contactUri = data.getData();
            Cursor cursor = getContentResolver().query(contactUri, new String[]{ContactsContract.CommonDataKinds.Phone.NUMBER}, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                String phoneNumber = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)).replace(" ","").replace("+234","0");
                phoneNumberText.setText(phoneNumber);
                cursor.close();
                Tel = phoneNumberText.getText().toString();
             if(Tel.length() == 11){
             VerifyPhoneNumber();
             }    
                
                
            }
        }
    }
    
    private void changeTheme(){
       if(ThemeStatus){
   close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
   pickContact.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);        
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);
     pickContact.setColorFilter(getResources().getColor(R.color.navy_blue),PorterDuff.Mode.SRC_IN);        
     
        }
        
    }   
    
   private void  VerifyPhoneNumber(){
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/verify_phone_number.php", "POST");
    requestSender.addParam("tel",Tel);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
       error_message.setVisibility(View.GONE);
        error_message.setText("");   
      try{
        JSONObject jsonObject = new JSONObject(response);
          if(jsonObject.getString("status_code").equals("200")){
          String provider = jsonObject.getString("provider");
           switch(provider){
           case "mtn":
           spinner.setSelection(0);    
            break;   
            case "airtel":
            spinner.setSelection(1);     
            break;
            case "glo":
            spinner.setSelection(2);      
            case "9mobile":
            spinner.setSelection(3);    
            break;
               
           }  
              
          }else{
        error_message.setVisibility(View.VISIBLE);
        error_message.setText("Failed : " + jsonObject.getString("status_message"));
          }    
          
      }catch(Exception e){
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error: " + e.getMessage() + response);   
       
      } 
         
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
      
    }
});  

}
    
    private void  PhoneBookHistory(){
      
    fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
       
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/fetch_phone_number_from_transactions.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("");   
      try{
        JSONObject jsonObject = new JSONObject(response);
          if(jsonObject.getString("status_code").equals("200")){
           listView.setVisibility(View.VISIBLE);   
            JSONArray jsonArray = jsonObject.getJSONArray("data");
          List<String> TelList = new ArrayList<>();    
              for(int i = 0; i < jsonArray.length(); i++){
             JSONObject jsonObjects = jsonArray.getJSONObject(i);       
               String phone = jsonObjects.getString("Receiver_account_no");
                  if(phone.length() == 10){
                phone = "0" + phone;       
                  }
                TelList.add(phone);
              }   
              if(phoneNumberText.getText().toString().length() == 11){
              listView.setVisibility(View.GONE);    
              }   
          ArrayAdapter<String> adapter = new ArrayAdapter<>(airtime_purchase.this, android.R.layout.simple_list_item_1, TelList);
          listView.setAdapter(adapter);
                    
    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String selectedText = (String) parent.getItemAtPosition(position);
        phoneNumberText.setText(selectedText);
       listView.setVisibility(View.GONE);
        Tel = selectedText;
    }
    });
        listView.bringToFront();  
        listView.invalidate();             
          }else{
        error_message.setVisibility(View.VISIBLE);
        error_message.setText("Failed : " + jsonObject.getString("status_message"));
        listView.setVisibility(View.GONE);       
          }    
          
      }catch(Exception e){
       error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error: " + e.getMessage() + response);   
       listView.setVisibility(View.GONE);
      } 
         
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
      
    }
});  

}
    
    private void filterList(String query) {
    ArrayAdapter<String> adapter = (ArrayAdapter<String>) listView.getAdapter();
    adapter.getFilter().filter(query);
    if (adapter.getCount() == 0) {
        listView.setVisibility(View.GONE);
    } else {
      listView.setVisibility(View.VISIBLE);  
     }
}
    private ArrayAdapter<String> createAdapter(String[] items) {
    return new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, items) {
        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = super.getView(position, convertView, parent);
            view.setBackgroundResource(R.drawable.border_spinner);
            return view;
        }
    };
        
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