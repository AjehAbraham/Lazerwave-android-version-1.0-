package com.Lazerwave.myApp;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import org.json.JSONObject;
import org.json.JSONArray;
import android.content.Intent;
import android.content.Context;


import android.os.Handler;
import android.os.Looper;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class NotificationService extends Service {
    private static final String CHANNEL_ID = "NotificationChannel";

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, notificationIntent, PendingIntent.FLAG_IMMUTABLE);
        Notification notification = new Notification.Builder(this, CHANNEL_ID)
                .setContentTitle("Notification Service")
                .setContentText("Service is running")
                .setSmallIcon(R.drawable.ic_launcher)
                .setContentIntent(pendingIntent)
                .build();
        startForeground(1, notification);

        // Fetch notifications from database here
        fetchNotifications();

        return super.onStartCommand(intent, flags, startId);
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel serviceChannel = new NotificationChannel(
                    CHANNEL_ID,
                    "Notification Channel",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            manager.createNotificationChannel(serviceChannel);
        }
    }
 
    private String Type,ID;
   /* private void fetchNotifications() {
     fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;
    
    //RequestSender requestSender = new RequestSender(this, "http://localhost:8080", "/v1/Info/notification_update.php", "POST");
    RequestSender requestSender = new RequestSender((Activity) this, "http://localhost:8080", "/v1/Info/notification_update.php", "POST");
    requestSender.addParam("sessionID", SessionID);
    requestSender.addParam("userID", UserID);
    requestSender.sendRequest(new RequestSender.RequestCallback() {
    @Override
    public void onSuccess(String response) {
     
        try {
          JSONObject jsonObjects = new JSONObject(response);
            if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")){
                JSONArray  jsonArray = jsonObjects.getJSONArray("data");
                
                for(int i = 0; i < jsonArray.length(); i++){
                JSONObject  jsonObject = jsonArray.getJSONObject(i);
                Type = jsonObject.getString("Type");
                ID = jsonObject.getString("id");   
                String Title = jsonObject.getString("Type");
                String Amount = "₦" + jsonObject.getString("Amount");
                String Message = jsonObject.getString("Message");
                    
                switch(Title.toUpperCase()){
                 case "money request":
                  Title = Amount + " Incoming " + Title;
                  break;
                  case "transfer":
                 Title = "Incoming " + Title + " of " + Amount + " is Successful";
                    break;
                    default:
                    Title = Amount + " " + Title;
                }    
                    
              sendNotification(Title,Message);     
                    
                }
                

            }/*else if(jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("100")){
                       SharedPreferences User = getSharedPreferences("Session",MODE_PRIVATE);
                        SharedPreferences.Editor editor = User.edit();
                        editor.clear();
                        editor.commit();
                        Intent intent = new Intent(view_transaction.this, MainActivity.class);
                        startActivity(intent);   
                
            }else{}*/

     /*   } catch (Exception e) {}
    }

    @Override
    public void onFailure(String error) {}
});   
    }*/
private void fetchNotifications() {
    fetch_user_data FetchUserData = new fetch_user_data(this);
    FetchUserData.UserData();
    String SessionID = FetchUserData.SessionID;
    String UserID = FetchUserData.UserID;

    new Thread(new Runnable() {
        @Override
        public void run() {
            try {
                URL url = new URL("http://localhost:8080/v1/Info/notification_update.php");                                                       
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);

                String postData = "sessionID=" + URLEncoder.encode(SessionID, "UTF-8") +
                        "&userID=" + URLEncoder.encode(UserID, "UTF-8");

                OutputStream os = conn.getOutputStream();
                os.write(postData.getBytes());
                os.flush();
                os.close();

                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    String inputLine;
                    StringBuffer response = new StringBuffer();
                    while ((inputLine = in.readLine()) != null) {
                        response.append(inputLine);
                    }
                    in.close();

                    final String responseBody = response.toString().trim();

                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                JSONObject jsonObjects = new JSONObject(responseBody);
                                if (jsonObjects.has("status_code") && jsonObjects.getString("status_code").equals("200")) {
                                    JSONArray jsonArray = jsonObjects.getJSONArray("data");
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                                        Type = jsonObject.getString("Type");
                                        ID = jsonObject.getString("id");
                                        String Title = jsonObject.getString("Type");
                                        String Amount = "₦" + jsonObject.getString("Amount");
                                        String Message = jsonObject.getString("Message");
                                        switch (Title.toUpperCase()) {
                                            case "money request":
                                                Title = Amount + " Incoming " + Title;
                                                break;
                                            case "transfer":
                                                Title = "Incoming " + Title + " of " + Amount + " is Successful";
                                                break;
                                            default:
                                                Title = Amount + " " + Title;
                                        }
                                        sendNotification(Title, Message);
                                    }
                                }
                            } catch (Exception e) {
                            }
                        }
                    });
                }
            } catch (Exception e) {
            }
        }
    }).start();
}
    
    
    /*private void sendNotification(String title, String message) {
        Notification notification = new Notification.Builder(this, CHANNEL_ID)
                .setContentTitle(title)
                .setContentText(message)
                .setSmallIcon(R.drawable.ic_launcher)
                .build();
        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.notify(2, notification);
    }
    */
    private int notificationId = 0;
private void sendNotification(String title, String message) {
    Intent notificationIntent = new Intent(this, view_notification.class);
    notificationIntent.putExtra("id", ID);
    notificationIntent.putExtra("type", Type);
    PendingIntent pendingIntent = PendingIntent.getActivity(this, notificationId, notificationIntent, PendingIntent.FLAG_IMMUTABLE);
    Notification notification = new Notification.Builder(this, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(R.drawable.ic_launcher)
            .setContentIntent(pendingIntent)
            .build();
    NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
    notificationManager.notify(notificationId++, notification);
}
   
    
}