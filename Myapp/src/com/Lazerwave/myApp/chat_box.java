package com.Lazerwave.myApp;

import android.app.Activity;
import android.app.ActionBar;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.Layout;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.view.Gravity;
import android.view.ViewGroup;
import android.content.ActivityNotFoundException;
import android.os.Handler;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import android.content.ContentValues;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;
import java.util.UUID;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.media.MediaPlayer;
import java.io.IOException;
import android.view.MotionEvent;
import android.os.ParcelFileDescriptor;


import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import android.content.pm.PackageManager;
import android.Manifest;
import android.os.Handler;
import android.os.Looper;


public class chat_box extends Activity {
    private Button button;
    private TextView textView;
    private TextView welcomeMessage;
    private ImageView profileIcon;
    private TextView transaction_btn;
    private static final int REQUEST_CODE = 1;
    private static final int REQUEST_CODE_PDF = 2;
     private LinearLayout parent_layout;
    private MediaPlayer mediaPlayer;
    private static final int REQUEST_RECORD_AUDIO_PERMISSION = 1;
     private AudioRecorder audioRecorder ;
    
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.chat_box);

        //HIDE ACTION BAR AND ADD STATUS BAR COLOR//
        ActionBar actionBar = getActionBar();
        actionBar.hide();
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.navy_blue));

        ImageView close_image = findViewById(R.id.close_image);
        close_image.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);

        close_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        TextView info_important = findViewById(R.id.info_important);
        Bitmap bitmaps = BitmapFactory.decodeResource(getResources(), R.drawable.info_logo);
        Bitmap scaledBitmaps = Bitmap.createScaledBitmap(bitmaps, dpToPx(22), dpToPx(22), false);
        Drawable drawables = new BitmapDrawable(getResources(), scaledBitmaps);
        info_important.setCompoundDrawablesWithIntrinsicBounds(drawables, null, null, null);

        ImageView message_status = findViewById(R.id.message_status);
        message_status.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);

        ImageView send_btn = findViewById(R.id.send_btn);
        ImageView mic_btn = findViewById(R.id.mic_btn);
        EditText editText = findViewById(R.id.editText);

        mic_btn.setVisibility(View.VISIBLE);
        
              audioRecorder = new AudioRecorder(this);
             parent_layout = findViewById(R.id.parent_layout);



                mic_btn.setOnTouchListener(new View.OnTouchListener() {
    @Override
    public boolean onTouch(View v, MotionEvent event) {
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, REQUEST_RECORD_AUDIO_PERMISSION);
            return true; // or return false, depending on your requirements
        } else {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                if (!audioRecorder.isCurrentlyRecording()) {
                    audioRecorder.startRecording();
                }
            } else if (event.getAction() == MotionEvent.ACTION_UP) {
                if (audioRecorder.isCurrentlyRecording()) {
                    audioRecorder.stopRecording(parent_layout);
                }
            }
            return true;
        }
    }
});
   
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().trim().isEmpty()) {
            send_btn.setVisibility(View.VISIBLE);
            mic_btn.setVisibility(View.GONE);
              } else {
             send_btn.setVisibility(View.GONE);
            mic_btn.setVisibility(View.VISIBLE);
               }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });


        
        FrameLayout imageViewer = findViewById(R.id.imageViewer);
        ImageView close_view = findViewById(R.id.close_view);
        ImageView imageViewInXml = findViewById(R.id.image_view);
         ImageView viewImage = findViewById(R.id.viewImage);
        ImageView downloadButton = findViewById(R.id.download_button);
        
        close_view.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View V) {
        imageViewer.setVisibility(View.GONE);
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
    requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, 1);
}
    }
        });


        
        ImageView select_1 = findViewById(R.id.select_1);
        select_1.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);
        

        
        
ImageView select_2 = findViewById(R.id.select_2);
select_2.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);

ImageView select_3 = findViewById(R.id.select_3);
select_3.setColorFilter(Color.parseColor("#02133C"), PorterDuff.Mode.SRC_IN);

//LinearLayout parent_layout = findViewById(R.id.parent_layout);

send_btn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        String text = editText.getText().toString();
        if (!text.isEmpty()) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(editText.getWindowToken(), 0);

            LinearLayout childLayout = new LinearLayout(chat_box.this);
            childLayout.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            childLayout.setLayoutParams(layoutParams);
            int paddingTop = (int) TypedValue.applyDimension(
                    TypedValue.COMPLEX_UNIT_DIP,
                    10,
                    getResources().getDisplayMetrics()
            );
            childLayout.setPadding(0, paddingTop, 0, 0);

           
                TextView textView = new TextView(chat_box.this);
            String urlPattern = "(https?://\\S+|www\\.\\S+|\\S+\\.com)";
Pattern pattern = Pattern.compile(urlPattern);
Matcher matcher = pattern.matcher(text);
SpannableString spannableString = new SpannableString(text);
while (matcher.find()) {
    String link = matcher.group();
    spannableString.setSpan(new URLSpan(link), matcher.start(), matcher.end(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
}
textView.setText(spannableString);
textView.setMovementMethod(LinkMovementMethod.getInstance());
textView.setBackgroundResource(R.drawable.chat_border_me);
textView.setPadding(paddingTop, paddingTop, paddingTop, paddingTop);
LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.WRAP_CONTENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
);
textViewParams.gravity = Gravity.RIGHT;
textView.setLayoutParams(textViewParams);
textView.setBreakStrategy(Layout.BREAK_STRATEGY_HIGH_QUALITY);
textView.setMaxWidth((int) TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        250,
        getResources().getDisplayMetrics()
));

            ImageView imageView = new ImageView(chat_box.this);
            imageView.setImageResource(R.drawable.message_sent);
            int sizes = (int) TypedValue.applyDimension(
                    TypedValue.COMPLEX_UNIT_DIP,
                    20,
                    getResources().getDisplayMetrics()
            );
            LinearLayout.LayoutParams layoutParamss = new LinearLayout.LayoutParams(sizes, sizes);
            layoutParamss.gravity = Gravity.RIGHT;
            imageView.setLayoutParams(layoutParamss);
            childLayout.setGravity(Gravity.RIGHT);
            childLayout.addView(textView);
            childLayout.addView(imageView);
            parent_layout.addView(childLayout);

            // Generate random data
            String userId = String.valueOf(new Random().nextInt(1000));
            String chatId = String.valueOf(new Random().nextInt(1000));
            String messageId = String.valueOf(new Random().nextInt(1000));
            String senderId = String.valueOf(new Random().nextInt(1000));
            String receiverId = String.valueOf(new Random().nextInt(1000));
            String timestamp = String.valueOf(System.currentTimeMillis());
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
            String messageStatus = getRandomMessageStatus();

            // Save to SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("chat_cache", MODE_PRIVATE);
            int size = sharedPreferences.getInt("chat_size", 0);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("chat_message_" + size, text);
            editor.putString("chat_message_type_" + size, "Text");
            editor.putString("chat_user_id_" + size, userId);
            editor.putString("chat_chat_id_" + size, chatId);
            editor.putString("chat_message_id_" + size, messageId);
            editor.putString("chat_sender_id_" + size, senderId);
            editor.putString("chat_receiver_id_" + size, receiverId);
            editor.putString("chat_timestamp_" + size, timestamp);
            editor.putString("chat_date_" + size, date);
            editor.putString("chat_time_" + size, time);
            editor.putString("chat_message_status_" + size, messageStatus);
            editor.putInt("chat_size", size + 1);
            editor.apply();

          editText.setText("");
          imageView.setFocusable(true);
          imageView.setFocusableInTouchMode(true);
           imageView.requestFocus();
}
}

});
        
     // Retrieve data from SharedPreferences
SharedPreferences sharedPreferences = getSharedPreferences("chat_cache", MODE_PRIVATE);
int chatSize = sharedPreferences.getInt("chat_size", 0);

//LinearLayout parent_layout = findViewById(R.id.parent_layout);

for (int i = 0; i < chatSize; i++) {
    String message = sharedPreferences.getString("chat_message_" + i, "");
    String messageType = sharedPreferences.getString("chat_message_type_" + i, "");
    String messageStatus = sharedPreferences.getString("chat_message_status_" + i, "");

    LinearLayout childLayout = new LinearLayout(chat_box.this);
    childLayout.setOrientation(LinearLayout.VERTICAL);
    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
    );
    childLayout.setLayoutParams(layoutParams);
    int paddingTop = (int) TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            10,
            getResources().getDisplayMetrics()
    );
    childLayout.setPadding(0, paddingTop, 0, 0);

    if (messageType.equals("Text")) {
                        TextView textView = new TextView(chat_box.this);
            String urlPattern = "(https?://\\S+|www\\.\\S+|\\S+\\.com)";
Pattern pattern = Pattern.compile(urlPattern);
Matcher matcher = pattern.matcher(message);
SpannableString spannableString = new SpannableString(message);
while (matcher.find()) {
    String link = matcher.group();
    spannableString.setSpan(new URLSpan(link), matcher.start(), matcher.end(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
}
textView.setText(spannableString);
textView.setMovementMethod(LinkMovementMethod.getInstance());
textView.setBackgroundResource(R.drawable.chat_border_me);
textView.setPadding(paddingTop, paddingTop, paddingTop, paddingTop);
LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.WRAP_CONTENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
);
textViewParams.gravity = Gravity.RIGHT;
textView.setLayoutParams(textViewParams);
textView.setBreakStrategy(Layout.BREAK_STRATEGY_HIGH_QUALITY);
textView.setMaxWidth((int) TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        250,
        getResources().getDisplayMetrics()
));

        
        childLayout.addView(textView);
    }else if (messageType.equals("Image")) {
    ImageView imageView = new ImageView(chat_box.this);
    imageView.setImageURI(Uri.fromFile(new File(message)));
    LinearLayout.LayoutParams imageViewParams = new LinearLayout.LayoutParams(
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 150, getResources().getDisplayMetrics()),
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 200, getResources().getDisplayMetrics())
         );
             imageViewParams.setMargins(
    0,
    0,
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics()),
    0
);
     imageView.setLayoutParams(imageViewParams);
    imageViewParams.gravity = Gravity.RIGHT;
    imageView.setLayoutParams(imageViewParams);
    imageViewInXml.setImageURI(Uri.fromFile(new File(message)));
    
  imageView.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        imageViewInXml.setImageURI(Uri.fromFile(new File(message)));
        imageViewer.setVisibility(View.VISIBLE);
        downloadButton.setTag(message);
    }
});

            downloadButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        final String currentImagePath = (String) v.getTag();  
   
         String filename = "image_ " + UUID.randomUUID().toString().substring(0, 12) + ".jpg";
         copyFileFromAppStorage(currentImagePath, filename);
    }
       });

    
    childLayout.addView(imageView);

}else if (messageType.equals("Pdf")) {
    LinearLayout pdfLayout = new LinearLayout(chat_box.this);
    pdfLayout.setOrientation(LinearLayout.VERTICAL);
    LinearLayout.LayoutParams pdfLayoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
    );
    pdfLayoutParams.gravity = Gravity.RIGHT;
    pdfLayout.setLayoutParams(pdfLayoutParams);

    TextView pdfTextView = new TextView(chat_box.this);
    pdfTextView.setText("PDF: " + new File(message).getName());
    LinearLayout.LayoutParams pdfTextViewParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
    );
    pdfTextViewParams.gravity = Gravity.RIGHT;
    pdfTextView.setLayoutParams(pdfTextViewParams);

    pdfLayout.addView(pdfTextView);

    ImageView openPdfButton = new ImageView(chat_box.this);
    openPdfButton.setImageResource(R.drawable.pdf_logo); 
    openPdfButton.setColorFilter(Color.parseColor("#FF0000"),PorterDuff.Mode.SRC_IN);
  
    LinearLayout.LayoutParams openPdfButtonParams = new LinearLayout.LayoutParams(
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 40, getResources().getDisplayMetrics()),
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 40, getResources().getDisplayMetrics())
    );
    openPdfButtonParams.gravity = Gravity.RIGHT;
    openPdfButton.setLayoutParams(openPdfButtonParams);

    pdfLayout.addView(openPdfButton);
     parent_layout.addView(pdfLayout);

    openPdfButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
       
            ContentValues contentValues = new ContentValues();
        String pdfFileName = "Message_" + UUID.randomUUID().toString().substring(0, 12) + ".pdf";
         
contentValues.put(MediaStore.Downloads.DISPLAY_NAME, pdfFileName);
contentValues.put(MediaStore.Downloads.MIME_TYPE, "application/pdf");
contentValues.put(MediaStore.Downloads.IS_PENDING, 1);

Uri collection = MediaStore.Downloads.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY);
Uri itemUri = getContentResolver().insert(collection, contentValues);

try {
    ParcelFileDescriptor pdfFile = getContentResolver().openFileDescriptor(itemUri, "w");
    FileOutputStream out = new FileOutputStream(pdfFile.getFileDescriptor());

    // Assuming 'message' is the path to the PDF file in your app's external storage
    File sourceFile = new File(message);
    FileInputStream in = new FileInputStream(sourceFile);
    byte[] buffer = new byte[1024];
    int read;
    while ((read = in.read(buffer)) != -1) {
        out.write(buffer, 0, read);
    }
    in.close();
    out.close();
    pdfFile.close();

    contentValues.clear();
    contentValues.put(MediaStore.Downloads.IS_PENDING, 0);
    getContentResolver().update(itemUri, contentValues, null, null);

    Intent intent = new Intent(Intent.ACTION_VIEW);
    intent.setDataAndType(itemUri, "application/pdf");
    intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY | Intent.FLAG_GRANT_READ_URI_PERMISSION);
    startActivity(intent);
} catch (Exception e) {
    CustomToast.show(chat_box.this, "Error opening PDF file");
}
    }
});
    
}else if(messageType.equals("Audio")){
    
       String audioFilePath = sharedPreferences.getString("chat_message_" + i, "");
       addAudioToLayout(audioFilePath);
    
    
}
    
    ImageView message_status_image = new ImageView(chat_box.this);
    if (messageStatus.equals("Sent")) {
        message_status_image.setImageResource(R.drawable.message_sent);
    } else if (messageStatus.equals("Delivered")) {
        message_status_image.setImageResource(R.drawable.message_delivered);
    } else if (messageStatus.equals("Read")) {
        message_status_image.setImageResource(R.drawable.message_delivered);
        message_status_image.setColorFilter(Color.parseColor("#008000"),PorterDuff.Mode.SRC_IN);
    }
    LinearLayout.LayoutParams message_status_imageParams = new LinearLayout.LayoutParams(
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()),
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics())
    );
    message_status_imageParams.gravity = Gravity.RIGHT;
    message_status_image.setLayoutParams(message_status_imageParams);
    childLayout.addView(message_status_image);

           parent_layout.addView(childLayout);
          message_status_image.setFocusable(true);
          message_status_image.setFocusableInTouchMode(true);
           message_status_image.requestFocus();
}   
    
        
      ImageView pdf_btn = findViewById(R.id.select_3);
       pdf_btn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        selectPdf();
    }
});
        
        select_1.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        selectImage();
    }
});

        
//END OF ONCREATE FUNCTION//
    }
    
private void selectPdf() {
    Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
    intent.setType("application/pdf");
    startActivityForResult(intent, REQUEST_CODE_PDF);
}
    
    
          private void selectImage() {
Intent intent = new Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
intent.setType("image/*");
startActivityForResult(intent, REQUEST_CODE);
}
    

@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    super.onActivityResult(requestCode, resultCode, data);
    if (requestCode == REQUEST_CODE_PDF && resultCode == RESULT_OK && data != null) {
        Uri selectedPdfUri = data.getData();
        try {
            /*String filename = "Pdf_" + UUID.randomUUID().toString().substring(0, 12) + ".pdf";
            File directory = getExternalFilesDir(null);
            File file = new File(directory, filename);
            InputStream inputStream = getContentResolver().openInputStream(selectedPdfUri);
            FileOutputStream outputStream = new FileOutputStream(file);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            inputStream.close();
            outputStream.close();
            String pdfPath = file.getAbsolutePath();
          */
             String filename = "Pdf_" + UUID.randomUUID().toString().substring(0, 12) + ".pdf";
             File directory = new File(getFilesDir(), "Chat_Media/Pdf_Media");
             if (!directory.exists()) {
              directory.mkdirs();
              }
             File file = new File(directory, filename);
             try (InputStream inputStream = getContentResolver().openInputStream(selectedPdfUri);
              FileOutputStream outputStream = new FileOutputStream(file)) {
             byte[] buffer = new byte[1024];
              int length;
              while ((length = inputStream.read(buffer)) > 0) {
              outputStream.write(buffer, 0, length);
               }
              } catch (IOException e) {
               e.printStackTrace();
                 }
               String pdfPath = file.getAbsolutePath();
            
            
            // Generate random data
            String userId = String.valueOf(new Random().nextInt(1000));
            String chatId = String.valueOf(new Random().nextInt(1000));
            String messageId = String.valueOf(new Random().nextInt(1000));
            String senderId = String.valueOf(new Random().nextInt(1000));
            String receiverId = String.valueOf(new Random().nextInt(1000));
            String timestamp = String.valueOf(System.currentTimeMillis());
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
            String messageStatus = getRandomMessageStatus();

            // Save to SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("chat_cache", MODE_PRIVATE);
            int size = sharedPreferences.getInt("chat_size", 0);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("chat_message_" + size, pdfPath);
            editor.putString("chat_message_type_" + size, "Pdf");
            editor.putString("chat_user_id_" + size, userId);
            editor.putString("chat_chat_id_" + size, chatId);
            editor.putString("chat_message_id_" + size, messageId);
            editor.putString("chat_sender_id_" + size, senderId);
            editor.putString("chat_receiver_id_" + size, receiverId);
            editor.putString("chat_timestamp_" + size, timestamp);
            editor.putString("chat_date_" + size, date);
            editor.putString("chat_time_" + size, time);
            editor.putString("chat_message_status_" + size, messageStatus);
            editor.putInt("chat_size", size + 1);
            editor.apply();

          
            LinearLayout pdfContainer = new LinearLayout(chat_box.this);
pdfContainer.setOrientation(LinearLayout.VERTICAL);
pdfContainer.setGravity(Gravity.RIGHT);

TextView pdfTextView = new TextView(chat_box.this);
pdfTextView.setText("PDF: " + new File(pdfPath).getName());
LinearLayout.LayoutParams pdfTextViewParams = new LinearLayout.LayoutParams(
    LinearLayout.LayoutParams.WRAP_CONTENT,
    LinearLayout.LayoutParams.WRAP_CONTENT
);
pdfTextViewParams.gravity = Gravity.RIGHT;
pdfTextView.setLayoutParams(pdfTextViewParams);

ImageView openPdfButton = new ImageView(chat_box.this);
openPdfButton.setImageResource(R.drawable.pdf_logo);
openPdfButton.setColorFilter(Color.parseColor("#FF0000"), PorterDuff.Mode.SRC_IN);
LinearLayout.LayoutParams openPdfButtonParams = new LinearLayout.LayoutParams(
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 40, getResources().getDisplayMetrics()),
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 40, getResources().getDisplayMetrics())
);
openPdfButtonParams.gravity = Gravity.RIGHT;
openPdfButton.setLayoutParams(openPdfButtonParams);

 openPdfButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
                    ContentValues contentValues = new ContentValues();
       String pdfFileName = "Message_" + UUID.randomUUID().toString().substring(0, 12) + ".pdf";
         
contentValues.put(MediaStore.Downloads.DISPLAY_NAME, pdfFileName);
contentValues.put(MediaStore.Downloads.MIME_TYPE, "application/pdf");
contentValues.put(MediaStore.Downloads.IS_PENDING, 1);

Uri collection = MediaStore.Downloads.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY);
Uri itemUri = getContentResolver().insert(collection, contentValues);

try {
    ParcelFileDescriptor pdfFile = getContentResolver().openFileDescriptor(itemUri, "w");
    FileOutputStream out = new FileOutputStream(pdfFile.getFileDescriptor());

    // Assuming 'message' is the path to the PDF file in your app's external storage
    File sourceFile = new File(pdfPath);
    FileInputStream in = new FileInputStream(sourceFile);
    byte[] buffer = new byte[1024];
    int read;
    while ((read = in.read(buffer)) != -1) {
        out.write(buffer, 0, read);
    }
    in.close();
    out.close();
    pdfFile.close();

    contentValues.clear();
    contentValues.put(MediaStore.Downloads.IS_PENDING, 0);
    getContentResolver().update(itemUri, contentValues, null, null);

    Intent intent = new Intent(Intent.ACTION_VIEW);
    intent.setDataAndType(itemUri, "application/pdf");
    intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY | Intent.FLAG_GRANT_READ_URI_PERMISSION);
    startActivity(intent);
} catch (Exception e) {
    CustomToast.show(chat_box.this, "Error opening PDF file");
}
    }
});

pdfContainer.addView(pdfTextView);
pdfContainer.addView(openPdfButton);

LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(
    LinearLayout.LayoutParams.WRAP_CONTENT,
    LinearLayout.LayoutParams.WRAP_CONTENT
);
containerParams.gravity = Gravity.RIGHT;
pdfContainer.setLayoutParams(containerParams);

         ImageView statusView = new ImageView(chat_box.this);
            if (messageStatus.equals("Sent")) {
                statusView.setImageResource(R.drawable.message_sent);
            } else if (messageStatus.equals("Delivered")) {
                statusView.setImageResource(R.drawable.message_delivered);
            } else if (messageStatus.equals("Read")) {
                statusView.setImageResource(R.drawable.message_delivered);
               statusView.setColorFilter(Color.parseColor("#008000"),PorterDuff.Mode.SRC_IN);
   
            }
            
            LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()),
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics())
);
statusParams.gravity = Gravity.RIGHT;
statusParams.setMargins(0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, -3, getResources().getDisplayMetrics()), 
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics()), 0);
statusView.setLayoutParams(statusParams);
               
          
     pdfContainer.addView(statusView);            
  parent_layout.addView(pdfContainer);
    //LinearLayout parent_layout = findViewById(R.id.parent_layout);
//   parent_layout.addView(childLayout);
       statusView.setFocusable(true);
          statusView.setFocusableInTouchMode(true);
           statusView.requestFocus();      
            
            
} catch (Exception e) {
    CustomToast.show(chat_box.this, "PdfSelection: Error saving pdf");
}
}else if (requestCode == REQUEST_CODE && resultCode == RESULT_OK && data != null) {
        Uri selectedImageUri = data.getData();
        try {
           /* Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImageUri);
            String filename = "Image_" + UUID.randomUUID().toString().substring(0, 12) + ".jpg";
            File directory = getExternalFilesDir(null);
            File file = new File(directory, filename);
            FileOutputStream out = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out);
            out.flush();
            out.close();
            String imagePath = file.getAbsolutePath();
              */
             Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImageUri);
             String filename = "Image_" + UUID.randomUUID().toString().substring(0, 12) + ".jpg";
             File directory = new File(getFilesDir(), "Chat_Media/Image_Media");
             if (!directory.exists()) {
             directory.mkdirs();
             } 
             File file = new File(directory, filename);
             FileOutputStream out = new FileOutputStream(file);
             bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out);
             out.flush();
             out.close();
             String imagePath = file.getAbsolutePath();
            // Generate random data
String userId = String.valueOf(new Random().nextInt(1000));
String chatId = String.valueOf(new Random().nextInt(1000));
String messageId = String.valueOf(new Random().nextInt(1000));
String senderId = String.valueOf(new Random().nextInt(1000));
String receiverId = String.valueOf(new Random().nextInt(1000));
String timestamp = String.valueOf(System.currentTimeMillis());
String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
String messageStatus = getRandomMessageStatus();

// Save to SharedPreferences
SharedPreferences sharedPreferences = getSharedPreferences("chat_cache", MODE_PRIVATE);
int size = sharedPreferences.getInt("chat_size", 0);
SharedPreferences.Editor editor = sharedPreferences.edit();
editor.putString("chat_message_" + size, imagePath);
editor.putString("chat_message_type_" + size, "Image");
editor.putString("chat_user_id_" + size, userId);
editor.putString("chat_chat_id_" + size, chatId);
editor.putString("chat_message_id_" + size, messageId);
editor.putString("chat_sender_id_" + size, senderId);
editor.putString("chat_receiver_id_" + size, receiverId);
editor.putString("chat_timestamp_" + size, timestamp);
editor.putString("chat_date_" + size, date);
editor.putString("chat_time_" + size, time);
editor.putString("chat_message_status_" + size, messageStatus);
editor.putInt("chat_size", size + 1);
editor.apply();
         LinearLayout childLayout = new LinearLayout(chat_box.this);
    childLayout.setOrientation(LinearLayout.VERTICAL);
    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
    );    
childLayout.setLayoutParams(layoutParams);
int paddingTop = (int) TypedValue.applyDimension(
    TypedValue.COMPLEX_UNIT_DIP, 
    10, 
    getResources().getDisplayMetrics()
);
childLayout.setPadding(0, paddingTop, 0, 0);

ImageView imageView = new ImageView(chat_box.this);
imageView.setImageURI(Uri.fromFile(new File(imagePath)));

LinearLayout.LayoutParams imageViewParams = new LinearLayout.LayoutParams(
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 150, getResources().getDisplayMetrics()),
    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 200, getResources().getDisplayMetrics())
);
imageViewParams.gravity = Gravity.RIGHT;
imageView.setLayoutParams(imageViewParams);

LinearLayout.LayoutParams message_status_imageParams = new LinearLayout.LayoutParams(
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()),
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics())
    );
message_status_imageParams.gravity = Gravity.RIGHT;
message_status_imageParams.setMargins(0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, -3, getResources().getDisplayMetrics()), 
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics()), 0);
     
ImageView statusView = new ImageView(chat_box.this);
if (messageStatus.equals("Sent")) {
    statusView.setImageResource(R.drawable.message_sent);
} else if (messageStatus.equals("Delivered")) {
    statusView.setImageResource(R.drawable.message_delivered);
} else if (messageStatus.equals("Read")) {
    statusView.setImageResource(R.drawable.message_delivered);
  statusView.setColorFilter(Color.parseColor("#008000"),PorterDuff.Mode.SRC_IN);
    
}
  statusView.setLayoutParams(message_status_imageParams);

LinearLayout imageContainer = new LinearLayout(chat_box.this);
imageContainer.setOrientation(LinearLayout.VERTICAL);
imageContainer.setGravity(Gravity.RIGHT);
imageContainer.addView(imageView);
imageContainer.addView(statusView);

LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(
    LinearLayout.LayoutParams.WRAP_CONTENT,
    LinearLayout.LayoutParams.WRAP_CONTENT
);
containerParams.gravity = Gravity.RIGHT;
imageContainer.setLayoutParams(containerParams);

childLayout.addView(imageContainer);
            LinearLayout parent_layout = findViewById(R.id.parent_layout);

        parent_layout.addView(childLayout);
        imageView.setFocusable(true);
          imageView.setFocusableInTouchMode(true);
           imageView.requestFocus();    
            
        } catch (IOException e) {
            CustomToast.show(chat_box.this, "ImageSelection: Error saving image");
        }
    }
    
    
}
    
    
    //RETRIVING AUDIO //
    
   
    @Override
public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    if (requestCode == REQUEST_RECORD_AUDIO_PERMISSION) {
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // Permission granted
        } else {
            // Permission denied
            CustomToast.show(chat_box.this, "Audio permission not granted");
        }
    }
}   
   
private void addAudioToLayout(String audioFilePath) {
    LinearLayout audioLayout = new LinearLayout(this);
LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dpToPx(150, this), LinearLayout.LayoutParams.WRAP_CONTENT);
layoutParams.setMargins(0, dpToPx(5, this), dpToPx(5, this), 0);
layoutParams.gravity = Gravity.RIGHT;
audioLayout.setLayoutParams(layoutParams);
audioLayout.setOrientation(LinearLayout.VERTICAL);
audioLayout.setBackgroundColor(getResources().getColor(R.color.navy_blue));
audioLayout.setPadding(dpToPx(10, this), dpToPx(10, this), dpToPx(10, this), dpToPx(10, this));

LinearLayout horizontalLayout = new LinearLayout(this);
horizontalLayout.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
horizontalLayout.setOrientation(LinearLayout.HORIZONTAL);

ImageView playButton = new ImageView(this);
LinearLayout.LayoutParams playButtonParams = new LinearLayout.LayoutParams(dpToPx(25, this), dpToPx(25, this));
playButton.setLayoutParams(playButtonParams);
playButton.setImageResource(R.drawable.play_logo);
    
/*playButton.setOnClickListener(new View.OnClickListener() {
   @Override
    public void onClick(View v) {
        playAudio(audioFilePath, playButton);
    }
});*/
    
    
TextView durationTextView = new TextView(this);
LinearLayout.LayoutParams durationTextViewParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
durationTextViewParams.setMargins(dpToPx(5, this), 0, 0, 0);
durationTextView.setLayoutParams(durationTextViewParams);
durationTextView.setText("0:00  ||  " + getDuration(audioFilePath));

ImageView waveImageView = new ImageView(this);
LinearLayout.LayoutParams waveImageViewParams = new LinearLayout.LayoutParams(dpToPx(25, this), dpToPx(25, this));
waveImageView.setLayoutParams(waveImageViewParams);
waveImageView.setImageResource(R.drawable.graphic_wave);

horizontalLayout.addView(playButton);
horizontalLayout.addView(durationTextView);
horizontalLayout.addView(getSpaceView(this));
horizontalLayout.addView(waveImageView);

    LinearLayout.LayoutParams message_status_imageParams = new LinearLayout.LayoutParams(
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics()),
            (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics())
    );
message_status_imageParams.gravity = Gravity.RIGHT;
message_status_imageParams.setMargins(0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, -3, getResources().getDisplayMetrics()), 
                        (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 5, getResources().getDisplayMetrics()), 0);
  

    final String currentAudioFilePath = audioFilePath;
final TextView currentDurationTextView = durationTextView;

playButton.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        playAudio(currentAudioFilePath, playButton, currentDurationTextView);
    }
});
    
audioLayout.addView(horizontalLayout);
parent_layout.addView(audioLayout);
    
}
    private View getSpaceView(Context context) {
    View view = new View(context);
    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
    view.setLayoutParams(params);
    return view;
}

private int dpToPx(int dp, Context context) {
    return (int) (dp * context.getResources().getDisplayMetrics().density);
}
    
private void playAudio(final String audioFilePath, final ImageView playButton, final TextView durationTextView) {
    final Handler handler = new Handler(Looper.getMainLooper());
    if (mediaPlayer == null) {
        mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(audioFilePath);
            mediaPlayer.prepare();
            mediaPlayer.start();
            playButton.setImageResource(R.drawable.pause_logo);
            handler.post(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                        int currentPosition = mediaPlayer.getCurrentPosition();
                        String formattedDuration = formatDuration(currentPosition);
                        durationTextView.setText(formattedDuration + "/" + getDuration(audioFilePath));
                        handler.postDelayed(this, 1000);
                    }
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    playButton.setImageResource(R.drawable.play_logo);
                    mediaPlayer = null;
                    handler.removeCallbacksAndMessages(null);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    } else {
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            playButton.setImageResource(R.drawable.play_logo);
            handler.removeCallbacksAndMessages(null);
        } else {
            mediaPlayer.start();
            playButton.setImageResource(R.drawable.pause_logo);
            handler.post(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                        int currentPosition = mediaPlayer.getCurrentPosition();
                        String formattedDuration = formatDuration(currentPosition);
                        durationTextView.setText(formattedDuration + "/" + getDuration(audioFilePath));
                        handler.postDelayed(this, 1000);
                    }
                }
            });
        }
    }
}
     private String getDuration(String audioFilePath) {
    try {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setDataSource(audioFilePath);
        mediaPlayer.prepare();
        int duration = mediaPlayer.getDuration();
        mediaPlayer.release();
        return formatDuration(duration);
    } catch (IOException e) {
        // Handle IOException specifically
        return "0:00";
    }
}


private String formatDuration(int duration) {
    int minutes = duration / 1000 / 60;
    int seconds = (duration / 1000) % 60;
    return minutes + ":" + String.format("%02d", seconds);
}
    //END IF RETRIVING AUDIO//
    
private String getRandomMessageStatus() {
String[] messageStatus = {"Sent", "Delivered", "Read"};
return messageStatus[new Random().nextInt(messageStatus.length)];
}

private int dpToPx(int dp) {
return (int) (dp * getResources().getDisplayMetrics().density);
}
    
       private void copyFileFromAppStorage(String sourceFilePath, String destinationFileName) {
    try {
        File sourceFile = new File(sourceFilePath);
        File destinationFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), destinationFileName);

        InputStream in = new FileInputStream(sourceFile);
        OutputStream out = new FileOutputStream(destinationFile);

        byte[] buffer = new byte[1024];
        int length;
        while ((length = in.read(buffer)) > 0) {
            out.write(buffer, 0, length);
        }

        in.close();
        out.close();

        // Scan the file to make it visible in the gallery
        Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        Uri contentUri = Uri.fromFile(destinationFile);
        mediaScanIntent.setData(contentUri);
        sendBroadcast(mediaScanIntent);

        CustomToast.show(chat_box.this, "Image downloaded successfully");
    } catch (Exception e) {
        CustomToast.show(chat_box.this, "Error downloading image");
    }
}
    
    
  @Override
protected void onDestroy() {
    super.onDestroy();
    audioRecorder.stopAudio();
}
    private boolean doubleBackToExitPressedOnce = false;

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

    
    
    
    
} 

