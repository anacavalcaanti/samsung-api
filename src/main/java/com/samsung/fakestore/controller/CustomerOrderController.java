        package com.samsung.fakestore.controller;

        import com.samsung.fakestore.dto.CartDto;
        import com.samsung.fakestore.dto.CustomerOrderDto;
        import com.samsung.fakestore.dto.ProductDto;
        import com.samsung.fakestore.dto.UserDto;
        import com.samsung.fakestore.service.FakeStoreService;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.http.ResponseEntity;
        import org.springframework.web.bind.annotation.GetMapping;
        import org.springframework.web.bind.annotation.RequestMapping;
        import org.springframework.web.bind.annotation.RestController;

        import java.util.List;

        @RestController
@RequestMapping("/api")
public class CustomerOrderController {

            private final FakeStoreService fakeStoreService;

            @Autowired
            public CustomerOrderController(FakeStoreService fakeStoreService) {
                this.fakeStoreService = fakeStoreService;
            }

            @GetMapping("/users")
            public ResponseEntity<List<UserDto>> users() {
                return ResponseEntity.ok(fakeStoreService.fetchUsers());
            }

            @GetMapping("/products")
            public ResponseEntity<List<ProductDto>> products() {
                return ResponseEntity.ok(fakeStoreService.fetchProducts());
            }

            @GetMapping("/carts")
            public ResponseEntity<List<CartDto>> carts() {
                return ResponseEntity.ok(fakeStoreService.fetchCarts());
            }

            @GetMapping("/customer-orders")
            public ResponseEntity<List<CustomerOrderDto>> customerOrders() {
                return ResponseEntity.ok(fakeStoreService.buildCustomerOrders());
            }
        }
