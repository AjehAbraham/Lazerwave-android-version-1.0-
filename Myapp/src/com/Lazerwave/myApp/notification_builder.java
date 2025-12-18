/*package com.LazerWave.myApp;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;




  public class notification_builder extends Service {
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Fetch notifications from server
        fetchNotifications();
        return super.onStartCommand(intent, flags, startId);
    }

    private void fetchNotifications() {
        // Use networking library to fetch notifications
        // Create notification object and send it to user
        sendNotification();
    }

    private void sendNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this);
        builder.setContentTitle("Notification Title");
        builder.setContentText("Notification Text");
        builder.setSmallIcon(R.drawable.ic_launcher);

        Intent intent = new Intent(this, MyActivity.class);
        intent.putExtra("notification_type", "specific_type");
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT);
        builder.setContentIntent(pendingIntent);

        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        notificationManager.notify(1, builder.build());
    }
}*/