package com.Lazerwave.myApp;

import android.app.Activity;
import java.io.BufferedReader;
import java.io.OutputStream;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;


public class RequestSender {
    private String baseUrl;
    private String endpoint;
    private String requestType;
    private Map<String, String> params;
    private Activity activity;

    public RequestSender(Activity activity, String baseUrl, String endpoint, String requestType) {
        this.activity = activity;
        this.baseUrl = baseUrl;
        this.endpoint = endpoint;
        this.requestType = requestType;
        this.params = new HashMap<>();
    }

    public void addParam(String key, String value) {
        params.put(key, value);
    }

    public void sendRequest(final RequestCallback callback) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    URL obj = new URL(baseUrl + endpoint);
                    HttpURLConnection con = (HttpURLConnection) obj.openConnection();
                    con.setRequestMethod(requestType);
                    con.setConnectTimeout(10000); 
                    if (requestType.equalsIgnoreCase("POST")) {
                        con.setDoOutput(true);
                        OutputStream os = con.getOutputStream();
                        os.write(getPostDataString(params).getBytes());
                        os.flush();
                        os.close();
                    }
                    int responseCode = con.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                        String inputLine;
                        final StringBuffer response = new StringBuffer();
                        while ((inputLine = in.readLine()) != null) {
                            response.append(inputLine);
                        }
                        in.close();
                        final String responseBody = response.toString().trim();
                        if (responseBody.isEmpty()) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    callback.onFailure("Unable to complete request");
                                }
                            });
                        } else {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    callback.onSuccess(responseBody);
                                }
                            });
                        }
                    } else {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                callback.onFailure("Failed to send request. Server responded with code " + responseCode);
                            }
                        });
                    }
                } catch (final UnknownHostException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure("No Internet connection");
                        }
                    });
                } catch (final SocketTimeoutException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure("Request timed out");
                        }
                    });
                } catch (final ConnectException e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure("Failed to connect to server");
                        }
                    });
                } catch (final Exception e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure("An error occurred: " + e.getMessage());
                        }
                    });
                }
            }
        }).start();
    }

    private String getPostDataString(Map<String, String> params) throws java.io.UnsupportedEncodingException {
        StringBuilder result = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (first)
                first = false;
            else
                result.append("&");
            result.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            result.append("=");
            result.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        return result.toString();
    }

    public interface RequestCallback {
        void onSuccess(String response);
        void onFailure(String error);
    }
}



/*package com.Lazerwave.myApp;

import android.app.Activity;
import java.io.BufferedReader;
import java.io.OutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

public class RequestSender {
    private String baseUrl;
    private String endpoint;
    private String requestType;
    private Map<String, String> params;
    private Activity activity;

    public RequestSender(Activity activity, String baseUrl, String endpoint, String requestType) {
        this.activity = activity;
        this.baseUrl = baseUrl;
        this.endpoint = endpoint;
        this.requestType = requestType;
        this.params = new HashMap<>();
    }

    public void addParam(String key, String value) {
        params.put(key, value);
    }

    public void sendRequest(final RequestCallback callback) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    URL obj = new URL(baseUrl + endpoint);
                    HttpURLConnection con = (HttpURLConnection) obj.openConnection();
                    con.setRequestMethod(requestType);

                    if (requestType.equalsIgnoreCase("POST")) {
                        con.setDoOutput(true);
                        OutputStream os = con.getOutputStream();
                        os.write(getPostDataString(params).getBytes());
                        os.flush();
                        os.close();
                    }

                    int responseCode = con.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                        String inputLine;
                        final StringBuffer response = new StringBuffer();
                        while ((inputLine = in.readLine()) != null) {
                            response.append(inputLine);
                        }
                        in.close();

                        final String responseBody = response.toString().trim();
                        if (responseBody.isEmpty()) {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    callback.onFailure("Unable to complete request");
                                }
                            });
                        } else {
                            activity.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    callback.onSuccess(responseBody);
                                }
                            });
                        }
                    } else {
                        activity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                callback.onFailure("Failed to send request");
                            }
                        });
                    }
                } catch (final Exception e) {
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onFailure(e.getMessage());
                        }
                    });
                }
            }
        }).start();
    }

    private String getPostDataString(Map<String, String> params) throws java.io.UnsupportedEncodingException {
        StringBuilder result = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (first)
                first = false;
            else
                result.append("&");
            result.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            result.append("=");
            result.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        return result.toString();
    }

    public interface RequestCallback {
        void onSuccess(String response);
        void onFailure(String error);
    }
}*/