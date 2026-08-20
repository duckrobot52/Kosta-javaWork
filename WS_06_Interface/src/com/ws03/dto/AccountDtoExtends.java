package com.ws03.dto;


public class AccountDtoExtends extends AccountDto {
    private int amount;
    private int grade;  

    public AccountDtoExtends(int i, String string, int j, int k, String string2) {}

    public AccountDtoExtends(int accountSeq, String accountNumber, int balance, int userSeq, int amount, int grade) {
        super(accountSeq, accountNumber, balance, userSeq);
        this.amount = amount;
        this.grade = grade;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("InstallmentAccountDto [");
        builder.append(super.toString()); 
        builder.append(", amount=");
        builder.append(amount);
        builder.append(", grade=");
        builder.append(grade);
        builder.append("]");
        return builder.toString();
    }
}