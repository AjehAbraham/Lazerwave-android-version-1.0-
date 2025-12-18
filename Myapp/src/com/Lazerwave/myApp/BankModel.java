package com.Lazerwave.myApp;

public class BankModel {
    private String bankName;
    private int bankLogo;

    public BankModel(String bankName, int bankLogo) {
        this.bankName = bankName;
        this.bankLogo = bankLogo;
    }

    public String getBankName() {
        return bankName;
    }

    public int getBankLogo() {
        return bankLogo;
    }
}