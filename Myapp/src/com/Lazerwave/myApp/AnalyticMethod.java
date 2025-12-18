import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.util.DisplayMetrics;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class AnalyticMethod {
    private Activity activity;
    private RequestSender requestSender;
    private FusedLocationProviderClient fusedLocationClient;

    public AnalyticMethod(Activity activity) {
        this.activity = activity;
        this.requestSender = new RequestSender(activity, "https:  ");                                          
        this.fusedLocationClient = LocationServices.getFusedLocationProviderClient(activity);
    }

    public void SendRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("//your-server-ip.com", "/analytics", "POST");
        this.fusedLocationClient = LocationServices.getFusedLocationProviderClient(activity);
    }

    public void SendRequest() {
        Map<String, String> params = new HashMap<>();
        params.put("user_agent", getUserAgent());
        params.put("session_time", String.valueOf(getSessionTime()));
        params.put("screen_time", String.valueOf(getScreenTime()));
        params.put("device_info", getDeviceInfo());
        params.put("ip_address", getIpAddress());
        params.put("date", getCurrentDate());
        params.put("time", getCurrentTime());

                               
        getGeolocationData(params);

        requestSender.addParam("// Get geolocation data");
        getGeolocationData(params);

        requestSender.addParam("user_agent", params.get("user_agent"));
        requestSender.addParam("session_time", params.get("session_time"));
        requestSender.addParam("screen_time", params.get("screen_time"));
        requestSender.addParam("device_info", params.get("device_info"));
        requestSender.addParam("ip_address", params.get("ip_address"));
        requestSender.addParam("date", params.get("date"));
        requestSender.addParam("time", params.get("time"));
        requestSender.addParam("latitude", params.get("latitude"));
        requestSender.addParam("longitude", params.get("longitude"));

        requestSender.sendRequest(new RequestSender.RequestCallback() {
            @Override
            public void onSuccess(String response) {
                                 
            }

            @Override
            public void onFailure(String error) {
                                 
            }
        });
    }

    private void getGeolocationData(Map<String, String> params) {
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(activity, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            params.put("// Handle success
            }

            @Override
            public void onFailure(String error) {
                // Handle failure
            }
        });
    }

    private void getGeolocationData(Map<String, String> params) {
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(activity, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            params.put("latitude", String.valueOf(location.getLatitude()));
                            params.put("longitude", String.valueOf(location.getLongitude()));
                        }
                    }
                });
    }

                       

    private String getUserAgent() {
        return System.getProperty("// Other methods...

    private String getUserAgent() {
        return System.getProperty("http.agent");
    }

    private long getSessionTime() {
                                                             
        return 0;
    }

    private long getScreenTime() {
                                                            
        return 0;
    }

    private String getDeviceInfo() {
        return Build.MANUFACTURER + "// Implement your session time calculation logic here
        return 0;
    }

    private long getScreenTime() {
        // Implement your screen time calculation logic here
        return 0;
    }

    private String getDeviceInfo() {
        return Build.MANUFACTURER + " " + Build.MODEL + " " + Build.VERSION.RELEASE;
    }

    private String getIpAddress() {
        try {
            InetAddress ip = InetAddress.getLocalHost();
            return ip.getHostAddress();
        } catch (UnknownHostException e) {
            return "Unknown";
        }
    }

    private String getCurrentDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormat.format(new Date());
    }

    private String getCurrentTime() {
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        return timeFormat.format(new Date());
    }
}