package com.Lazerwave.myApp;


import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.AdapterView;
import android.text.InputFilter;
import android.widget.ImageView;
import android.view.Window;
import android.app.ActionBar;
import android.view.WindowManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.widget.LinearLayout;
import android.util.TypedValue;
import android.os.Handler;


import android.graphics.drawable.Drawable;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;


public class select_bank extends Activity {
    
    private ImageView close_page;
    private boolean ThemeStatus;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
         setContentView(R.layout.select_bank);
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
        
        
        
    EditText searchEditText = findViewById(R.id.search);

     try {
    String[] bankNames = getResources().getStringArray(R.array.bank_names);
    String[] bankLogoNames = getResources().getStringArray(R.array.bank_logos);
    String[] bankCodes = getResources().getStringArray(R.array.bank_codes);

    int[] bankImages = new int[bankLogoNames.length];
    for (int i = 0; i < bankLogoNames.length; i++) {
        int resourceId = getResources().getIdentifier(bankLogoNames[i].toLowerCase(), "drawable", getPackageName());
        bankImages[i] = resourceId;
    }

    // Move lazerwave to the top
    int lazerwaveIndex = -1;
    for (int i = 0; i < bankNames.length; i++) {
        if (bankNames[i].equals("Lazerwave")) {
            lazerwaveIndex = i;
            break;
        }
    }

    String lazerwaveName = bankNames[lazerwaveIndex];
    int lazerwaveImage = bankImages[lazerwaveIndex];
    String lazerwaveCode = bankCodes[lazerwaveIndex];

    // Remove lazerwave from the arrays
    String[] otherBankNames = new String[bankNames.length - 1];
    int[] otherBankImages = new int[bankImages.length - 1];
    String[] otherBankCodes = new String[bankCodes.length - 1];

    System.arraycopy(bankNames, 0, otherBankNames, 0, lazerwaveIndex);
    System.arraycopy(bankNames, lazerwaveIndex + 1, otherBankNames, lazerwaveIndex, bankNames.length - lazerwaveIndex - 1);

    System.arraycopy(bankImages, 0, otherBankImages, 0, lazerwaveIndex);
    System.arraycopy(bankImages, lazerwaveIndex + 1, otherBankImages, lazerwaveIndex, bankImages.length - lazerwaveIndex - 1);

    System.arraycopy(bankCodes, 0, otherBankCodes, 0, lazerwaveIndex);
    System.arraycopy(bankCodes, lazerwaveIndex + 1, otherBankCodes, lazerwaveIndex, bankCodes.length - lazerwaveIndex - 1);

    // Sort the rest of the arrays alphabetically
    for (int i = 0; i < otherBankNames.length; i++) {
        for (int j = i + 1; j < otherBankNames.length; j++) {
            if (otherBankNames[i].compareTo(otherBankNames[j]) > 0) {
                String tempName = otherBankNames[i];
                otherBankNames[i] = otherBankNames[j];
                otherBankNames[j] = tempName;

                int tempImage = otherBankImages[i];
                otherBankImages[i] = otherBankImages[j];
                otherBankImages[j] = tempImage;

                String tempCode = otherBankCodes[i];
                otherBankCodes[i] = otherBankCodes[j];
                otherBankCodes[j] = tempCode;
            }
        }
    }

    // Combine the arrays
    String[] sortedBankNames = new String[bankNames.length];
    int[] sortedBankImages = new int[bankImages.length];
    String[] sortedBankCodes = new String[bankCodes.length];

    sortedBankNames[0] = lazerwaveName;
    sortedBankImages[0] = lazerwaveImage;
    sortedBankCodes[0] = lazerwaveCode;

    System.arraycopy(otherBankNames, 0, sortedBankNames, 1, otherBankNames.length);
    System.arraycopy(otherBankImages, 0, sortedBankImages, 1, otherBankImages.length);
    System.arraycopy(otherBankCodes, 0, sortedBankCodes, 1, otherBankCodes.length);

    LinearLayout parentLayout = findViewById(R.id.parent_layout);
    List<View> bankLayouts = new ArrayList<>();
    for (int i = 0; i < sortedBankNames.length; i++) {
        LinearLayout bankLayout = new LinearLayout(this);
        LinearLayout.LayoutParams bankLayoutParam = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        bankLayoutParam.setMargins(1, 5, 1, 0);
        bankLayout.setLayoutParams(bankLayoutParam);
        bankLayout.setOrientation(LinearLayout.HORIZONTAL);
        bankLayout.setId(View.generateViewId());
        bankLayout.setBackgroundResource(R.drawable.border_bottom);
        bankLayout.setPadding(10, 10, 10, 10);

        ImageView bankImage = new ImageView(this);
        LinearLayout.LayoutParams imageParam = new LinearLayout.LayoutParams(80, 80);
        bankImage.setLayoutParams(imageParam);
        Bitmap savedBitmap = BitmapFactory.decodeResource(getResources(), sortedBankImages[i]); 
       Bitmap circularBitmap = getRoundedShape(savedBitmap);
       bankImage.setImageBitmap(circularBitmap);

TextView bankNameTextView = new TextView(this);
bankNameTextView.setText(sortedBankNames[i]);
bankNameTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
LinearLayout.LayoutParams bankTextParam = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
bankTextParam.setMargins(8, 20, 0, 0);
bankNameTextView.setLayoutParams(bankTextParam);

bankLayout.addView(bankImage);
bankLayout.addView(bankNameTextView);
parentLayout.addView(bankLayout);
bankLayouts.add(bankLayout);

final String bankName = sortedBankNames[i];
final String bankCode = sortedBankCodes[i];
final int bankLogo = sortedBankImages[i];

bankLayout.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent = new Intent();
        intent.putExtra("bank_name", bankName);
        intent.putExtra("bank_logo", bankLogo);
        intent.putExtra("bank_code", bankCode);
       // CustomToast.show(select_bank.this, " "+ bankCode);
        setResult(RESULT_OK, intent);
        finish();
    }
});
}

// Add search functionality
searchEditText.addTextChangedListener(new TextWatcher() {
    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        String query = s.toString().toLowerCase();
        for (View child : bankLayouts) {
            LinearLayout bankLayout = (LinearLayout) child;
            TextView bankNameTextView = (TextView) bankLayout.getChildAt(1);
            if (bankNameTextView.getText().toString().toLowerCase().contains(query)) {
                child.setVisibility(View.VISIBLE);
            } else {
                child.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void afterTextChanged(Editable s) {
    }
});
} catch (Exception e) {
    CustomToast.show(this, " " + e.getMessage());
} 
        
 
        
       changeTheme();
        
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