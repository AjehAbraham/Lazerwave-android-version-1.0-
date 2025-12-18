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
import android.view.WindowManager;
import android.app.ActionBar;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.FrameLayout;
import android.os.Handler;
import org.json.JSONObject;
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


import android.graphics.Color;
import android.graphics.PorterDuff;

public class edit_profile extends Activity {
    private String SessionID,UserID;
    private EditText Addrs,kin,Occupations,relation_kin,StateOrigin;
    private FrameLayout LoaderFrameLayout;
    private String UserAddrs,UserKins,UserOccupations,UserRelations,UserState;
    private boolean ThemeStatus;
    private ImageView close_page;
    private ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.setTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_profile);
         //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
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
     fetch_user_data FetchUserData = new fetch_user_data(edit_profile.this);
     FetchUserData.UserData();
     String Addr = FetchUserData.Addr;      
     String Occupation = FetchUserData.Occupation;
     String NextKin = FetchUserData.NextKin;
     boolean MoreinfoBol = FetchUserData.More;
     String relationShip = FetchUserData.Relationship;
     String State = FetchUserData.State;
        
           if(MoreinfoBol){
          EditText UserAddr = findViewById(R.id.Addr);
          EditText UserKin = findViewById(R.id.kin);
          EditText UserOccupation = findViewById(R.id.Occupation);
          EditText UserRelation = findViewById(R.id.relation_kin);   
          EditText UserState = findViewById(R.id.state);      
               
          UserAddr.setText(Addr);
          UserKin.setText(NextKin);
          UserOccupation.setText(Occupation);      
          UserRelation.setText(relationShip);
          UserState.setText(State);
               
           }else{}
        
        Addrs = findViewById(R.id.Addr);
        kin = findViewById(R.id.kin);
        Occupations = findViewById(R.id.Occupation);
        relation_kin = findViewById(R.id.relation_kin);
        StateOrigin = findViewById(R.id.state);
        
        Button submit = findViewById(R.id.submit);
        
        submit.setOnClickListener(new View.OnClickListener(){
            @Override 
            public void onClick (View v){
          SendRequest();  
       LoaderFrameLayout = findViewById(R.id.LoaderFrameLayout);
        LoaderFrameLayout.setVisibility(View.VISIBLE);
        View loader_view = findViewById(R.id.loader_view);
        loader_view.setVisibility(View.VISIBLE);
      ObjectAnimator animation = ObjectAnimator.ofFloat(loader_view, "translationX",0,1000f);
      animation.setDuration(1100);
      animation.setRepeatCount(ObjectAnimator.INFINITE);    
      animation.start(); 
            }        
        });
        
     listView = findViewById(R.id.listView);
       String[] OccupationArray = getResources().getStringArray(R.array.Occupation);
       ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, OccupationArray);
       listView.setAdapter(adapter);

      listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String selectedText = (String) parent.getItemAtPosition(position);
        Occupations.setText(selectedText);
       listView.setVisibility(View.GONE);   

    }
}); 
        Occupations.addTextChangedListener(new TextWatcher(){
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
           
    
    Occupations.setOnFocusChangeListener(new View.OnFocusChangeListener() {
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
            if (!Occupations.hasFocus()) {
                listView.setVisibility(View.GONE);
            }
        }
    }
});      
        
        
    }//END IF ONCREATE
    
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
    
    
    private void SendRequest(){
      fetch_user_data FetchUserData = new fetch_user_data(edit_profile.this);
      FetchUserData.UserData();
      SessionID = FetchUserData.SessionID;  
      UserID = FetchUserData.UserID; 
        
        UserAddrs = Addrs.getText().toString();
        UserKins = kin.getText().toString();
        UserOccupations = Occupations.getText().toString();
        UserState = StateOrigin.getText().toString();
        UserRelations = relation_kin.getText().toString();
          
      
    RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Add_info/edit_profile.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.addParam("Addr",UserAddrs);
    requestSender.addParam("Next_kin",UserKins);
    requestSender.addParam("occupation",UserOccupations);
    requestSender.addParam("relation_kin",UserRelations);
    requestSender.addParam("State",UserState);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
        @Override
        public void onSuccess(String response) {
          LoaderFrameLayout.setVisibility(View.GONE);  
           // CustomToast.show(edit_profile.this, UserID + SessionID);
            
            try {
                //request_status = true;
                final JSONObject jsonObjects = new JSONObject(response);
               // CustomToast.show(edit_profile.this, " Error :" + jsonObjects);
                if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
                    
                  try{
        CryptoManager cryptoManager = new CryptoManager(edit_profile.this);
        String Myaddrs = cryptoManager.encrypt(UserAddrs);
        String Mykins =   cryptoManager.encrypt(UserKins);
        String MyOccupation = cryptoManager.encrypt(UserOccupations);              
        String Myrelation = cryptoManager.encrypt(UserRelations);
        String Mystate = cryptoManager.encrypt(UserState);
                      
        SharedPreferences UserDatas = getSharedPreferences("Session",MODE_PRIVATE);
        SharedPreferences.Editor editor= UserDatas.edit();
        editor.putString("Addr",Myaddrs);
        editor.putString("Occupation",MyOccupation);
        editor.putString("Next_kin",Mykins);
        editor.putString("Relationship",Myrelation);              
        editor.putString("State",Mystate);  
        editor.commit();                  
        CustomToast.show(edit_profile.this, "Successful");
                      
        }catch (Exception e){}  
                    
                    
                }else{
                    
                    if(jsonObjects.has("status_message")){
                        CustomToast.show(edit_profile.this, "Error: " + jsonObjects.getString("status_message"));
                    }else{
                        CustomToast.show(edit_profile.this, "An error occurred");
                    }
                    if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                        SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(edit_profile.this, MainActivity.class);
                        startActivity(intent);
                    }
                }
            } catch (Exception e) {
                CustomToast.show(edit_profile.this, "Error: " + e.getMessage() + response );
            }
        }

        @Override
        public void onFailure(String error) {
        LoaderFrameLayout.setVisibility(View.GONE);      
        CustomToast.show(edit_profile.this, error );
        }
    });   
        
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
    SessionVerifier verifier = new SessionVerifier(edit_profile.this);
if (verifier.verifySession()) {
    //DO NOTHING
}else{
    Intent intent = new Intent(edit_profile.this, MainActivity.class);
    startActivity(intent);
}
       session_checker checker = new session_checker(edit_profile.this);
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
}
*/
    
    
}