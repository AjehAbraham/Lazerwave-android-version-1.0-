package com.Lazerwave.myApp;

import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Environment;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.view.ViewGroup;
import android.content.SharedPreferences;
import android.content.Context;
import android.widget.Toast;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;


import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Date;
import java.util.Random;
import java.util.UUID;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import android.util.Log;
import android.os.Handler;

public class AudioRecorder {

    private Context mContext;
    private MediaRecorder mediaRecorder;
    private String audioFilePath;
    private boolean isRecording = false;
    private boolean isPlaying = false;
    private MediaPlayer mediaPlayer;
    private long startTime;

    public AudioRecorder(Context context) {
        this.mContext = context;
    }

    public boolean isCurrentlyRecording() {
    return isRecording;
}
    
    /*public void startRecording() {
        if (!isRecording) {
            isRecording = true;
            mediaRecorder = new MediaRecorder();
            String directoryPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Chat_Media/Audio_Media/";
            File directory = new File(directoryPath);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            audioFilePath = directoryPath + System.currentTimeMillis() + ".mp4";
            mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
            mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
            mediaRecorder.setOutputFile(audioFilePath);
            try {
                mediaRecorder.prepare();
                mediaRecorder.start();
                startTime = System.currentTimeMillis();
            } catch (IOException e) {
                CustomToast.show(mContext, "AudioRecorder: Error starting recording");
            }
        }
    }
*/
        public void startRecording() {
    if (!isRecording) {
        isRecording = true;
        mediaRecorder = new MediaRecorder();

          String directoryPath = mContext.getExternalFilesDir(null).getAbsolutePath() + "/Chat_Media/Audio_Media/";
          File directory = new File(directoryPath);
              if (!directory.exists()) {
                directory.mkdirs();
                 }
        audioFilePath = directoryPath + System.currentTimeMillis() + ".mp4";
        mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
        mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
        mediaRecorder.setOutputFile(audioFilePath);
       
          try {
            mediaRecorder.prepare();
            mediaRecorder.start();
            startTime = System.currentTimeMillis();
        } catch (IOException e) {
          CustomToast.show(mContext, "AudioRecorder: Error starting recording - " + e.getMessage());
           isRecording = false;
          }
    }
} 
    
    
    
    public void stopRecording(LinearLayout parentLayout) {
        if (isRecording) {
            isRecording = false;
            mediaRecorder.stop();
            mediaRecorder.release();
            mediaRecorder = null;
            long endTime = System.currentTimeMillis();
            CustomToast.show(mContext, "AudioRecorder: Recording saved to " + audioFilePath);
            saveAudioToSharedPreferences(audioFilePath);
            addAudioToLayout(parentLayout, audioFilePath);
        }
    }

    private void saveAudioToSharedPreferences(String audioFilePath) {
        String userId = String.valueOf(new Random().nextInt(1000));
        String chatId = String.valueOf(new Random().nextInt(1000));
        String messageId = String.valueOf(new Random().nextInt(1000));
        String senderId = String.valueOf(new Random().nextInt(1000));
        String receiverId = String.valueOf(new Random().nextInt(1000));
        String timestamp = String.valueOf(System.currentTimeMillis());
        String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        String messageStatus = "Sent";
        SharedPreferences sharedPreferences = mContext.getSharedPreferences("chat_cache", Context.MODE_PRIVATE);
        int size = sharedPreferences.getInt("chat_size", 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("chat_message_" + size, audioFilePath);
        editor.putString("chat_message_type_" + size, "Audio");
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
    }

    private void addAudioToLayout(LinearLayout parentLayout, String audioFilePath) {
    LinearLayout audioLayout = new LinearLayout(parentLayout.getContext());
    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dpToPx(150, parentLayout.getContext()), LinearLayout.LayoutParams.WRAP_CONTENT);
    layoutParams.setMargins(0, dpToPx(5, parentLayout.getContext()), dpToPx(5, parentLayout.getContext()), 0); 
    layoutParams.gravity = Gravity.RIGHT;
    audioLayout.setLayoutParams(layoutParams);
    audioLayout.setOrientation(LinearLayout.VERTICAL);
    audioLayout.setBackgroundColor(parentLayout.getContext().getResources().getColor(R.color.navy_blue));
    audioLayout.setPadding(dpToPx(10, parentLayout.getContext()), dpToPx(10, parentLayout.getContext()), dpToPx(10, parentLayout.getContext()), dpToPx(10, parentLayout.getContext()));

    LinearLayout horizontalLayout = new LinearLayout(parentLayout.getContext());
    horizontalLayout.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
    horizontalLayout.setOrientation(LinearLayout.HORIZONTAL);

    ImageView playButton = new ImageView(parentLayout.getContext());
    LinearLayout.LayoutParams playButtonParams = new LinearLayout.LayoutParams(dpToPx(25, parentLayout.getContext()), dpToPx(25, parentLayout.getContext()));
    playButton.setLayoutParams(playButtonParams);
    playButton.setImageResource(R.drawable.play_logo);

    final TextView startDurationTextView = new TextView(parentLayout.getContext());
    LinearLayout.LayoutParams startDurationTextViewParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
    startDurationTextViewParams.setMargins(dpToPx(5, parentLayout.getContext()), 0, 0, 0); 
    startDurationTextView.setLayoutParams(startDurationTextViewParams);
    startDurationTextView.setText("0:00 || ");

    TextView endDurationTextView = new TextView(parentLayout.getContext());
    LinearLayout.LayoutParams endDurationTextViewParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
    endDurationTextViewParams.setMargins(0, 0, dpToPx(5, parentLayout.getContext()), 0); 
    endDurationTextView.setLayoutParams(endDurationTextViewParams);

    MediaPlayer mediaPlayer = new MediaPlayer();
    try {
        mediaPlayer.setDataSource(audioFilePath);
        mediaPlayer.prepare();
        int duration = mediaPlayer.getDuration();
        mediaPlayer.release();
        String formattedDuration = formatDuration(duration);
        endDurationTextView.setText(formattedDuration);
    } catch (IOException e) {
        CustomToast.show(mContext, "AudioRecorder: Error getting audio duration");
    }

    ImageView waveImageView = new ImageView(parentLayout.getContext());
    LinearLayout.LayoutParams waveImageViewParams = new LinearLayout.LayoutParams(dpToPx(25, parentLayout.getContext()), dpToPx(25, parentLayout.getContext()));
    waveImageView.setLayoutParams(waveImageViewParams);
    waveImageView.setImageResource(R.drawable.graphic_wave);

    playButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            playAudio(playButton, audioFilePath, startDurationTextView);
        }
    });

    horizontalLayout.addView(playButton);
    horizontalLayout.addView(startDurationTextView);
    horizontalLayout.addView(getSpaceView(parentLayout.getContext()));
    horizontalLayout.addView(endDurationTextView);
    horizontalLayout.addView(waveImageView);

    audioLayout.addView(horizontalLayout);

ImageView messageStatusImageView = new ImageView(parentLayout.getContext());
LinearLayout.LayoutParams messageStatusImageViewParams = new LinearLayout.LayoutParams(dpToPx(25, parentLayout.getContext()), dpToPx(25, parentLayout.getContext()));
messageStatusImageViewParams.setMargins(0, dpToPx(5, parentLayout.getContext()), dpToPx(5, parentLayout.getContext()), 0);
messageStatusImageViewParams.gravity = Gravity.RIGHT;
messageStatusImageView.setLayoutParams(messageStatusImageViewParams);
String messageStatus = "Sent"; 
if (messageStatus.equals("Sent")) {
    messageStatusImageView.setImageResource(R.drawable.message_sent);
} else if (messageStatus.equals("Delivered")) {
    messageStatusImageView.setImageResource(R.drawable.message_delivered);
} else if (messageStatus.equals("Read")) {
    messageStatusImageView.setImageResource(R.drawable.message_delivered);
    messageStatusImageView.setColorFilter(Color.parseColor("#008000"), PorterDuff.Mode.SRC_IN);
}
parentLayout.addView(audioLayout);
parentLayout.addView(messageStatusImageView);
            messageStatusImageView.setFocusable(true);
            messageStatusImageView.setFocusableInTouchMode(true);
            messageStatusImageView.requestFocus();
}         
        


private void playAudio(ImageView playButton, String audioFilePath, final TextView startDurationTextView) {
    if (!isPlaying) {
        isPlaying = true;
        mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(audioFilePath);
            mediaPlayer.prepare();
            mediaPlayer.start();
            playButton.setImageResource(R.drawable.pause_logo);

            final Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null && isPlaying) {
                        int currentPosition = mediaPlayer.getCurrentPosition();
                        String formattedDuration = formatDuration(currentPosition);
                        startDurationTextView.setText(formattedDuration);
                        handler.postDelayed(this, 1000);
                    }
                }
            }, 1000);

            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    isPlaying = false;
                    playButton.setImageResource(R.drawable.play_logo);
                    mediaPlayer.release();
                    mediaPlayer = null;
                }
            });
        } catch (IOException e) {
            CustomToast.show(mContext, "AudioRecorder: Error playing audio");
        }
    } else {
        isPlaying = false;
        mediaPlayer.stop();
        try {
            mediaPlayer.prepare();
        } catch (IOException e) {
            CustomToast.show(mContext, "AudioRecorder: Error preparing audio");
        }
        mediaPlayer.seekTo(0);
        mediaPlayer.start();
        playButton.setImageResource(R.drawable.pause_logo);
    }
}

private String formatDuration(int duration) {
    int minutes = duration / 1000 / 60;
    int seconds = duration / 1000 % 60;
    return String.format("%d:%02d", minutes, seconds);
}

private View getSpaceView(Context context) {
    View view = new View(context);
    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
    view.setLayoutParams(params);
    return view;
}
    public void stopAudio() {
    if (mediaPlayer != null && mediaPlayer.isPlaying()) {
        mediaPlayer.stop();
        mediaPlayer.release();
        mediaPlayer = null;
    }
}
    
    private int dpToPx(int dp, Context context) {
    return (int) (dp * context.getResources().getDisplayMetrics().density);
}
    
}