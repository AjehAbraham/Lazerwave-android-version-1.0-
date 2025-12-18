package com.Lazerwave.myApp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.graphics.Color;
import android.widget.Toolbar;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.os.Handler;

public class Welcome extends Activity {

    private Button btnGetStarted;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        
        
        
//ADDING COLOR TO THE STATUS BAR BEFORE THE TOOL BAR
        getWindow().setStatusBarColor(Color.parseColor("#02133C"));
//Toolbar toolbar = findViewById(R.id.toolbar);
//Toolbar.setBackgroundColor(Color.parseColor("#03055B"));
                //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();

       Window window = getWindow();
       window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
       window.setStatusBarColor(getResources().getColor(R.color.navy_blue));
        
        
        btnGetStarted = findViewById(R.id.btn_get_started);
        
        imageView = findViewById(R.id.imageView);
        // Create an animation
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Start the animation
        imageView.startAnimation(animation);

        btnGetStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Welcome.this, MainActivity.class);
                startActivity(intent);

                // Set a flag to indicate that the user has opened the app before
                SharedPreferences sharedPreferences = getSharedPreferences("welcome", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("is_first_time", false);
                editor.apply();

                finish();
            }
        });

        // Check if the user has opened the app before
        SharedPreferences sharedPreferences = getSharedPreferences("welcome", MODE_PRIVATE);
        boolean isFirstTime = sharedPreferences.getBoolean("is_first_time", true);
        if (!isFirstTime) {
            Intent intent = new Intent(Welcome.this, SplashScreen.class);
            startActivity(intent);
            finish();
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

