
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
import android.widget.PopupMenu;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.pdf.PdfDocument;
import android.os.Environment;
import android.widget.LinearLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import android.net.Uri;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.view.Gravity;
import android.graphics.Paint;
import android.os.StrictMode;
import android.content.ContentResolver;
import android.os.ParcelFileDescriptor;
import android.content.ContentValues;
import android.widget.FrameLayout;
import org.json.JSONObject;
import android.util.TypedValue;
import android.view.Gravity;
import android.graphics.Typeface;
import android.animation.ObjectAnimator;
import android.os.Handler;
import java.text.DecimalFormat;

import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;


public class view_transaction extends Activity {
    private int ID ;
    private String transaction_id;
    private LinearLayout parentLayout,more_action;
    private boolean Value = false;
    private Button share_btn;
    private FrameLayout frameLayout;
    private TextView error_message;
    private FrameLayout LoaderFrameLayout;
    private View loader_view;
    private boolean ThemeStatus;
    private ImageView   close_page ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_transaction_activity);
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
            
            
             share_btn = findViewById(R.id.share_btn);
             frameLayout = findViewById(R.id.share_option); 

        share_btn.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {
        if (frameLayout.getVisibility() == View.VISIBLE) {
            frameLayout.setVisibility(View.GONE);
        } else {
            frameLayout.setVisibility(View.VISIBLE);
        }
    }
});
     
     ImageView report_action= findViewById(R.id.report_action);
      report_action.setColorFilter(getResources().getColor(R.color.navy_blue)); 
        
   Button imageBtn = findViewById(R.id.image_id);       
            
    Bitmap bitMap = BitmapFactory.decodeResource(getResources(), R.drawable.image_logo);
    Bitmap scaledBitmaps = Bitmap.createScaledBitmap(bitMap, dpToPx(25), dpToPx(25), false); 
    Drawable drawables = new BitmapDrawable(getResources(), scaledBitmaps); 
    imageBtn.setCompoundDrawablesWithIntrinsicBounds(drawables, null, null, null);
        
   Drawable drawabless = imageBtn.getCompoundDrawables()[0];
    drawabless.setColorFilter(getResources().getColor(R.color.gold),PorterDuff.Mode.SRC_IN);
    imageBtn.setCompoundDrawables(drawabless,null,null,null);     
     imageBtn.setGravity(Gravity.CENTER);
     imageBtn.setCompoundDrawablePadding(dpToPx(5));     
        
        
   Button pdfBtn = findViewById(R.id.pdf_id);  
   Bitmap bitMapp = BitmapFactory.decodeResource(getResources(), R.drawable.pdf_logo);
   Bitmap scaledBitmapss = Bitmap.createScaledBitmap(bitMapp, dpToPx(25), dpToPx(25), false); 
   Drawable drawablesss = new BitmapDrawable(getResources(), scaledBitmapss); 
   pdfBtn.setCompoundDrawablesWithIntrinsicBounds(drawablesss, null, null, null);
        
   Drawable drawablessss = pdfBtn.getCompoundDrawables()[0];
    drawablessss.setColorFilter(getResources().getColor(R.color.gold),PorterDuff.Mode.SRC_IN);
    pdfBtn.setCompoundDrawables(drawablessss,null,null,null);     
      pdfBtn.setGravity(Gravity.CENTER);
     pdfBtn.setCompoundDrawablePadding(dpToPx(5));     
          
            
            
            
        LinearLayout Receipt = findViewById(R.id.parentLayout);
        
        imageBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Receipt.setDrawingCacheEnabled(true);
                Receipt.buildDrawingCache();
                Bitmap bitmap = Receipt.getDrawingCache();

                try{
                    String randomString = UUID.randomUUID().toString().substring(0,8);
                    String fileName = "Image_" + randomString + ".png";
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), fileName);

                    if (!file.getParentFile().exists()) {
                        file.getParentFile().mkdirs();
                    }

                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    Receipt.setDrawingCacheEnabled(false);

                    String imageUrl = MediaStore.Images.Media.insertImage(getContentResolver(), file.getAbsolutePath(), file.getName(), file.getName());
                    Uri uri = Uri.parse(imageUrl);
                    Intent share_Intent = new Intent(Intent.ACTION_SEND);
                    share_Intent.setType("image/*");
                    share_Intent.putExtra(Intent.EXTRA_STREAM, uri);
                    share_Intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(Intent.createChooser(share_Intent, "share image"));
                } catch (Exception e) {
                    Toast.makeText(view_transaction.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });
    
    //COVERT RECEIPT TO PDF AND SHARE IT//
    
Button pdf_id = findViewById(R.id.pdf_id);
pdf_id.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Receipt.setDrawingCacheEnabled(true);
        Receipt.buildDrawingCache();
        Bitmap bitmap = Receipt.getDrawingCache();
        
        // Create a PDF
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(bitmap.getWidth(), bitmap.getHeight(), 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);
        Canvas canvas = page.getCanvas();
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap, 0, 0, paint);
        pdfDocument.finishPage(page);
        
        // Save the PDF
        try {
            String randomString = UUID.randomUUID().toString().substring(0, 8);
            String fileName = "Receipt_" + randomString + ".pdf";
            ContentValues contentValues = new ContentValues();
            contentValues.put(MediaStore.Downloads.DISPLAY_NAME, fileName);
            contentValues.put(MediaStore.Downloads.MIME_TYPE, "application/pdf");
            contentValues.put(MediaStore.Downloads.IS_PENDING, 1);
            
            ContentResolver resolver = getContentResolver();
            Uri collection = MediaStore.Downloads.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY);
            Uri pdfUri = resolver.insert(collection, contentValues);
            
            if (pdfUri != null) {
                try (ParcelFileDescriptor pfd = resolver.openFileDescriptor(pdfUri, "w")) {
                    FileOutputStream fos = new FileOutputStream(pfd.getFileDescriptor());
                    pdfDocument.writeTo(fos);
                    fos.close();
                    contentValues.clear();
                    contentValues.put(MediaStore.Downloads.IS_PENDING, 0);
                    resolver.update(pdfUri, contentValues, null, null);
                    pdfDocument.close();
                    Receipt.setDrawingCacheEnabled(false);
                    
                    // Share the PDF
                    Intent share_Intent = new Intent(Intent.ACTION_SEND);
                    share_Intent.setType("application/pdf");
                    share_Intent.putExtra(Intent.EXTRA_STREAM, pdfUri);
                    share_Intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(Intent.createChooser(share_Intent, "share PDF"));
                } catch (Exception e) {
                    resolver.delete(pdfUri, null, null);
                    throw e;
                }
            }
        } catch (Exception e) {
            Toast.makeText(view_transaction.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
});
        error_message = findViewById(R.id.error_message);
       parentLayout = findViewById(R.id.parentLayout);
       parentLayout.setOnClickListener(new View.OnClickListener(){
         @Override
         public void onClick(View v){
             frameLayout.setVisibility(View.GONE);
         } 
       });
        
           
        CheckIntent();
    }//END OF INCREATE//
    
    public int dpToPx (int dp){
                float density = getResources().getDisplayMetrics().density;
                
                return Math.round((float) dp * density);
        }
    private String id;
    private void CheckIntent(){
        if(getIntent().hasExtra("ID") && getIntent().hasExtra("Transaction_id")){
         ID = getIntent().getIntExtra("ID",0);    
         transaction_id = getIntent().getStringExtra("Transaction_id");
         Value = true;   
          id = String.valueOf(ID);     
       // error_message.setVisibility(View.VISIBLE);
       // error_message.setText("Data"+ ID + " " + transaction_id); 
         SendRequest();
      // CustomToast.show(view_transaction.this, "data" + ID + " "+ transaction_id);   
        }else{
            
         //NO DATA WAS SEND FROM THE INTENT//   
        error_message.setVisibility(View.VISIBLE);
        error_message.setText("Error occured,please retry"); 
       //CustomToast.show(view_transaction.this, "No data sent");
        }
        
      /*  LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
        LoaderFrameLayout.setVisibility(View.VISIBLE);
        
      loader_view = findViewById(R.id.loader_view);
      loader_view.setVisibility(View.VISIBLE);
      ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
      animation.setDuration(1100);
      animation.setRepeatCount(ObjectAnimator.INFINITE);    
      animation.start();  */ 
      
        
    }//END OF ONCREATE//
   private void SendRequest(){
       //LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
      //  LoaderFrameLayout.setVisibility(View.VISIBLE);
       
    fetch_user_data FetchUserData = new fetch_user_data(view_transaction.this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/view_transaction_history.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("id", id);   
    requestSender.addParam("transaction_id",transaction_id);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
      //  LoaderFrameLayout.setVisibility(View.GONE);
        Toast.makeText(view_transaction.this,"Response " + response, Toast.LENGTH_LONG);
            
        try {
          JSONObject jsonObjects = new JSONObject(response);
          parentLayout.removeAllViews();     
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
            share_btn.setVisibility(View.VISIBLE);    
                
            String amount = jsonObjects.getString("Amount");  
            String remark = jsonObjects.getString("Remark");
            String description = jsonObjects.getString("Type_name");
            String Sender_acct_no = jsonObjects.getString("Sender_account_no");   
            String Sender_name = jsonObjects.getString("Sender_account_name");   
            String receiver_name = jsonObjects.getString("Reciever_account_name");     
            String receiver_acct_no = jsonObjects.getString("Reciever_account_no");      
            String transaction_id = jsonObjects.getString("Transaction_id");     
            String status_remark = jsonObjects.getString("Status_remark");     
            String payment_type = jsonObjects.getString("Type");     
            String bank = jsonObjects.getString("Bank");     
            String date_id = jsonObjects.getString("Date_id");    
            String Type = jsonObjects.getString("Type");   
            //String receiver_acct_no =  jsonObjects.optString("Receiver_account_no");
               
                
            LinearLayout BodyLayout = new LinearLayout(view_transaction.this);
            LinearLayout UpperLayout = new LinearLayout(view_transaction.this);  
            LinearLayout MainLayout = new LinearLayout(view_transaction.this);    
            TextView upperTextView1 = new TextView(view_transaction.this);
            TextView upperTextView2 = new TextView(view_transaction.this);
            ImageView MainImage = new ImageView(view_transaction.this);
            TextView upperTextView3 = new TextView(view_transaction.this); 
                
            LinearLayout.LayoutParams upperTextViewParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
                );  
            // upperTextViewParams.gravity = Gravity.CENTER;
             UpperLayout.setOrientation(LinearLayout.VERTICAL);
             UpperLayout.setGravity(Gravity.CENTER);   
             upperTextView1.setLayoutParams(upperTextViewParams);
             upperTextView2.setLayoutParams(upperTextViewParams);
             upperTextView3.setLayoutParams(upperTextViewParams);   
                
             // upperTextView1.setTextColor(Color.BLACK);  
             upperTextView1.setGravity(Gravity.CENTER);
             upperTextView2.setGravity(Gravity.CENTER);
             upperTextView3.setGravity(Gravity.CENTER);  
             upperTextView1.setTypeface(null,Typeface.BOLD); 
             upperTextView1.setTextSize(TypedValue.COMPLEX_UNIT_SP,20);
             upperTextView2.setTextSize(TypedValue.COMPLEX_UNIT_SP,23);
             upperTextView3.setTextSize(TypedValue.COMPLEX_UNIT_SP,15);  

             LinearLayout.LayoutParams MainImageLayout = new LinearLayout.LayoutParams(
               200,
               200  
                );
             MainImageLayout.setMargins(0,5,0,5);
             MainImageLayout.gravity = Gravity.CENTER;
             MainImage.setLayoutParams(MainImageLayout);  

                
       int imagePath = 0;
       int colorFilter = 0;

if (Type.equalsIgnoreCase("data purchase") || Type.equalsIgnoreCase("airtime purchase")) {
    String provider = Sender_acct_no.matches("\\d+") ? receiver_acct_no : Sender_acct_no;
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
} else if (Type.equalsIgnoreCase("transfer") || Type.equalsIgnoreCase("money request") || Type.equalsIgnoreCase("top up") || Type.equalsIgnoreCase("payment link")) {
    imagePath = R.drawable.ic_launcher;
} else {
    if (Type.equalsIgnoreCase("account statement")) {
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
                
                
                
           //  String status;
             String  AnnoTation ="";
             switch(remark){
             case "- Debit":
             AnnoTation ="- ";
             upperTextView2.setTextColor(getResources().getColor(R.color.rgb_red));   
             break;
             case "+ Credit":
              AnnoTation ="+ ";  
             upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));                  
              break;
             case "- debit":
             AnnoTation ="- ";   
              upperTextView2.setTextColor(getResources().getColor(R.color.rgb_red));       
             break;
            case " + credit":
             AnnoTation ="+ "; 
            upperTextView2.setTextColor(getResources().getColor(R.color.rgb_green));      
             break;         
                 
             } 
           //  int AmountValue = Integer.parseInt(amount);
           //  String Amount = AnnoTation + "₦" + String.format("%,d", AmountValue) + ".00";    
            /* double AmountValue = Double.parseDouble(amount);
             String Amount = AnnoTation + "₦" + String.format("%,.2f", AmountValue);    
             */
                long value = Long.parseLong(amount);
             DecimalFormat formatter = new DecimalFormat("#,###");
             String formattedString = "₦" + formatter.format(value) + ".00";
                   
             upperTextView1.setText(Type);  
             upperTextView2.setText(formattedString);
             upperTextView3.setText(date_id);
             UpperLayout.addView(upperTextView1); 
             UpperLayout.addView(upperTextView2);
             UpperLayout.addView(MainImage);
             UpperLayout.addView(upperTextView3); 
                
              parentLayout.addView(UpperLayout);   
                
              LinearLayout.LayoutParams MainParam = new LinearLayout.LayoutParams(
              LinearLayout.LayoutParams.MATCH_PARENT,
              LinearLayout.LayoutParams.WRAP_CONTENT   
                );
             MainParam.setMargins(10,0,10,0); 
             MainLayout.setOrientation(LinearLayout.VERTICAL);  
             MainLayout.setLayoutParams(MainParam);
                
                
             String[] texts = new String[10];
             TextView[] MainTextView = new TextView[texts.length];
             View[] MainView = new View[texts.length];
             TextView[] BelowText = new TextView[texts.length];

            for (int i = 0; i < texts.length; i++) {
             MainTextView[i] = new TextView(view_transaction.this);
             LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT);
            layoutParams.setMargins(12, 0, 12, 8);
            MainTextView[i].setLayoutParams(layoutParams);
           // MainTextView[i].setTextColor(getResources().getColor(R.color.light_white));
            MainTextView[i].setTextSize(TypedValue.COMPLEX_UNIT_SP, 17);
            MainTextView[i].setTypeface(null, Typeface.BOLD);

           BelowText[i] = new TextView(view_transaction.this);
           LinearLayout.LayoutParams belowParam = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT);
            belowParam.setMargins(12, 0, 12, 0);
           BelowText[i].setLayoutParams(belowParam);
          // BelowText[i].setTextColor(Color.BLACK);
           BelowText[i].setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);

          MainView[i] = new View(view_transaction.this);
          LinearLayout.LayoutParams viewParam = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 8);
          viewParam.setMargins(12, 0, 12, 12);
          MainView[i].setLayoutParams(viewParam);
         MainView[i].setBackgroundColor(getResources().getColor(R.color.light_white));
             }

         MainTextView[0].setText("Recipient Name");
        BelowText[0].setText(receiver_name);
       MainTextView[1].setText("Account Number");
       BelowText[1].setText(receiver_acct_no);
       MainTextView[2].setText("Sender Name");
       BelowText[2].setText(Sender_name);
       MainTextView[3].setText("Account Number");
         BelowText[3].setText(Sender_acct_no);
        MainTextView[4].setText("Bank");
       BelowText[4].setText(bank);
      MainTextView[5].setText("Payment Type");
     BelowText[5].setText(payment_type);
     MainTextView[6].setText("Description");
     BelowText[6].setText(description);
      MainTextView[7].setText("Status");
     BelowText[7].setText(status_remark);
     MainTextView[8].setText("Transaction ID");
     BelowText[8].setText(transaction_id);
     MainTextView[9].setText("Transaction Fee");
     BelowText[9].setText("₦0.00");

      if (Type.equals("Transfer") || Type.equals("Money Request") || Type.equals("Money request") || Type.equals("Top up") || Type.equals("Top Up") || Type.equals("Payment Link") || Type.equals("Payment link")) {
     MainLayout.removeAllViews();
    for (int i = 0; i < MainTextView.length; i++) {
        MainLayout.addView(MainTextView[i]);
        MainLayout.addView(BelowText[i]);
        MainLayout.addView(MainView[i]);
        }
       } else {
       MainLayout.removeAllViews();
       for (int i = 5; i < MainTextView.length; i++) {
        MainLayout.addView(MainTextView[i]);
        MainLayout.addView(BelowText[i]);
        MainLayout.addView(MainView[i]);
       }
      }

        parentLayout.addView(MainLayout);  
                
             

            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                        SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(view_transaction.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
      // CustomToast.show(view_transaction.this, "Error:Unknown error occured" + jsonObjects.getString("status_message"));
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error:Unknown error occured " + response + "\n" );   
              //  LoaderFrameLayout.setVisibility(View.GONE);        
            }

        } catch (Exception e) {
          //  CustomToast.show(view_transaction.this, "Error: " + e.getMessage());
       error_message.setVisibility(View.VISIBLE);
       error_message.setText("Error:Unknown error occured" );      
       
        }
    }

    @Override
    public void onFailure(String error) {
       // CustomToast.show(view_transaction.this, "Error sending request: Please check your Internet connection." + error);
       error_message.setVisibility(View.VISIBLE);
       error_message.setText(error);      
       // LoaderFrameLayout.setVisibility(View.GONE);  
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
    public void onResume(){
        super.onResume();
   ThemeManager.setTheme(this);
    if (ThemeManager.CurrentStatus != ThemeStatus) {
        ThemeStatus = ThemeManager.CurrentStatus;
        recreate();
    } else {
        ThemeStatus = ThemeManager.CurrentStatus;
        changeTheme();
    }
     /*   if(Value){
         CheckIntent();
            
        }else{}*/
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
    
 /*   private boolean doubleBackToExitPressedOnce = false;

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