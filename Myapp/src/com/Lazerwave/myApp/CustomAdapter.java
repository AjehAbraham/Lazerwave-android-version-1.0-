package com.Lazerwave.myApp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomAdapter extends BaseAdapter {
    private Context context;
    private String[] options;
    private Object[] images;

    public CustomAdapter(Context context, String[] options, int[] images) {
        this.context = context;
        this.options = options;
        this.images = new Object[images.length];
        for (int i = 0; i < images.length; i++) {
            this.images[i] = images[i];
        }
    }

    public CustomAdapter(Context context, String[] options, Object[] images) {
        this.context = context;
        this.options = options;
        this.images = images;
    }

    @Override
    public int getCount() {
        return options.length;
    }

    @Override
    public Object getItem(int position) {
        return options[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.spinner_items, parent, false);
        }

        ImageView imageView = view.findViewById(R.id.imageView);
        TextView textView = view.findViewById(R.id.textView);

        textView.setText(options[position]);

        if (images[position] instanceof Bitmap) {
            imageView.setImageBitmap((Bitmap) images[position]);
        } else if (images[position] instanceof Integer) {
            imageView.setImageResource((Integer) images[position]);
        }

        return view;
    }
}
/*
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomAdapter extends BaseAdapter {
    private Context context;
    private String[] options;
    private int[] images;

    public CustomAdapter(Context context, String[] options, int[] images) {
        this.context = context;
        this.options = options;
        this.images = images;
    }

    @Override
    public int getCount() {
        return options.length;
    }

    @Override
    public Object getItem(int position) {
        return options[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(context).inflate(R.layout.spinner_items, parent, false);
        ImageView imageView = view.findViewById(R.id.imageView);
        TextView textView = view.findViewById(R.id.textView);

        imageView.setImageResource(images[position]);
        textView.setText(options[position]);

        return view;
    }
}*/