
package com.Lazerwave.myApp;

import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.app.ActionBar;
import android.text.TextWatcher;
import android.text.Editable;
import android.widget.EditText;
import android.widget.Toast;


public class transaction_pin_modal_box extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.transaction_modal_box_activity);

        ActionBar actionBar = getActionBar();
        actionBar.hide();
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.navy_blue));

        EditText box1 = findViewById(R.id.box1);
        EditText box2 = findViewById(R.id.box2);
        EditText box3 = findViewById(R.id.box3);
        EditText box4 = findViewById(R.id.box4);

        box1.addTextChangedListener(new TextWatcher(){
            
            @Override
            public void beforeTextChanged(CharSequence s,int start,int count,int after){Toast.makeText(transaction_pin_modal_box.this,"S function",Toast.LENGTH_SHORT).show();
               }
            @Override
            public void onTextChanged(CharSequence s,int start,int before,int count ){}
            @Override
            public void afterTextChanged(Editable s) {
                Toast.makeText(transaction_pin_modal_box.this,"Before function",Toast.LENGTH_SHORT).show();
                if(s.length() == 1){
                    box2.requestFocus();
                }else{
                    Toast.makeText(transaction_pin_modal_box.this,"After function",Toast.LENGTH_SHORT).show();
               
                }
            }
        });

        box2.addTextChangedListener(new TextWatcher(){
            @Override
            public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            @Override
            public void onTextChanged(CharSequence s,int start,int before,int count ){}
            @Override
            public void afterTextChanged(Editable s) {
                if(s.length() == 1){
                    box3.requestFocus();
                }
            }
        });

        box3.addTextChangedListener(new TextWatcher(){
            @Override
            public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            @Override
            public void onTextChanged(CharSequence s,int start,int before,int count ){}
            @Override
            public void afterTextChanged(Editable s) {
                if(s.length() == 1){
                    box4.requestFocus();
                }
            }
        });
    }
}









 