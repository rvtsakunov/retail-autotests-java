package ru.rvschool.retail.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Cart(String customerId, List<CartItem> items) {
}
