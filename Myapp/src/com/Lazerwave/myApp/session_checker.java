package com.Lazerwave.myApp;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONObject;
import android.content.Intent;

public class session_checker {
    private Activity activity;

    public session_checker(Activity activity) {
        this.activity = activity;
    }

    public void checkSession() {
        try {
            SharedPreferences UserDetails = activity.getSharedPreferences("Session", Context.MODE_PRIVATE);
            String UserId = UserDetails.getString("UserID", "");
            String SessionID = UserDetails.getString("SessionID", "");
            String Email = UserDetails.getString("Email", "");

            if (SessionID != null && !SessionID.isEmpty() && UserId != null && !UserId.isEmpty()) {
                CryptoManager cryptoManager = new CryptoManager(activity);
                String decryptedData_sessionID = cryptoManager.decrypt(SessionID);
                String decryptedData_Email = cryptoManager.decrypt(Email);
                String decryptedData_UserId = cryptoManager.decrypt(UserId);

                RequestSender requestSender = new RequestSender(activity, "http://localhost:8080", "/v1/auth/check_session.php", "POST");
                requestSender.addParam("email", decryptedData_Email);
                requestSender.addParam("UserID", decryptedData_UserId);
                requestSender.addParam("sessionID", decryptedData_sessionID);
                requestSender.sendRequest(new RequestSender.RequestCallback() {
                    @Override
                    public void onSuccess(String response) {
                        try {
                            JSONObject jsonObjects = new JSONObject(response);
                            // Handle the JSON response
                            int status_message = jsonObjects.getInt("status");
                            if(status_message == 200){
                             //USER SESSION IS VALID   
                                String AcctBal = jsonObjects.getString("Account_balance");
                                String Acct_bal  = cryptoManager.encrypt(AcctBal);
                                SharedPreferences.Editor editor = UserDetails.edit();
                                editor.putString("Acct_bal", Acct_bal);
                                editor.apply();
                            }else{
                                SharedPreferences.Editor editor = UserDetails.edit();
                                editor.clear();
                                editor.apply();
                             Intent intent = new Intent(activity, MainActivity.class);
                             activity.startActivity(intent);
                            }
                        } catch (Exception e) {
                            // Handle the exception
                        }
                    }

                    @Override
                    public void onFailure(String error) {
                        // Handle the failure
                    }
                });
            } else {
                // Handle the case where data in SharedPreferences are empty
            }
        } catch (Exception e) {
            // Handle the exception
        }
    }
}