package com.Lazerwave.myApp;

import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class AutoPasteManager {
    public interface ClipboardCallback {
        void onClipboardChanged(String number);
    }

    private Context context;
    private ClipboardCallback callback;

    public AutoPasteManager(Context context, ClipboardCallback callback) {
        this.context = context;
        this.callback = callback;
    }

    public void MyClipboard() {
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.addPrimaryClipChangedListener(new ClipboardManager.OnPrimaryClipChangedListener() {
            @Override
            public void onPrimaryClipChanged() {
                ClipData clip = clipboard.getPrimaryClip();
                if (clip != null && clip.getItemCount() > 0) {
                    ClipData.Item item = clipboard.getPrimaryClip().getItemAt(0);
                    CharSequence text = item.getText();
                    if (text != null && text.toString().matches("\\d{10}")) {
                        callback.onClipboardChanged(text.toString());
                    }
                }
            }
        });
    }
}