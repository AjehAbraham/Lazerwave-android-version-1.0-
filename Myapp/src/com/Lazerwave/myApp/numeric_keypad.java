
package com.Lazerwave.myApp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.app.ActionBar;
import android.view.Window;
import android.view.WindowManager;
import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.EditText;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.view.inputmethod.InputMethodManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.text.method.PasswordTransformationMethod;
import android.text.InputType;
import android.view.inputmethod.EditorInfo;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.content.SharedPreferences;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.widget.FrameLayout;
import org.json.JSONObject;


public class numeric_keypad {
    public View numericKeypadView;
    private Context context;
    public String RequestType;
    private FrameLayout LoaderFrameLayout;
    private View loader_view;
    
    public numeric_keypad(Context context) {
        this.context = context;
        numericKeypadView = LayoutInflater.from(context).inflate(R.layout.numeric_keypad, null);
        ((Activity) context).getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
    }
    public interface OnAllEditTextsFilledListener {
    void onAllEditTextsFilled(String[] values);
}
    private OnAllEditTextsFilledListener listener;

    public void setOnAllEditTextsFilledListener(OnAllEditTextsFilledListener listener) {
        this.listener = listener;
    }
    
    private boolean responseDanger;
    
    
    public void closeKeyPad() {
        ImageView close_keypad = numericKeypadView.findViewById(R.id.close_keypad);
        LinearLayout keypad_all_layout = numericKeypadView.findViewById(R.id.keypad_all_layout);
        close_keypad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                keypad_all_layout.setVisibility(View.GONE);
               }
        });
    }
   
    public void hideFocus() {
        View view = ((Activity) context).getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
    public void setThemeKeypad(boolean ThemeStatus) {
        ImageView cancel_keypad = numericKeypadView.findViewById(R.id.cancel_keypad);
        ImageView biometric_pad = numericKeypadView.findViewById(R.id.biometric_pad);
        if (ThemeStatus) {
            cancel_keypad.setColorFilter(Color.BLACK, PorterDuff.Mode.SRC_IN);
            biometric_pad.setColorFilter(Color.BLACK, PorterDuff.Mode.SRC_IN);
        } else {
            cancel_keypad.setColorFilter(context.getResources().getColor(R.color.navy_blue), PorterDuff.Mode.SRC_IN);
            biometric_pad.setColorFilter(context.getResources().getColor(R.color.navy_blue), PorterDuff.Mode.SRC_IN);
        }
    }

    public void KeypadButton() {
    EditText keypad_edit_text_1 = numericKeypadView.findViewById(R.id.keypad_edit_text_1);
    EditText keypad_edit_text_2 = numericKeypadView.findViewById(R.id.keypad_edit_text_2);
    EditText keypad_edit_text_3 = numericKeypadView.findViewById(R.id.keypad_edit_text_3);
    EditText keypad_edit_text_4 = numericKeypadView.findViewById(R.id.keypad_edit_text_4);
    EditText[] editTexts = {keypad_edit_text_1, keypad_edit_text_2, keypad_edit_text_3, keypad_edit_text_4};
   
    TextView pad_1 = numericKeypadView.findViewById(R.id.pad_1);
    TextView pad_2 = numericKeypadView.findViewById(R.id.pad_2);
    TextView pad_3 = numericKeypadView.findViewById(R.id.pad_3);
    TextView pad_4 = numericKeypadView.findViewById(R.id.pad_4);
    TextView pad_5 = numericKeypadView.findViewById(R.id.pad_5);
    TextView pad_6 = numericKeypadView.findViewById(R.id.pad_6);
    TextView pad_7 = numericKeypadView.findViewById(R.id.pad_7);
    TextView pad_8 = numericKeypadView.findViewById(R.id.pad_8);
    TextView pad_9 = numericKeypadView.findViewById(R.id.pad_9);
    ImageView cancel_keypad = numericKeypadView.findViewById(R.id.cancel_keypad);
    TextView pad_0 = numericKeypadView.findViewById(R.id.pad_0);
    ImageView biometric_pad = numericKeypadView.findViewById(R.id.biometric_pad);
        
        for (int i = 0; i < editTexts.length; i++) {
    final int index = i;
   if(responseDanger){
        editTexts[i].setBackgroundResource(R.drawable.edit_text_danger);
            }else{
       editTexts[i].setBackgroundResource(R.drawable.edit_text);        
            }
    editTexts[i].setFocusable(false);
    editTexts[i].setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
    editTexts[i].setRawInputType(InputType.TYPE_CLASS_NUMBER);
    editTexts[i].setImeOptions(EditorInfo.IME_FLAG_NO_EXTRACT_UI);
     editTexts[i].setClickable(false); 
     editTexts[i].setOnTouchListener(new View.OnTouchListener() {
    @Override
    public boolean onTouch(View v, MotionEvent event) {
        return true;
    }
});            
    editTexts[i].addTextChangedListener(new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

     /*   @Override
        public void afterTextChanged(Editable s) {
          boolean  allFilled = true;
         StringBuilder values = new StringBuilder();
                  for (int j = 0; j < editTexts.length; j++) {
                  values.append(editTexts[j].getText().toString().replace("|", "")).append(" ");
                  }
                CustomToast.show(context, values.toString());
        }*/
        @Override
public void afterTextChanged(Editable s) {
    responseDanger = false;
    CustomToast.show(context, " " );
  
    boolean allFilled = true;
    String[] values = new String[editTexts.length];
    for (int i = 0; i < editTexts.length; i++) {
        values[i] = editTexts[i].getText().toString().replace("|", "");
        if (values[i].trim().isEmpty()) {
            allFilled = false;
            break;
        }
    }

    if (allFilled && listener != null) {
        listener.onAllEditTextsFilled(values);
    }
 //CustomToast.show(context, values.toString());
    
}

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (s.length() > 0 && index < editTexts.length - 1) {
                editTexts[index].setFocusable(false);
                editTexts[index].setFocusableInTouchMode(false);
                editTexts[index + 1].setFocusable(true);
                editTexts[index + 1].setFocusableInTouchMode(true);
                editTexts[index + 1].setCursorVisible(true);
               // editTexts[index + 1].setText("|");
                editTexts[index + 1].requestFocus();
                  hideSoftKeyboard();

            }
        }
    });
}

/*for(int s = 0; s < editTexts.length; s++){
            
        }*/
 editTexts[0].clearFocus(); 
 editTexts[0].setCursorVisible(true);      
editTexts[0].setFocusable(true);
editTexts[0].setFocusableInTouchMode(true);
editTexts[0].requestFocus();
   editTexts[0].postDelayed(new Runnable() {
    @Override
    public void run() {
        hideSoftKeyboard();
    }
},100);

/*
for (int i = 0; i < editTexts.length; i++) {
    final int index = i;
    editTexts[i].setOnFocusChangeListener(new View.OnFocusChangeListener() {
        @Override
        public void onFocusChange(View v, boolean hasFocus) {
            editTexts[index].postDelayed(new Runnable(){
            @Override
            public void run(){
            hideSoftKeyboard();      
            }    
            },10);
                
        }
    });
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    editTexts[i].setAutofillHints("");
}
     editTexts[i].setImportantForAutofill(View.IMPORTANT_FOR_AUTOFILL_NO);
}  
        */
        
TextView[] pads = {pad_0, pad_1, pad_2, pad_3, pad_4, pad_5, pad_6, pad_7, pad_8, pad_9};
for (int i = 0; i < pads.length; i++) {
    final int number = i;
    pads[i].setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            for (int j = 0; j < editTexts.length; j++) {
                if (editTexts[j].isFocused()) {
                    String text = editTexts[j].getText().toString().replace("|", "");
                    editTexts[j].setText(text + String.valueOf(number) + "|");
                    break;
                }
            }
        }
    });
}

        cancel_keypad.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        for (int j = editTexts.length - 1; j >= 0; j--) {
            if (editTexts[j].getText().length() > 0) {
                editTexts[j].setText("");
                if(j > 0) {
                    editTexts[j].setFocusable(false);
                    editTexts[j].setFocusableInTouchMode(false);
                    editTexts[j].setClickable(false); 
                }
            }
        }
        editTexts[0].setCursorVisible(true);
        editTexts[0].setFocusable(true);
        editTexts[0].setFocusableInTouchMode(true);
        editTexts[0].requestFocus();
        hideSoftKeyboard();
    }
});
    }
private void hideSoftKeyboard() {
    View view = ((Activity) context).getCurrentFocus();
    if (view != null) {
        InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
    
 public void clearAllInput(){
    EditText keypad_edit_text_1 = numericKeypadView.findViewById(R.id.keypad_edit_text_1);
    EditText keypad_edit_text_2 = numericKeypadView.findViewById(R.id.keypad_edit_text_2);
    EditText keypad_edit_text_3 = numericKeypadView.findViewById(R.id.keypad_edit_text_3);
    EditText keypad_edit_text_4 = numericKeypadView.findViewById(R.id.keypad_edit_text_4);
    EditText[] editTexts = {keypad_edit_text_1, keypad_edit_text_2, keypad_edit_text_3, keypad_edit_text_4};
    
     for(int i = 0; i < editTexts.length; i++){
        editTexts[i].setText(""); 
        editTexts[i].setFocusable(false);  
        editTexts[i].clearFocus();
     }
        editTexts[0].setCursorVisible(true);      
        editTexts[0].setFocusable(true);
        editTexts[0].setFocusableInTouchMode(true);
        editTexts[0].requestFocus(); 
 }    
    
    
    
}

