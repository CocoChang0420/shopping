package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.ShoppingApplicationTestBase;
import com.moaaowu.shopping.product.Product;
import com.moaaowu.shopping.product.adapter.ProductRepository;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static com.moaaowu.shopping.order.adpater.EstimateOrderController.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

class EstimateOrderControllerTest extends ShoppingApplicationTestBase {

    @Autowired
    private ProductRepository productRepository;
    private Response actualResponse;

    @Test
    @SneakyThrows
    void ok() {
        given_product(Product.create(1L, "Apple", 10_00L),
                      Product.create(2L, "Banana", 20_00L));

        when_execute(request(item(1L, 10),
                             item(2L, 5)));

        then_response_should_be(200);
    }

    private void given_product(Product... products) {
        for (Product product : products) {
            productRepository.save(product);
        }
    }

    @SneakyThrows
    private void when_execute(Request request) {
        ResultActions resultActions = mockMvc.perform(
                post("/orders/estimate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        );

        actualResponse = parseResponse(resultActions, Response.class);
    }

    private static Request request(Item... items) {
        return new Request(List.of(items));
    }

    private static Item item(long productId, int quantity) {
        return new Item(productId, quantity);
    }

    private void then_response_should_be(long totalCost) {
        Response expected = new Response(totalCost);
        assertThat(actualResponse).isEqualTo(expected);
    }

}