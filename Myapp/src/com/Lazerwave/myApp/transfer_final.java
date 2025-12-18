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
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.text.DecimalFormat;
import android.text.InputType;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.ScrollView;
import android.os.Handler;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.AdapterView;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.ListView;
import android.content.Context;
import java.lang.reflect.Field;
import android.widget.RadioButton;
import android.widget.RadioGroup;


import org.json.JSONObject;
import android.animation.ObjectAnimator;

import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import android.graphics.Paint;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;

import android.os.Vibrator;

public class transfer_final extends Activity {

    private TextView error_message;
    private LinearLayout parentLayout, check_out ;
    private boolean status = false;
    private ImageView  mainImage;
    private TextView BankName,Acct_name;
    private TextView RemarkText,AmountText,AcctName,AcctNo;
    private FrameLayout LoaderFrameLayout;
    private View loader_view;
    private String Acct_no,MyAmount, MyRemark,NewAcctNumber;
    private Button verify_info,pay ;
    private boolean ThemeStatus;
    private ImageView   close_page ;
    private TextView remarkTextField;
    private String spinner_remark;
    private EditText Remark;
    private ListView listView ;
    private RadioGroup radioGroup, radioGroup2;
    private String selectedValue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transfer_final);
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
      public void onClick(View v){
          finish();
          
      }       
      });
        
        ImageView cancel_transfer = findViewById(R.id.cancel_transfer);
         cancel_transfer.setColorFilter(Color.RED);
                  
        cancel_transfer.setOnClickListener(new View.OnClickListener(){
         @Override
            public void onClick(View v){
          finish();
            }
        });
        
         check_out   = findViewById(R.id.check_out);
          verify_info = findViewById(R.id.verify_info);
         EditText  amount_input = findViewById(R.id.amount_input);  
         Remark = findViewById(R.id.remark);

       verify_info.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick(View v)    {
            
         String amount  = amount_input.getText().toString();
         if(!amount.isEmpty() && Long.parseLong(amount.replaceAll("[^0-9]", "")) >= 50 ){
         MyRemark = Remark.getText().toString();
         MyAmount =  amount;    
         HideSoftKeyboard();
             SubmitForm();
              
         // check_out.setVisibility(View.VISIBLE);
                       }else{
            CustomToast.show(transfer_final.this, "Please amount must be at least ₦50");
        }
            
        }        
        });
        
        
        amount_input.setInputType(InputType.TYPE_CLASS_NUMBER);
        
       amount_input.addTextChangedListener(new TextWatcher(){
        @Override
          public void beforeTextChanged(CharSequence s,int start,int count,int after ){}
         @Override 
         public void  onTextChanged(CharSequence s, int start,int before,int count){}
          @Override
          public void afterTextChanged(Editable s){
           amount_input.removeTextChangedListener(this); 
              try {
              String originalString = s.toString().replaceAll("₦", "").replaceAll(",", "");
             long checkerNumber = Long.parseLong(originalString);     
                  if(checkerNumber <= 49){
                  amount_input.setBackgroundResource(R.drawable.edit_text_danger); 
                  CustomToast.show(transfer_final.this, "Amount cannot be less than ₦50");    
                  }else{
                 verify_info.setEnabled(true);    
                   amount_input.setBackgroundResource(R.drawable.edit_text);   
                  }    
             long value = Long.parseLong(originalString);
             DecimalFormat formatter = new DecimalFormat("#,###");
             String formattedString = "₦" + formatter.format(value);
             amount_input.setText(formattedString);
             amount_input.setSelection(formattedString.length());
if (value < 10) { 
    CustomToast.show(transfer_final.this, "Single digits"); 
} else if (value < 100) { 
    CustomToast.show(transfer_final.this, "Tens"); 
} else if (value < 1000) { 
    CustomToast.show(transfer_final.this, "Hundreds"); 
} else if (value < 10000) { 
    CustomToast.show(transfer_final.this, "Thousands"); 
} else if (value < 100000) { 
    CustomToast.show(transfer_final.this, "Tens of thousands"); 
} else if (value < 1000000) { 
    CustomToast.show(transfer_final.this, "Hundreds of thousands"); 
} else if(value < 10000000L) { 
    CustomToast.show(transfer_final.this, "Millions"); 
} else if(value < 100000000L) { 
    CustomToast.show(transfer_final.this, "Tens of millions"); 
} else if(value < 1000000000L){ 
    CustomToast.show(transfer_final.this, "Hundreds of millions"); 
} else if(value < 10000000000L){ 
    CustomToast.show(transfer_final.this, "Billions"); 
} else if(value < 100000000000L){ 
    CustomToast.show(transfer_final.this, "Tens of billions"); 
} else if(value < 1000000000000L){ 
    CustomToast.show(transfer_final.this, "Hundreds of billions"); 
} else if(value < 10000000000000L){ 
    CustomToast.show(transfer_final.this, "Trillions"); 
} else{ 
    CustomToast.show(transfer_final.this, "Maximum limit exceeded"); 
}            
             } catch (Exception e) {}
              amount_input.addTextChangedListener(this);
          }
          
      });
        
           mainImage = findViewById(R.id.mainImage);
           BankName = findViewById(R.id.BankName);
           Acct_name = findViewById(R.id.Acct_name);
           error_message = findViewById(R.id.error_message);  
           parentLayout = findViewById(R.id.parentLayout); 
           parentLayout.setVisibility(View.VISIBLE);  
           LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
           loader_view = findViewById(R.id.loader_view);
           //LoaderFrameLayout.setVisibility(View.VISIBLE);
           ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
           animation.setDuration(1100);
           animation.setRepeatCount(ObjectAnimator.INFINITE);    
           animation.start();
        
          RemarkText = findViewById(R.id.RemarkText);
           AmountText = findViewById(R.id.AmountText);
           AcctName =  findViewById(R.id.AcctName);
           AcctNo =  findViewById(R.id.AcctNo);
          verify_info.setEnabled(false);
           remarkTextField = findViewById(R.id.remarkTextField);
        
        
        listView = findViewById(R.id.listView);
       String[] RemarkArray = getResources().getStringArray(R.array.Remark);
       ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, RemarkArray);
       listView.setAdapter(adapter);

      listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String remark_selectedText = (String) parent.getItemAtPosition(position);
        Remark.setText(remark_selectedText);
       listView.setVisibility(View.GONE);   

    }
}); 
        Remark.addTextChangedListener(new TextWatcher(){
     @Override
    public void beforeTextChanged(CharSequence s,int start,int count,int after ){}
     @Override 
     public void onTextChanged(CharSequence s, int start,int before,int count){}
            
   @Override
   public void afterTextChanged(Editable s){
    listView.setVisibility(View.VISIBLE);   
    filterList(s.toString());
   }       
       
   });
           
    
    Remark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        if (hasFocus) {
            listView.setVisibility(View.VISIBLE);
        } else {
            listView.setVisibility(View.GONE);
        }
    }
});   
   LinearLayout AllLayoutLinearLayout = findViewById(R.id.AllLayoutLinearLayout);     
     AllLayoutLinearLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
    @Override
    public void onGlobalLayout() {
        Rect r = new Rect();
        AllLayoutLinearLayout.getWindowVisibleDisplayFrame(r);
        int screenHeight = parentLayout.getRootView().getHeight();
        int keypadHeight = screenHeight - r.bottom;
        if (keypadHeight > screenHeight * 0.15) {
            // Keyboard is visible
        } else {
            // Keyboard is hidden
            if (!Remark.hasFocus()) {
                listView.setVisibility(View.GONE);
            }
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
            amount_input.setText(selectedValue);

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
            amount_input.setText(selectedValue);
          //  CustomToast.show(airtime_purchase.this," "+ selectedValue);
        }
    }
});
        
    pay = findViewById(R.id.pay); 
    pay.setOnClickListener(new View.OnClickListener(){
    @Override
     public void onClick(View v){
      AddNumericKeypad();  
     }
    });  
     
        checkIntent();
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
    BiometricAuthenticator biometricAuthenticator = new BiometricAuthenticator(transfer_final.this);
  
     biometric_pad.setOnClickListener(new View.OnClickListener(){
      @Override
      public void onClick(View v){
     biometricAuthenticator.setAuthenticationResultListener(new BiometricAuthenticator.AuthenticationResultListener() {
    @Override
    public void onAuthenticationSucceeded() {
        // Authentication succeeded
     CustomToast.show(transfer_final.this, "successful");
    }

    @Override
    public void onAuthenticationFailed() {
        // Authentication failed
          CustomToast.show(transfer_final.this, "Failed");
    }

    @Override
    public void onAuthenticationError(int errorCode, CharSequence errString) {
        // Handle error
          CustomToast.show(transfer_final.this, "Error occured");
    }
});
biometricAuthenticator.authenticate();
      }
      
     });  
        
        
        }catch(Exception e){}

} 
    
  private TextView Key_pad_error_message;  
  public void CompletedPayment(){
    LoaderFrameLayout.setVisibility(View.VISIBLE);
    fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/api.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("type", "Transfer");
    requestSender.addParam("pin", TransactionPin);    
    requestSender.addParam("Account_number", Acct_no);
    requestSender.addParam("Amount", MyAmount);
    requestSender.addParam("Remark", MyRemark); 
    requestSender.addParam("bank_code", bankCode);  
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
                Intent intent = new Intent (transfer_final.this, transaction_status.class);
                intent.putExtra("Transaction_id", jsonObjects.getString("transaction_id"));
                startActivity(intent);
                finish();

            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(transfer_final.this, MainActivity.class);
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
    
    
    private void changeTheme(){
       if(ThemeStatus){
   close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);

        }
        
    }
     private String bankCode,FullName,Bank_name;
     private int bankLogo;
    private void checkIntent(){
        if(getIntent().hasExtra("Account_number") && getIntent().hasExtra("bank_code") && getIntent().hasExtra("bank") && getIntent().hasExtra("full_name")){
         status = true;
        try{   
         Acct_no = getIntent().getStringExtra("Account_number");
         bankCode = getIntent().getStringExtra("bank_code");  
         bankLogo = getIntent().getIntExtra("bank_logo",-1);
         FullName = getIntent().getStringExtra("full_name");
         Bank_name = getIntent().getStringExtra("bank");  
         TextView  BankNameTextView = findViewById(R.id.BankName); 
         BankNameTextView.setText(Bank_name);    
         Acct_name.setText(FullName +" \n" + Acct_no);
         BankImageSelector();  
         verify_info.setEnabled(true); 
         CustomToast.show(this, bankCode);            
         parentLayout.setVisibility(View.VISIBLE);            
        }catch(Exception e){
            CustomToast.show(this,"Error occured");
        }
            
        }else{
            status = false;
             finish();
            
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
            mainImage.setImageBitmap(circularBitmapX);
            bank_logo.setImageBitmap(circularBitmapX);
        } else {
              Bitmap savedBitmapX = BitmapFactory.decodeResource(getResources(), R.drawable.bank_logo);
savedBitmapX = changeBitmapColor(savedBitmapX, getResources().getColor(R.color.navy_blue));
Bitmap circularBitmapX = getRoundedShape(savedBitmapX);
mainImage.setImageBitmap(circularBitmapX);
bank_logo.setImageBitmap(circularBitmapX);
        }
    } else {
  Bitmap savedBitmapX = BitmapFactory.decodeResource(getResources(), R.drawable.bank_logo);
savedBitmapX = changeBitmapColor(savedBitmapX, getResources().getColor(R.color.navy_blue));
Bitmap circularBitmapX = getRoundedShape(savedBitmapX);
mainImage.setImageBitmap(circularBitmapX);
bank_logo.setImageBitmap(circularBitmapX);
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
   
  private ImageView bank_logo ;
   private void SubmitForm(){
    LoaderFrameLayout.setVisibility(View.VISIBLE);
     fetch_user_data FetchUserData = new fetch_user_data(transfer_final.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
 
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/check_out_info.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("Account_number", Acct_no);
    requestSender.addParam("Amount", MyAmount);
    requestSender.addParam("Remark", MyRemark); 
    requestSender.addParam("bank_code", bankCode);       
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
     LoaderFrameLayout.setVisibility(View.GONE); 
        try {
          JSONObject jsonObjects = new JSONObject(response);
             
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
              String Account_name = jsonObjects.getString("Full_name");
               String Account_number = jsonObjects.getString("Account_number");
               String Acct_amount = jsonObjects.getString("Amount");
               String NewRemark = jsonObjects.getString("Remark");

             long value = Long.parseLong(Acct_amount);
             DecimalFormat formatter = new DecimalFormat("#,###");
             String formattedString = "₦" + formatter.format(value) + ".00";
                 
                 
              TextView  BankName = findViewById(R.id.bank_name);    
                BankName.setText(Bank_name);  
              check_out.setVisibility(View.VISIBLE);
                if(NewRemark == null || NewRemark.equals("")){
                    RemarkText.setText("");
                    remarkTextField.setText("");
                    RemarkText.setVisibility(View.GONE);
                }else{
              RemarkText.setText(NewRemark);
              RemarkText.setVisibility(View.VISIBLE);  
              remarkTextField.setVisibility(View.VISIBLE);
                }
         bank_logo = findViewById(R.id.bank_logo);
       /* try{
        Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), bankLogo);
        Bitmap circularBitmap = getRoundedShape(savedBitmap);
        bank_logo.setImageBitmap(circularBitmap);
        }catch(Exception e){            
        Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher);
        Bitmap circularBitmap = getRoundedShape(savedBitmap);
        bank_logo.setImageBitmap(circularBitmap);
        } */           
              AmountText.setText(formattedString);
              AcctName.setText(Account_name);
              AcctNo.setText(Account_number);
              BankImageSelector();
                
            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(transfer_final.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
         error_message.setVisibility(View.VISIBLE);
         error_message.setText("Error: " + jsonObjects.getString("status_message"));  
         parentLayout.setVisibility(View.GONE);        
          }

        } catch (Exception e) {
         error_message.setVisibility(View.VISIBLE);
         error_message.setText("Error:Unknown error occured" + response + e.getMessage());      
         parentLayout.setVisibility(View.GONE);
        }
    }

    @Override
    public void onFailure(String error) {
        error_message.setVisibility(View.VISIBLE);
        error_message.setText(error);      
        LoaderFrameLayout.setVisibility(View.GONE);  
        parentLayout.setVisibility(View.GONE);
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
        changeTheme();
    }
    SessionVerifier verifier = new SessionVerifier(transfer_final.this);
if (verifier.verifySession()) {
    //DO NOTHING
}else{
    Intent intent = new Intent(transfer_final.this, MainActivity.class);
    startActivity(intent);
}
       session_checker checker = new session_checker(transfer_final.this);
        checker.checkSession();
       HideSoftKeyboard();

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
       
    
}