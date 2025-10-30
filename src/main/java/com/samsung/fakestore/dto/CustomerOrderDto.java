package com.samsung.fakestore.dto;

import lombok.Data;
import java.util.List;

@Data
public class CustomerOrderDto {
    private UserDto user;
    private CartDto cart;
    private List<ProductDto> products;
}
