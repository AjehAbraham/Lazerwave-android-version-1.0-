package com.Lazerwave.myApp;

import com.Lazerwave.myApp.BankModel;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class BankAdapter extends ArrayAdapter<BankModel> {
    private ArrayList<BankModel> bankList;

    public BankAdapter(Context context, ArrayList<BankModel> banks) {
        super(context, 0, banks);
        this.bankList = new ArrayList<>(banks);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        BankModel bank = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);
        }
        ImageView bankLogo = convertView.findViewById(R.id.imageView);
        TextView bankName = convertView.findViewById(R.id.textView);
        bankLogo.setImageResource(bank.getBankLogo());
        bankName.setText(bank.getBankName());
        return convertView;
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                FilterResults results = new FilterResults();
                ArrayList<BankModel> filteredList = new ArrayList<>();
                if (constraint == null || constraint.length() == 0) {
                    filteredList.addAll(bankList);
                } else {
                    String filterPattern = constraint.toString().toLowerCase().trim();
                    for (BankModel bank : bankList) {
                        if (bank.getBankName().toLowerCase().contains(filterPattern)) {
                            filteredList.add(bank);
                        }
                    }
                }
                results.values = filteredList;
                results.count = filteredList.size();
                return results;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                clear();
                addAll((ArrayList<BankModel>) results.values);
                notifyDataSetChanged();
            }
        };
    }
}