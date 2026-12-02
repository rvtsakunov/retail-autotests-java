package ru.rvschool.retail.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CartItem(String itemId, int quantity, int unitPrice) {

    public CartItem withQuantity(int newQuantity) {
        return new CartItem(itemId, newQuantity, unitPrice);
    }
}
