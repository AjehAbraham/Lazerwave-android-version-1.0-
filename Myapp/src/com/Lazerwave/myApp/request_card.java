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
import android.widget.Spinner;
import android.widget.LinearLayout;
import android.widget.FrameLayout;
import android.os.Handler;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.List;
import java.util.ArrayList;

import android.animation.ObjectAnimator;

import android.widget.ListView;
import android.text.TextWatcher;
import android.text.Editable;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;



public class request_card extends Activity {
      
    private boolean request_status = true;
    private String Surname,LastName,FirstName,Tier,Dob,Gender,State,Lga,Addr,Tel;
    private String SessionID,UserID,StateValue;
    private TextView surname,fname,lname,dob,gender,tier,Tier1Text;
    private EditText tel,addr,state,lga;
    private LinearLayout physical_layout,virtual_layout;
    private Button applyPhysical,applyVirtual;
    private boolean Type = false;
    private View loader_view;
    private FrameLayout LoaderFrameLayout;
    private boolean Show = true;
    private  View virtual_view,physical_view ;
    private boolean ThemeStatus;
    private ImageView close_page;
    private ListView listViewLGA,listView;
    private LinearLayout lgaLayout;
    private TextView lgaErrorMessage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.request_card);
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
        
    
        physical_layout = findViewById(R.id.physical_layout);
        virtual_layout = findViewById(R.id.virtual_layout);
        TextView virtual_btn = findViewById(R.id.virtual_btn);
        TextView physical_btn = findViewById(R.id.physical_btn);
        virtual_view = findViewById(R.id.virtual_view);
         physical_view = findViewById(R.id.physical_view);
       //BY DEAULT VIRTUAL LAYOUT SHOULD BE VISIBLE WHILE PHYSICAL SHOULD NOT
        virtual_layout.setVisibility(View.GONE);
       physical_layout.setVisibility(View.GONE);
       physical_view.setBackgroundColor(Color.parseColor("#FFFFFF"));
        virtual_view.setBackgroundColor(Color.parseColor("#02133C"));
        
    fetch_user_data FetchUserData = new fetch_user_data(request_card.this);
    FetchUserData.UserData();
    SessionID = FetchUserData.SessionID;
    UserID = FetchUserData.UserID;  
        
       applyPhysical = findViewById(R.id.applyPhysical);
       applyVirtual = findViewById(R.id.applyVirtual);
        
        applyPhysical.setClickable(false);
         applyVirtual.setClickable(false);
        if(Type){
            virtual_layout.setVisibility(View.VISIBLE);
        }
        
        if(request_status){
      virtual_btn.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v){
          SendRequestNow();
          if(Type){
        virtual_layout.setVisibility(View.VISIBLE);
       physical_layout.setVisibility(View.GONE);
          }
       physical_view.setBackgroundColor(Color.parseColor("#FFFFFF"));
        virtual_view.setBackgroundColor(Color.parseColor("#02133C"));
        
      }      
      });
        
        physical_btn.setOnClickListener(new View.OnClickListener(){
       @Override
      public void onClick(View v){
          SendRequestNow();
          Show = true;
          if(Type){
        virtual_layout.setVisibility(View.GONE);
       physical_layout.setVisibility(View.VISIBLE);
          }
       physical_view.setBackgroundColor(Color.parseColor("#02133C"));
        virtual_view.setBackgroundColor(Color.parseColor("#FFFFFF"));
        
      }      
      });
        
        
       
        }else{
            SendRequestNow();
         virtual_layout.setVisibility(View.GONE);
       physical_layout.setVisibility(View.GONE);
        }
      LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
        LoaderFrameLayout.setVisibility(View.VISIBLE);
        
         loader_view = findViewById(R.id.loader_view);
        loader_view.setVisibility(View.VISIBLE);
      ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
      animation.setDuration(1100);
      animation.setRepeatCount(ObjectAnimator.INFINITE);    
      animation.start();
        changeTheme(); 
        
        state = findViewById(R.id.state);
        lga = findViewById(R.id.lga);
        listViewLGA = findViewById(R.id.listViewLGA);
        listView = findViewById(R.id.listView);
        lgaLayout = findViewById(R.id.lgaLayout);
         
       String[] StateArray = getResources().getStringArray(R.array.state);
       ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, StateArray);
       listView.setAdapter(adapter);
        
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String selectedText = (String) parent.getItemAtPosition(position);
        state.setText(selectedText);
        StateValue = state.getText().toString();
        listView.setVisibility(View.GONE);
      if(StateValue != null || StateValue != ""){
       FetchLga();
       }
    }
});
        state.addTextChangedListener(new TextWatcher(){
     @Override
    public void beforeTextChanged(CharSequence s,int start,int count,int after ){}
     @Override 
     public void onTextChanged(CharSequence s, int start,int before,int count){}
            
   @Override
   public void afterTextChanged(Editable s){
    listView.setVisibility(View.VISIBLE);   
    filterList(s.toString());
   StateValue = state.getText().toString();
       if(StateValue != null || StateValue != ""){
       FetchLga();
       }
   }       
       
   });
           
    
    state.setOnFocusChangeListener(new View.OnFocusChangeListener() {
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
        int screenHeight = AllLayoutLinearLayout.getRootView().getHeight();
        int keypadHeight = screenHeight - r.bottom;
        if (keypadHeight > screenHeight * 0.15) {
            // Keyboard is visible
        } else {
            // Keyboard is hidden
            if (!state.hasFocus()) {
                listView.setVisibility(View.GONE);
            }
        }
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
    
      public void SendRequestNow(){
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/card_info/request_card_info.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
        @Override
        public void onSuccess(String response) {
            LoaderFrameLayout.setVisibility(View.GONE);
            if(Show){
             }else{
                 virtual_layout.setVisibility(View.VISIBLE);
                 virtual_view.setBackgroundColor(Color.parseColor("#02133C"));
                 physical_view.setBackgroundColor(Color.parseColor("#FFFFFF"));
                 physical_layout.setVisibility(View.GONE);
             }
            try {
                request_status = true;
                final JSONObject jsonObjects = new JSONObject(response);
                //CustomToast.show(request_card.this, " Error :" + jsonObjects);
                if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
                    Surname = jsonObjects.getString("Surname");
                    LastName = jsonObjects.getString("Last_name");
                    FirstName = jsonObjects.getString("First_name");
                    Dob = jsonObjects.getString("Dob");
                    Gender = jsonObjects.getString("Gender");
                    State = jsonObjects.getString("State");
                    //Lga = jsonObjects.getString("Lga");
                    Addr = jsonObjects.getString("Addr");
                    Tel = jsonObjects.getString("Tel");
                    Tier = jsonObjects.getString("Tier");
                    
         surname = findViewById(R.id.Surname);
         fname = findViewById(R.id.Fname);
         lname = findViewById(R.id.Lname);
         dob = findViewById(R.id.Dob);
         gender = findViewById(R.id.Gender);
         tier = findViewById(R.id.Tier);
        TextView Tier1Text = findViewById(R.id.Tier1Text);
       // TextView state = findViewById(R.id.State);
         tel = findViewById(R.id.Tel);
         addr = findViewById(R.id.Addr);
            String Ccode ="";   
               SharedPreferences User = getSharedPreferences("Session", MODE_PRIVATE);
        try {
            CryptoManager cryptoManager = new CryptoManager(request_card.this);
            String Country = cryptoManager.decrypt(User.getString("Country", ""));
           switch(Country){
               case "Nigeria":
               Ccode ="+234";
               break;
               case "Ghana":
               Ccode ="+233";
               break;
               default:
               Ccode ="+234";
           }
        }catch(Exception e){}   
                    
        surname.setText(Surname);
        lname.setText(LastName);
        fname.setText(FirstName);
        dob.setText(Dob);
        gender.setText(Gender);
        addr.setText(Addr);
        tel.setText(Ccode + Tel);
        String Message = "Daily transaction limit ₦50,000";    
       if(Tier.equals("1")){
           tier.setText(Message);
           Tier1Text.setText("Transaction limit(Tier 1)");
       }else if(Tier.equals("2")){
           Tier1Text.setText("Transaction limit(Tier 2)");
                    
           tier.setText("Daily transaction limit ₦300,000");
       }else{
           Tier1Text.setText("Transaction limit(Tier 3)");
           tier.setText("Daily transaction limit: Unlimited");
       }
         
        applyPhysical.setClickable(true);
         applyVirtual.setClickable(true);                
          Type = true;           
                }else{
                    applyPhysical.setClickable(false);
                     applyVirtual.setClickable(false);
                    request_status = false;
                    if(jsonObjects.has("status_message")){
                        CustomToast.show(request_card.this, "Error: " + jsonObjects.getString("status_message"));
                    }else{
                        CustomToast.show(request_card.this, "An error occurred");
                    }
                    if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                        SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(request_card.this, MainActivity.class);
                        startActivity(intent);
                    }
                }
            } catch (Exception e) {
                request_status = false;
                Type = false; 
                applyPhysical.setClickable(false);
                applyVirtual.setClickable(false);
                CustomToast.show(request_card.this, "Error: " /*+ e.getMessage() + response*/);
            }
        }

        @Override
        public void onFailure(String error) {
            request_status = false;
            Type = false;
            applyPhysical.setClickable(false);
            applyVirtual.setClickable(false);
            LoaderFrameLayout.setVisibility(View.GONE);
            CustomToast.show(request_card.this,  error );
        }
    });
}
    private void FetchLga() {
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/fetch_lga.php", "POST");
    requestSender.addParam("state", StateValue);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
        @Override
        public void onSuccess(String response) {
            lgaErrorMessage = findViewById(R.id.lgaErrorMessage);
          //  lgaLayout = findViewById(R.id.lgaLayout);
             listViewLGA = findViewById(R.id.listViewLGA);
            lga = findViewById(R.id.lga);
             lgaErrorMessage.setVisibility(View.VISIBLE);
            lgaLayout.setVisibility(View.VISIBLE);
            
            try {
                
                final JSONObject jsonObjects = new JSONObject(response);
                if (jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")) {
                    lgaErrorMessage.setVisibility(View.GONE);
                    
                    JSONArray jsonArray = jsonObjects.getJSONArray("data"); 
                    List<String> lgaList = new ArrayList<>();
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String lga = jsonObject.getString("Lga"); 
                        lgaList.add(lga);
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(request_card.this, android.R.layout.simple_list_item_1, lgaList);
                    listViewLGA.setAdapter(adapter);
                    
    listViewLGA.setOnItemClickListener(new AdapterView.OnItemClickListener() {
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String selectedText = (String) parent.getItemAtPosition(position);
        lga.setText(selectedText);
       listViewLGA.setVisibility(View.GONE);
        
    }
}); 
        lga.addTextChangedListener(new TextWatcher(){
     @Override
    public void beforeTextChanged(CharSequence s,int start,int count,int after ){}
     @Override 
     public void onTextChanged(CharSequence s, int start,int before,int count){}
            
   @Override
   public void afterTextChanged(Editable s){
    listViewLGA.setVisibility(View.VISIBLE);   
    filterListLga(s.toString());
   
   }       
       
   });  
                    
                    
                    
                } else {
                    lgaErrorMessage.setText("Error: " + jsonObjects.getString("status_message"));
                    lgaLayout.setVisibility(View.GONE);
                }
            } catch (Exception e) {
                lgaErrorMessage.setText("Error: " + e.getMessage() + response);
                lgaLayout.setVisibility(View.GONE);
            }
        }

        @Override
        public void onFailure(String error) {
            lgaErrorMessage.setVisibility(View.VISIBLE);
            lgaLayout.setVisibility(View.GONE);
            lgaErrorMessage.setText(error);
        }
    });
}
          private void filterListLga(String query) {
    ArrayAdapter<String> adapter = (ArrayAdapter<String>) listViewLGA.getAdapter();
    adapter.getFilter().filter(query);
    if (adapter.getCount() == 0) {
        listViewLGA.setVisibility(View.GONE);
    } else {
      listViewLGA.setVisibility(View.VISIBLE);  
     }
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
     Show = false;
    SessionVerifier verifier = new SessionVerifier(request_card.this);
     if (verifier.verifySession()) {
    //DO NOTHING
     }else{
    Intent intent = new Intent(request_card.this, MainActivity.class);
    startActivity(intent);
     }
       session_checker checker = new session_checker(request_card.this);
        checker.checkSession();
        
        SendRequestNow();
        if(Type){
            virtual_layout.setVisibility(View.VISIBLE);
        }
    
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
}
*/
    
    
}