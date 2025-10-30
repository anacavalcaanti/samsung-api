package com.samsung.fakestore.service;

import com.samsung.fakestore.dto.CartDto;
import com.samsung.fakestore.dto.CustomerOrderDto;
import com.samsung.fakestore.dto.ProductDto;
import com.samsung.fakestore.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class FakeStoreService {

    private final RestTemplate restTemplate;

    private static final String USERS_URL = "https://fakestoreapi.com/users";
    private static final String PRODUCTS_URL = "https://fakestoreapi.com/products";
    private static final String CARTS_URL = "https://fakestoreapi.com/carts";

    @Autowired
    public FakeStoreService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<UserDto> fetchUsers() {
        ResponseEntity<UserDto[]> resp = restTemplate.getForEntity(USERS_URL, UserDto[].class);
        UserDto[] arr = resp.getBody();
        if (arr == null) return Collections.emptyList();
        return Arrays.asList(arr);
    }

    public List<ProductDto> fetchProducts() {
        ResponseEntity<ProductDto[]> resp = restTemplate.getForEntity(PRODUCTS_URL, ProductDto[].class);
        ProductDto[] arr = resp.getBody();
        if (arr == null) return Collections.emptyList();
        return Arrays.asList(arr);
    }

    public List<CartDto> fetchCarts() {
        ResponseEntity<CartDto[]> resp = restTemplate.getForEntity(CARTS_URL, CartDto[].class);
        CartDto[] arr = resp.getBody();
        if (arr == null) return Collections.emptyList();
        return Arrays.asList(arr);
    }

    public List<CustomerOrderDto> buildCustomerOrders() {
        List<UserDto> users = fetchUsers();
        List<ProductDto> products = fetchProducts();
        List<CartDto> carts = fetchCarts();

        Map<Integer, UserDto> userMap = users.stream().filter(Objects::nonNull).collect(Collectors.toMap(UserDto::getId, u -> u));
        Map<Integer, ProductDto> productMap = products.stream().filter(Objects::nonNull).collect(Collectors.toMap(ProductDto::getId, p -> p));

        List<CustomerOrderDto> result = new ArrayList<>();

        for (CartDto cart : carts) {
            CustomerOrderDto dto = new CustomerOrderDto();
            dto.setCart(cart);
            dto.setUser(userMap.get(cart.getUserId()));

            List<ProductDto> cartProducts = new ArrayList<>();
            if (cart.getProducts() != null) {
                for (CartDto.CartProduct cp : cart.getProducts()) {
                    ProductDto p = productMap.get(cp.getProductId());
                    if (p != null) cartProducts.add(p);
                }
            }
            dto.setProducts(cartProducts);
            result.add(dto);
        }

        return result;
    }
}
