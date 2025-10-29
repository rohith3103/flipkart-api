package com.ecommerce.flipkartapi;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import java.util.List;

@Data
@Document(collection = "orders")
public class Order {

    @Id
    private String id;

    private String customerName;
    private List<String> productIds; // A list of product IDs in the order
    private double totalPrice;
}