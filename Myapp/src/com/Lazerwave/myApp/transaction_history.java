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
import android.graphics.Color;
import android.widget.ImageView;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.view.Gravity;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import java.text.DecimalFormat;

import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.AdapterView;
import org.json.JSONObject;
import org.json.JSONArray;
import android.os.Handler;

import android.view.MotionEvent;
import android.animation.ObjectAnimator;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ScrollView;

import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;


public class transaction_history extends Activity implements SwipeDetector.SwipeListener{

    private Button transaction_btn;
    private TextView textView;
    private String Duration_text,Type_text,Status_text;
    private FrameLayout LoaderFrameLayout;
    private View loader_view;
    private TextView error_message;
    private LinearLayout ParentLayout;
    private boolean ThemeStatus;
    private ImageView   close_page ;
    private SwipeDetector swipeDetector;
    private ImageView loader_Image; 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transaction_history_activity);
         ThemeStatus = ThemeManager.CurrentStatus;
        //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

       Window window = getWindow();
       window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
       window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
      swipeDetector = new SwipeDetector(this, this);
 
           
           close_page = findViewById(R.id.close_page);
      close_page.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          finish();
          
      }       
      });
    
        
         Spinner spinnerDuration = findViewById(R.id.spinner_duration);
         Spinner spinnerType = findViewById(R.id.spinner_type);
         Spinner spinnerStatus = findViewById(R.id.spinner_status);

         String[] durationArray = getResources().getStringArray(R.array.Duration);
         String[] typeArray = getResources().getStringArray(R.array.Transaction_type);
         String[] statusArray = getResources().getStringArray(R.array.Transaction_status);

         ArrayAdapter<CharSequence> adapterDuration = createAdapter(durationArray);
         ArrayAdapter<CharSequence> adapterType = createAdapter(typeArray);
         ArrayAdapter<CharSequence> adapterStatus = createAdapter(statusArray);

         spinnerDuration.setAdapter(adapterDuration);
         spinnerType.setAdapter(adapterType);
         spinnerStatus.setAdapter(adapterStatus);
      
        LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
        LoaderFrameLayout.setVisibility(View.VISIBLE);
        
      loader_view = findViewById(R.id.loader_view);
      loader_view.setVisibility(View.VISIBLE);
      ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
      animation.setDuration(1100);
      animation.setRepeatCount(ObjectAnimator.INFINITE);    
      animation.start();   
      
    AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Duration_text =  spinnerDuration.getSelectedItem().toString();
        Type_text = spinnerType.getSelectedItem().toString();
        Status_text = spinnerStatus.getSelectedItem().toString();
       // CustomToast.show(transaction_history.this, Duration_text + Type_text + Status_text);
        LoaderFrameLayout.setVisibility(View.VISIBLE);
        SendRequest();
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // NOTHIG WAS SELECTED//
    }
};

     spinnerDuration.setOnItemSelectedListener(listener);
     spinnerType.setOnItemSelectedListener(listener);
     spinnerStatus.setOnItemSelectedListener(listener);
        
      error_message = findViewById(R.id.error_message);
          loader_Image = findViewById(R.id.loader_Image); 
   // loader_Image.setColorFilter(getResources().getColor(R.color.navy_blue),PorterDuff.Mode.SRC_IN);      
        LoaderLayoutMain = findViewById(R.id.LoaderLayoutMain);         
                
    }//END OF UNCREATE//
    
    
    
     private ArrayAdapter<CharSequence> createAdapter(String[] items) {
    ArrayAdapter<CharSequence> adapter = new ArrayAdapter<CharSequence>(this, android.R.layout.simple_spinner_item, items) {
        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = super.getView(position, convertView, parent);
           // ((TextView) view).setTextColor(Color.BLACK);
           // view.setBackgroundResource(R.drawable.border_spinner);
            view.setBackground(null); 
            return view;
        }

        @Override
        public View getDropDownView(int position, View convertView, ViewGroup parent) {
            View view = super.getDropDownView(position, convertView, parent);
          //  ((TextView) view).setTextColor(Color.BLACK);
          // view.setBackgroundColor(getResources().getColor(R.color.white_stain));
            return view;
        }
    };
    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    return adapter;
}
        private LinearLayout LoaderLayoutMain;
     @Override
      public void onSwipeDown(){
     LoaderLayoutMain.setVisibility(View.VISIBLE);
      LoaderLayoutMain.setZ(10f);          
      LoaderLayoutMain.animate()
     .translationY(150)
     .setDuration(500)
     .start();
     Animation animation = AnimationUtils.loadAnimation(this, R.anim.rotate_infinite);
     loader_Image.startAnimation(animation);          
     CustomToast.show(this,"Refreshing Chief");
     SendRequest();    
   
}
  private void RemoveAnimation(){
     LoaderLayoutMain.setTranslationY(0);
     LoaderLayoutMain.setVisibility(View.GONE); 
  }
    
    
      @Override
      public void onSwipeUp(){
    // Handle swipe up gesture
    //CustomToast.show(this,"You swipe up Chief");
}

      @Override
      public void onSwipeLeft(){
    // Handle swipe left gesture
   // CustomToast.show(this,"You swipe left Chief");
}

      @Override
     public void onSwipeRight(){
    // Handle swipe right gesture
    //CustomToast.show(this,"You swipe right Chief");
}
 
   private void SendRequest(){
      fetch_user_data FetchUserData = new fetch_user_data(transaction_history.this);
      FetchUserData.UserData();
      String SessionID = FetchUserData.SessionID;  
      String  UserID = FetchUserData.UserID;
      
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/transaction_history.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("Type",Type_text);
    requestSender.addParam("Duration",Duration_text);
    requestSender.addParam("Status",Status_text);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
        @Override
        public void onSuccess(String response) {
          LoaderFrameLayout.setVisibility(View.GONE);
            RemoveAnimation();
         try{   
        final JSONObject jsonObject = new JSONObject(response);
       ParentLayout = findViewById(R.id.ParentLayout);
             if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("200")){
        // CustomToast.show(transaction_history.this, "result " + jsonObject);
         try {
             error_message.setVisibility(View.GONE);
           ParentLayout = findViewById(R.id.ParentLayout);
           ParentLayout.removeAllViews();
            JSONArray jsonArray = jsonObject.getJSONArray("data");
             //CustomToast.show(transaction_history.this,"Result " + jsonArray);
             for (int i = 0; i < jsonArray.length(); i++) {
            String jsonObj = jsonArray.getString(i);
            JSONObject jsonObjects = new JSONObject(jsonObj);     

          String statusRemark = jsonObjects.optString("Status_remark");
          String remark = jsonObjects.optString("Remark");
          String type = jsonObjects.optString("Type");
          String amount = jsonObjects.optString("Amount");
          String dateId = jsonObjects.optString("Date_id");
          String transactionId = jsonObjects.optString("Transaction_id");
          String id = jsonObjects.optString("id");
          String fullName = jsonObjects.optString("Full_name");
          String typeName = jsonObjects.optString("Type_name");
          String senderAccountNo = jsonObjects.optString("Sender_account_no");       
          String receiver_acct_no =  jsonObjects.optString("Receiver_account_no");
                 
          LinearLayout BodyLayout = new  LinearLayout(transaction_history.this);
          LinearLayout UpperLayout = new LinearLayout(transaction_history.this);
          LinearLayout MiddleLayout = new LinearLayout(transaction_history.this);
          LinearLayout BottomLayout = new LinearLayout(transaction_history.this);
          TextView upperTextView1 = new TextView(transaction_history.this);   
          TextView upperTextView2 = new TextView(transaction_history.this);
          ImageView MainImage = new ImageView(transaction_history.this);
          TextView MiddleTextView1 = new TextView(transaction_history.this);
          TextView MiddleTextView2 = new TextView(transaction_history.this);
          TextView MiddleTextView3 = new TextView(transaction_history.this);
          TextView BottomTextView1 = new TextView(transaction_history.this);
          Button BottomButton = new Button(transaction_history.this);
               
           BodyLayout.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
         ));
          BodyLayout.setOrientation(LinearLayout.VERTICAL);    
          LinearLayout.LayoutParams AllLayout = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT  
              ); 
            LinearLayout.LayoutParams buttonPosition = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.WRAP_CONTENT,
              LinearLayout.LayoutParams.WRAP_CONTENT
              );
            //CHECK STATUS REMARK//
            switch(statusRemark){
             case "Successful":
             upperTextView1.setTextColor(getResources().getColor(R.color.rgb_green));
                break;
                case "Failed":
             upperTextView1.setTextColor(getResources().getColor(R.color.rgb_red));
                break;
             case "Pending":
            upperTextView1.setTextColor(getResources().getColor(R.color.orange));
                break;
            default:
            upperTextView1.setTextColor(getResources().getColor(R.color.rgb_green)); 
            }
          //SWITCH FOR REMARK//    
           switch(remark){
            case "- Debit":
             upperTextView2.setTextColor(getResources().getColor(R.color.rgb_red));
               break;
               case "+ Credit":
               upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));
               break;
               default:
               upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));
           } 
          buttonPosition.gravity = Gravity.RIGHT;
           LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
           LinearLayout.LayoutParams.WRAP_CONTENT,
           LinearLayout.LayoutParams.WRAP_CONTENT,
           1f
            );
          buttonPosition.setMargins(0,0,5,0);  
         layoutParams.setMargins(10,0,0,0);      
          upperTextView1.setGravity(Gravity.LEFT);
          upperTextView1.setLayoutParams(layoutParams);
            upperTextView2.setLayoutParams(buttonPosition);       
           upperTextView2.setGravity(Gravity.RIGHT);
         // upperTextView2.setLayoutParams(buttonPosition); 
          upperTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);    
          upperTextView2.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);              
          upperTextView2.setText(remark);
           upperTextView1.setText(statusRemark);    
          UpperLayout.addView(upperTextView1);
          UpperLayout.addView(upperTextView2);
          UpperLayout.setOrientation(LinearLayout.HORIZONTAL);
          BodyLayout.setLayoutParams(AllLayout);  
              
          LinearLayout.LayoutParams MiddleParam = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT  
              );
          BodyLayout.addView(UpperLayout);   
          MiddleLayout.setLayoutParams(MiddleParam);
          MiddleLayout.setOrientation(LinearLayout.VERTICAL);
          MiddleLayout.setGravity(Gravity.CENTER); 
          MiddleParam.gravity = Gravity.CENTER;    
          LinearLayout.LayoutParams ImageLayout = new LinearLayout.LayoutParams(
              200,200
              );  
           MainImage.setLayoutParams(ImageLayout);
           ImageLayout.gravity = Gravity.CENTER;
               
           int imagePath = 0;
           int colorFilter = 0;

if (type.equalsIgnoreCase("data purchase") || type.equalsIgnoreCase("airtime purchase")) {
    String provider = senderAccountNo.matches("\\d+") ? receiver_acct_no : senderAccountNo;
    switch (provider.toUpperCase()) {
        case "MTN":
            imagePath = R.drawable.mtn_logo;
            break;
        case "AIRTEL":
            imagePath = R.drawable.airtel_logo;
            break;
        case "GLO":
            imagePath = R.drawable.glo_logo;
            break;
        case "9MOBILE":
            imagePath = R.drawable.mobile_logo;
            break;
        default:
            // handle default case
            break;
    }
} else if (type.equalsIgnoreCase("transfer") || type.equalsIgnoreCase("money request") || type.equalsIgnoreCase("top up") || type.equalsIgnoreCase("payment link")) {
    imagePath = R.drawable.ic_launcher;
} else {
    if (type.equalsIgnoreCase("account statement")) {
        imagePath = R.drawable.receipt_long;
        colorFilter = Color.parseColor("#02133C");
    } else {
        imagePath = R.drawable.trophy;
        colorFilter = Color.parseColor("#FFA500");
    }
}
if (imagePath != 0) {
    Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), imagePath);
    Bitmap circularBitmap = getRoundedShape(savedBitmap);
    MainImage.setImageBitmap(circularBitmap);
    if (colorFilter != 0) {
        MainImage.setColorFilter(colorFilter, PorterDuff.Mode.SRC_IN);
    }
}     
              
          // MainImage.setImageResource(ImagePath);
          // MainImage.setGravity(Gravity.CENTER);  
           MiddleLayout.addView(MainImage);    
           MiddleTextView1.setText(jsonObjects.optString("Full_name"));
           MiddleTextView1.setGravity(Gravity.CENTER);
           MiddleTextView1.setPadding(5,5,5,5);  
           MiddleTextView1.setGravity(Gravity.CENTER);      
           MiddleTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);  
           MiddleTextView1.setTypeface(null,Typeface.BOLD); 
           MiddleTextView1.setTextColor(Color.BLACK);       
           MiddleLayout.addView(MiddleTextView1);  
            String Remark = remark;
            String AnnoTation = "";  
             switch(Remark){
                 case "- Debit":
               MiddleTextView2.setTextColor(getResources().getColor(R.color.rgb_red));
                 AnnoTation = "- ";
                 break;
                 case "+ Credit":
                 AnnoTation = "+ ";
              MiddleTextView2.setTextColor(getResources().getColor(R.color.rgb_green)); 
                AnnoTation ="+";
                 break;
                 default:
             MiddleTextView2.setTextColor(getResources().getColor(R.color.rgb_green));   
             }
             /*String Amount = AnnoTation + "₦" + String.format("%,d", amount) + ".00";*/
             /* double AmountValue = Double.parseDouble(amount);
             String Amount = AnnoTation + "₦" + String.format("%,.2f", AmountValue);
              */
                 long value = Long.parseLong(amount);
             DecimalFormat formatter = new DecimalFormat("#,###");
             String formattedString =AnnoTation + "₦" + formatter.format(value) + ".00";
                  
             MiddleTextView2.setText(formattedString);   
             MiddleTextView2.setPadding(5,5,5,5); 
             MiddleTextView2.setGravity(Gravity.CENTER);   
             MiddleTextView2.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); 
             MiddleTextView2.setTypeface(null,Typeface.BOLD);    
             MiddleLayout.addView(MiddleTextView2); 
             MiddleTextView3.setGravity(Gravity.CENTER);    
             MiddleTextView3.setText(typeName);
             MiddleTextView3.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);       
             MiddleLayout.addView(MiddleTextView3);  
             BodyLayout.addView(MiddleLayout);  
                  
             
             layoutParams.setMargins(5,5,0,0); 
             BottomTextView1.setLayoutParams(layoutParams);  
             BottomTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
             BottomTextView1.setText(dateId);
                  
             LinearLayout.LayoutParams ButtonParam  = new LinearLayout.LayoutParams(
                  LinearLayout.LayoutParams.WRAP_CONTENT,
                  LinearLayout.LayoutParams.WRAP_CONTENT
                  ) ; 
             BottomButton.setPadding(10,10,10,10);
             ButtonParam.setMargins(0,5,0,0);  
             BottomButton.setBackgroundColor(getResources().getColor(R.color.navy_blue)); 
             BottomButton.setTextColor(getResources().getColor(R.color.white_stain)); 
             BottomButton.setTextSize(TypedValue.COMPLEX_UNIT_SP,12);     
             BottomButton.setGravity(Gravity.CENTER); 
             ButtonParam.gravity = Gravity.RIGHT;
             BottomButton.setLayoutParams(ButtonParam);
             int ID = Integer.parseInt(jsonObjects.optString("id"));
             BottomButton.setId(ID);
             BottomButton.setText("View");   
             String TransactionID = jsonObjects.optString("Transaction_id"); 
             BottomButton.setOnClickListener(new View.OnClickListener(){
                 @Override
                 public void onClick(View v){
              Intent intent = new Intent(transaction_history.this, view_transaction.class);
              intent.putExtra("ID",ID); 
              intent.putExtra("Transaction_id", transactionId);     
              startActivity(intent);  
                         
                     
                 }
             });       
               
              LinearLayout.LayoutParams ButtomParams = new LinearLayout.LayoutParams(
                  LinearLayout.LayoutParams.MATCH_PARENT,
                  LinearLayout.LayoutParams.WRAP_CONTENT
                  );    
             //ButtomParams.gravity = Gravity.RIGHT;    
             BottomLayout.setOrientation(LinearLayout.HORIZONTAL);   
             BottomLayout.setLayoutParams(ButtomParams);
             BottomLayout.setPadding(10,10,10,10);
             BottomLayout.addView(BottomTextView1); 
             BottomLayout.addView(BottomButton);
             BodyLayout.addView(BottomLayout);               
             ParentLayout.addView(BodyLayout);  
             View BottomView = new View(transaction_history.this);
             LinearLayout.LayoutParams ViewParams = new LinearLayout.LayoutParams(
               LinearLayout.LayoutParams.MATCH_PARENT,
               10
               );
              BottomView.setBackgroundColor(getResources().getColor(R.color.lighter_grey));
              ViewParams.setMargins(0,2,0,0);
              BottomView.setLayoutParams(ViewParams);  
              ParentLayout.addView(BottomView);
              ParentLayout.setVisibility(View.VISIBLE);
              }//END OF FOR LOOP//     
                   
             }catch(Exception e){
                 CustomToast.show(transaction_history.this, "Error occured adding Layout " + e.getMessage());
             }      
                    
                }else{
                    if(jsonObject.has("status_code") && jsonObject.getString("status_code").equals("100")){
                        SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(transaction_history.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
      // CustomToast.show(view_transaction.this, "Error:Unknown error occured" + jsonObjects.getString("status_message"));
       error_message.setVisibility(View.VISIBLE);
       error_message.setText(" " + jsonObject.getString("status_message"));   
              //  LoaderFrameLayout.setVisibility(View.GONE);   
        ParentLayout.setVisibility(View.GONE);                
            }
                }
         

        } catch (Exception e) {
          //  CustomToast.show(view_transaction.this, "Error: " + e.getMessage());
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error:Unknown error occured while completing request"  + e.getMessage());
       ParentLayout.setVisibility(View.GONE);      
        }
    
         }
    @Override
    public void onFailure(String error) {
        RemoveAnimation();
       // CustomToast.show(view_transaction.this, "Error sending request: Please check your Internet connection." + error);
       error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
        LoaderFrameLayout.setVisibility(View.GONE);  
    }
});  
             
             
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
    SessionVerifier verifier = new SessionVerifier(transaction_history.this);
     if (verifier.verifySession()) {
    //DO NOTHING
     }else{
    Intent intent = new Intent(transaction_history.this, MainActivity.class);
    startActivity(intent);
     }
       session_checker checker = new session_checker(transaction_history.this);
        checker.checkSession();
       SendRequest();
             swipeDetector = new SwipeDetector(this, this);
        ScrollView scrollView = findViewById(R.id.MasterLayout);
       scrollView.setOnTouchListener(new View.OnTouchListener() {
    @Override
    public boolean onTouch(View v, MotionEvent event) {
        return swipeDetector.gestureDetector.onTouchEvent(event);
    }
});
       
        
   }
    
  /* private boolean doubleBackToExitPressedOnce = false;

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
}*/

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