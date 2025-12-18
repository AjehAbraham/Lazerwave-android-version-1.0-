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
import android.widget.ImageView;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.content.res.Configuration;
import android.os.Handler;
import android.content.res.Configuration;

public class theme_selector extends Activity {
      //private boolean ignoreFirstChange = true; 
    private ImageView   close_page;
    private boolean ThemeStatus;
    private RadioGroup radio_group ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.theme_selector);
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
          
    //SET DEFUALT SHAREDPPREFRENCE //
      SharedPreferences  ModePrefrence =getSharedPreferences("Theme", MODE_PRIVATE);
        if(ModePrefrence.contains("Mode")){
            
        }else{
           SharedPreferences.Editor editor = ModePrefrence.edit();
            editor.putString("Mode", "System Default");
            editor.apply(); 
        }
        
      String Mode = ModePrefrence.getString("Mode", null);
      RadioButton checkBox1 = findViewById(R.id.check_1);
      RadioButton checkBox2 = findViewById(R.id.check_2);
      RadioButton checkBox3 = findViewById(R.id.check_3);
        
    checkBox1.setChecked(false);
    checkBox2.setChecked(false);  
    checkBox3.setChecked(false);    
        
    if (Mode != null) {
    if (Mode.equals("Light Mode")){
        checkBox1.setChecked(true);
    } else if (Mode.equals("Dark Mode")) {
        checkBox2.setChecked(true);
    } else{
        if (Mode.equals("System Default")) {
        checkBox3.setChecked(true);
        }else{
            //SELECT SYSTEM DEFAULT//
            checkBox3.setChecked(true);
        }
    }
    }
        
     boolean CurrentStatus =  ThemeManager.CurrentStatus;  
     radio_group = findViewById(R.id.radio_group);
    radio_group.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId != -1) {
            RadioButton selectedRadioButton = findViewById(checkedId);
            String selectedText = selectedRadioButton.getText().toString();
            SharedPreferences ModePrefrence = getSharedPreferences("Theme", MODE_PRIVATE);
            SharedPreferences.Editor editor = ModePrefrence.edit();
            editor.putString("Mode", selectedText);
            editor.apply();
           if (selectedText != null) {
    if (selectedText.equals("Light Mode")){
        checkBox1.setChecked(true);
        recreate();
    } else if (selectedText.equals("Dark Mode")) {
        checkBox2.setChecked(true);
        recreate();
    } else{
         int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
            switch (currentNightMode) {
                case Configuration.UI_MODE_NIGHT_NO:
                  recreate();
                case Configuration.UI_MODE_NIGHT_YES:
                    recreate();
                default:
                    recreate();
            }  
        
        if (Mode.equals("System Default")) {
        checkBox3.setChecked(true);
        }else{
            //SELECT SYSTEM DEFAULT//
            checkBox3.setChecked(true);
        }
    }
    } 
            
        }
    }
});

   

        changeTheme();

}
    private void ChangeRadioTextColor(){
for (int i = 0; i < radio_group.getChildCount(); i++) {
    RadioButton radioButton = (RadioButton) radio_group.getChildAt(i);
    radioButton.setTextColor(Color.WHITE);
}
  
 }
 
 private void OriginalRadioGroupTextColor(){
  for (int i = 0; i < radio_group.getChildCount(); i++) {
    RadioButton radioButton = (RadioButton) radio_group.getChildAt(i);
    radioButton.setTextColor(Color.BLACK);
}
  
 }
    
    
       private void changeTheme(){
       if(ThemeStatus){
       ChangeRadioTextColor();  
       close_page.setColorFilter(Color.WHITE,PorterDuff.Mode.SRC_IN);
      }else{
       close_page.setColorFilter(Color.BLACK,PorterDuff.Mode.SRC_IN);
       OriginalRadioGroupTextColor();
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
    
    
 /*private boolean doubleBackToExitPressedOnce = false;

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

    
    
}