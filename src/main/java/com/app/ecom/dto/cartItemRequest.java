package com.app.ecom.dto;

import lombok.Data;

@Data
public class cartItemRequest {
     private long productId;
     private Integer quantity;

}
