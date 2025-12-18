package com.Lazerwave.myApp;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.Intent;

public class fetch_user_data {
    private Context context;
    public String Surname, Last_name, First_name, Acct_no, Acct_bal, Country, Email, Gender, SessionID, UserID;
    public String Tel,UserName,Addr,State,TelCode;
    public boolean info = false;
    public boolean More = false;
    public String  Dob,StateOrigin,Occupation,NextKin,MotherName,Relationship,Lga;
            
    
    public fetch_user_data(Context context) {
        this.context = context;
    }

    public void UserData() {
        SharedPreferences User = context.getSharedPreferences("Session", Context.MODE_PRIVATE);
        try {
            CryptoManager cryptoManager = new CryptoManager(context);
            Surname = cryptoManager.decrypt(User.getString("Surname", ""));
            Last_name = cryptoManager.decrypt(User.getString("Last_name", ""));
            First_name = cryptoManager.decrypt(User.getString("First_name", ""));
            Acct_no = cryptoManager.decrypt(User.getString("Acct_no", ""));
            Acct_bal = cryptoManager.decrypt(User.getString("Acct_bal", ""));
            Country = cryptoManager.decrypt(User.getString("Country", ""));
            Email = cryptoManager.decrypt(User.getString("Email", ""));
            Gender = cryptoManager.decrypt(User.getString("Gender", ""));
            SessionID = cryptoManager.decrypt(User.getString("SessionID", "")); 
            UserID = cryptoManager.decrypt(User.getString("UserID", ""));
            
                if(User.contains("Username")){
                 UserName = cryptoManager.decrypt(User.getString("Username", "")); 
            }else{
                 UserName ="";
            }
            if (User.contains("Info") && User.getString("Info", "").equals("true")) {
                  info = true;
                  Tel = cryptoManager.decrypt(User.getString("Tel", ""));
                  Addr = cryptoManager.decrypt(User.getString("Addr", ""));
                  State = cryptoManager.decrypt(User.getString("State", ""));
                
                switch(Country){
                   case "Nigeria":
                     TelCode = "+234 ";
                    break;
                    case "Ghana":
                     TelCode ="+233 ";
                    break;
                    default:
                     TelCode ="+234 ";
                    break;
                    
                }
               Tel = TelCode + Tel;
                
         }else{
             info = false; 
             Tel ="";
             TelCode="";
             Addr ="";
             State ="";
         }
            
            if(User.contains("More") && User.getString("More","").equals("true")){
              More = true;
               Dob = cryptoManager.decrypt(User.getString("Dob", ""));  
               Occupation= cryptoManager.decrypt(User.getString("Occupation", "")); 
               NextKin = cryptoManager.decrypt(User.getString("Next_kin", ""));
               StateOrigin = cryptoManager.decrypt(User.getString("State_origin", ""));
               MotherName = cryptoManager.decrypt(User.getString("Mother_name", ""));
               Relationship = cryptoManager.decrypt(User.getString("Relationship", ""));
               Lga = cryptoManager.decrypt(User.getString("LGA", ""));  
             // CustomToast.show(context,Dob);
            }else{
                More = false;
            }
           // String Stain = User.getString("Occupation","");
          //  CustomToast.show(context,Stain);
            
        } catch (Exception e) {
            //DECRYPTION FAILED LOG USER OUT TO AVOID CRASHING APP//
           // SharedPreferences.Editor editor = User.edit();
          //  editor.clear();
            //editor.apply();
           // Intent intent = new Intent(context,MainActivity.class);
           // startActivity(intent);
          //  CustomToast.show(context, e.getMessage());
        }
    }
}