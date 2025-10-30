package com.samsung.fakestore.dto;

import lombok.Data;
import java.util.List;

@Data
public class CartDto {
    private Integer id;
    private Integer userId;
    private String date;
    private List<CartProduct> products;

    @Data
    public static class CartProduct {
        private Integer productId;
        private Integer quantity;
    }
}
