package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.ShoppingApplicationTestBase;
import com.moaaowu.shopping.product.adapter.ProductRepository;
import com.moaaowu.shopping.product.domain.Product;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static com.moaaowu.shopping.order.adpater.EstimateOrderController.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

class EstimateOrderControllerTest extends ShoppingApplicationTestBase {

    private final long SHIPPING_FEE = 80L;
    @Autowired
    private ProductRepository productRepository;
    private ResultActions resultActions;

    @Test
    @SneakyThrows
    void ok_when_no_discount_should_return_total_cost_plus_shipping_fee() {
        given_product(Product.create(1L, "Apple", 10_00L),
                      Product.create(2L, "Banana", 20_00L));

        when_execute(request(item(1L, 1),
                             item(2L, 1)));

        then_http_status_should_be(HttpStatus.OK);
        then_response_should_be(30, SHIPPING_FEE, 0, 30 + SHIPPING_FEE);
    }

    private void given_product(Product... products) {
        for (Product product : products) {
            productRepository.save(product);
        }
    }

    @SneakyThrows
    private void when_execute(Request request) {
        resultActions = mockMvc.perform(
                post("/orders/estimate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        );
    }

    private static Request request(Item... items) {
        return new Request(List.of(items));
    }

    private static Item item(long productId, int quantity) {
        return new Item(productId, quantity);
    }

    private void then_http_status_should_be(HttpStatus httpStatus) {
        then_status_should_be(resultActions, httpStatus);
    }

    private void then_response_should_be(long subTotal, long shippingFee, long discount, long totalCost) {
        Response actualResponse = parseResponse(resultActions, Response.class);
        Response expected = new Response(subTotal, shippingFee, discount, totalCost);
        assertThat(actualResponse).isEqualTo(expected);
    }

    @Test
    void fail_when_product_not_found() {
        when_execute(request(item(999L, 1)));

        then_http_status_should_be(HttpStatus.NOT_FOUND);
    }

    @Test
    void ok_when_cost_over_1000_should_discount_10_percent() {
        given_product(Product.create(1L, "Apple", 1000_00L));

        when_execute(request(item(1L, 1)));

        then_http_status_should_be(HttpStatus.OK);
        then_response_should_be(1000,
                                SHIPPING_FEE,
                                100,
                                900 + SHIPPING_FEE);
    }

    @Test
    void ok_when_discount_result_has_fraction_should_floor() {
        given_product(Product.create(1L, "Apple", 1001_00L));

        when_execute(request(item(1L, 1)));

        then_http_status_should_be(HttpStatus.OK);
        then_response_should_be(1001, SHIPPING_FEE, 100, 900 + SHIPPING_FEE);
    }

    @Test
    void ok_when_cost_over_2000_should_discount_20_percent() {
        given_product(Product.create(1L, "Apple", 2000_00L));

        when_execute(request(item(1L, 1)));

        then_http_status_should_be(HttpStatus.OK);
        then_response_should_be(2000, 0, 400, 1600);
    }

    @Test
    void ok_when_after_discount_cost_over_1000_should_free_shipping() {
        given_product(Product.create(1L, "Apple", 1200_00L));

        when_execute(request(item(1L, 1)));

        then_http_status_should_be(HttpStatus.OK);
        then_response_should_be(1200, 0, 120, 1080);
    }

    @Test
    void ok_when_quantity_over_3_should_free_shipping() {
        given_product(Product.create(1L, "Apple", 100_00L));

        when_execute(request(item(1L, 3)));

        then_http_status_should_be(HttpStatus.OK);
        then_response_should_be(300, 0, 0, 300);
    }

    @Test
    void fail_when_no_item() {
        when_execute(request());

        then_http_status_should_be(HttpStatus.BAD_REQUEST);
    }

    @Test
    void fail_when_item_has_no_quantity() {
        when_execute(request(item(1L, 0)));

        then_http_status_should_be(HttpStatus.BAD_REQUEST);
    }
}