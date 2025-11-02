package com.example.jsf;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class CreditBean {
    private String cardNumber;
    private String message;

    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    public String getMessage() { return message; }

    public String submit() {
        message = "Credit Card is Valid!";
        return null;
    }
}
