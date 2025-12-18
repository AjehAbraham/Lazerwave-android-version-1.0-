/*

private void SendRequest(){
    fetch_user_data FetchUserData = new fetch_user_data(dashbaord_home.this);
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
     LoaderFrameLayout.setVisibility(View.GONE);
        try {
          JSONObject jsonObjects = new JSONObject(response);
             
          
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
    

            }else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(view_transaction.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{
       // error_message.setVisibility(View.VISIBLE);
      // error_message.setText("Error: " + jsonObecjets.getString("status_message") );   
              //  LoaderFrameLayout.setVisibility(View.GONE);        
            }

        } catch (Exception e) {
       //error_message.setVisibility(View.VISIBLE);
       //error_message.setText("Error:" + response + e.getMessage());      
       
        }
    }

    @Override
    public void onFailure(String error) {
     // error_message.setVisibility(View.VISIBLE);
       //error_message.setText(error);      
       // LoaderFrameLayout.setVisibility(View.GONE);  
    }
});  

}



import android.view.WindowManager;

public class SecureActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_secure);
    }
}




*/

