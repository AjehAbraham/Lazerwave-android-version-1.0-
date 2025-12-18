package com.Lazerwave.myApp;


import android.app.Activity;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.content.Context;
import android.content.pm.PackageManager;
import android.Manifest;

public class BiometricAuthenticator {
    private FingerprintManager fingerprintManager;
    private CancellationSignal cancellationSignal;
    private Activity activity;
    private FingerprintManager.AuthenticationCallback authenticationCallback;
    private AuthenticationResultListener listener;

    public interface AuthenticationResultListener {
        void onAuthenticationSucceeded();
        void onAuthenticationFailed();
        void onAuthenticationError(int errorCode, CharSequence errString);
    }

    public BiometricAuthenticator(Activity activity) {
        this.activity = activity;
        fingerprintManager = (FingerprintManager) activity.getSystemService(Context.FINGERPRINT_SERVICE);
        authenticationCallback = new FingerprintAuthenticationCallback();
    }

    public void setAuthenticationResultListener(AuthenticationResultListener listener) {
        this.listener = listener;
    }

    public void authenticate() {
        if (checkPermission() && fingerprintManager.isHardwareDetected() && fingerprintManager.hasEnrolledFingerprints()) {
            cancellationSignal = new CancellationSignal();
            fingerprintManager.authenticate(null, cancellationSignal, 0, authenticationCallback, null);
        }
    }

  /*  private boolean checkPermission() {
        return activity.checkSelfPermission(Manifest.permission.USE_FINGERPRINT) == PackageManager.PERMISSION_GRANTED;
    }*/
    private boolean checkPermission() {
    return activity.checkSelfPermission(Manifest.permission.USE_BIOMETRIC) == PackageManager.PERMISSION_GRANTED;
}

    public void cancelAuthentication() {
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
    }

    private class FingerprintAuthenticationCallback extends FingerprintManager.AuthenticationCallback {
        @Override
        public void onAuthenticationError(int errorCode, CharSequence errString) {
            super.onAuthenticationError(errorCode, errString);
            if (listener != null) {
                listener.onAuthenticationError(errorCode, errString);
            }
        }

        @Override
        public void onAuthenticationHelp(int helpCode, CharSequence helpString) {
            super.onAuthenticationHelp(helpCode, helpString);
        }

        @Override
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult result) {
            super.onAuthenticationSucceeded(result);
            if (listener != null) {
                listener.onAuthenticationSucceeded();
            }
        }

        @Override
        public void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            if (listener != null) {
                listener.onAuthenticationFailed();
            }
        }
    }
}