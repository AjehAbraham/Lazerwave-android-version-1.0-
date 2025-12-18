package com.Lazerwave.myApp;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.os.Build;
import android.widget.ImageView;
import android.view.View;
import android.content.Intent;
import android.widget.TextView;

public class webView extends Activity {
    private WebView webView;
    private  TextView error_message;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.web_view);
     ImageView close_page = findViewById(R.id.close_page);
      close_page.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v) {
          finish();
          
      }       
      });  
      
      
      
         webView = findViewById(R.id.webView);
         webView.setWebViewClient(new WebViewClient());

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setCacheMode(WebSettings.LOAD_DEFAULT);
        webSettings.setCacheMode(WebSettings.LOAD_DEFAULT);
        webSettings.setAllowFileAccess(true); 
        webSettings.setAllowContentAccess(true); 
        webSettings.setAllowFileAccessFromFileURLs(true);
        webSettings.setAllowUniversalAccessFromFileURLs(true);
        webSettings.setDatabaseEnabled(true);
        webSettings.setGeolocationEnabled(true); 
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true); 
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);


        CookieManager.getInstance().setAcceptCookie(true);
         if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
           CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
          }
     error_message =  findViewById(R.id.error_message);
    } 
      private  void checkIntent(){
     if(getIntent().hasExtra("type") && getIntent().getStringExtra("type").length() >=1){
        String Type = getIntent().getStringExtra("type"); 
         error_message.setText("web.lazerwave." + Type);
        switch(Type){
         case "payment_link":
        String token = getIntent().getStringExtra("token_keys"); 
        webView.loadUrl("http://localhost:8080/payment-gateway.php?token_keys="+ token);   
          break;    
            
         default:
        webView.loadUrl("https://localhost:8080/index.php");
        break;     
        }  
        }else{
            
        webView.loadUrl("https://localhost:8080/index.php");
        }
    }
    
    @Override
    protected void onResume(){
        super.onResume();
        checkIntent();
    }
    
}