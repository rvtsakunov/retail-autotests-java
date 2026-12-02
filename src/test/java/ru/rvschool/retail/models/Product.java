package ru.rvschool.retail.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Product(String id, String name, String description, int price, List<Tag> tags) {
}
